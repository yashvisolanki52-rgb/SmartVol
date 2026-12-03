package com.smartvol.controller;
import com.smartvol.model.*; import com.smartvol.repo.*;
import org.springframework.stereotype.Controller; import org.springframework.ui.Model; import org.springframework.web.bind.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.time.LocalDate; import java.util.*;
@Controller
public class PageController {
 private final UserRepository users; private final VolunteerRepository volunteers; private final TaskRepository tasks;
 private final AssignmentRepository assignments; private final PasswordEncoder encoder;
 public PageController(UserRepository u, VolunteerRepository v, TaskRepository t, AssignmentRepository a, PasswordEncoder e) {
  users=u; volunteers=v; tasks=t; assignments=a; encoder=e;
 }
 @GetMapping("/") public String home(){return "redirect:/dashboard";}
 @GetMapping("/login") public String login(){return "login";}
 @GetMapping("/register") public String register(){return "register";}
 @PostMapping("/register") public String doRegister(@RequestParam String name,@RequestParam String email,@RequestParam String password,
   @RequestParam(required=false) String location,@RequestParam(required=false) String skills,
   @RequestParam(required=false) String interests,@RequestParam(required=false) String availability,
   @RequestParam(required=false,defaultValue="0") Integer experienceYears, Model model) {
  if(users.existsByEmail(email)){model.addAttribute("error","This email is already registered."); return "register";}
  AppUser u=new AppUser(); u.setName(name.trim()); u.setEmail(email.trim().toLowerCase()); u.setPassword(encoder.encode(password)); u.setRole("VOLUNTEER"); users.save(u);
  Volunteer v=new Volunteer(); v.setUser(u); v.setLocation(location); v.setSkills(skills); v.setInterests(interests); v.setAvailability(availability); v.setExperienceYears(experienceYears); volunteers.save(v);
  return "redirect:/login?registered";
 }
 @GetMapping("/dashboard") public String dashboard(Model m) {
  m.addAttribute("volunteerCount",volunteers.count()); m.addAttribute("taskCount",tasks.count());
  m.addAttribute("assignmentCount",assignments.count()); m.addAttribute("openTasks",tasks.findAll().stream().filter(t->"Open".equals(t.getStatus())).count());
  m.addAttribute("recentTasks",tasks.findAll().stream().sorted(Comparator.comparing(VolunteerTask::getId).reversed()).limit(5).toList());
  return "dashboard";
 }
 @GetMapping("/volunteers") public String volunteers(Model m){m.addAttribute("volunteers",volunteers.findAll()); return "volunteers";}
 @GetMapping("/tasks") public String tasks(Model m){m.addAttribute("tasks",tasks.findAll().stream().sorted(Comparator.comparing(VolunteerTask::getId).reversed()).toList()); return "tasks";}
 @PostMapping("/tasks") public String createTask(@RequestParam String title,@RequestParam(required=false) String description,@RequestParam String location,
  @RequestParam LocalDate taskDate,@RequestParam String startTime,@RequestParam String endTime,@RequestParam String requiredSkills,
  @RequestParam(defaultValue="1") Integer requiredVolunteers,@RequestParam(defaultValue="Medium") String priority) {
  VolunteerTask t=new VolunteerTask(); t.setTitle(title); t.setDescription(description); t.setLocation(location); t.setTaskDate(taskDate);
  t.setStartTime(startTime); t.setEndTime(endTime); t.setRequiredSkills(requiredSkills); t.setRequiredVolunteers(requiredVolunteers); t.setPriority(priority); tasks.save(t);
  return "redirect:/tasks?saved";
 }
 @GetMapping("/matching") public String matching(@RequestParam(required=false) Long taskId, Model m) {
  List<VolunteerTask> allTasks=tasks.findAll(); m.addAttribute("tasks",allTasks);
  VolunteerTask selected=taskId==null ? (allTasks.isEmpty()?null:allTasks.get(0)) : tasks.findById(taskId).orElse(null);
  m.addAttribute("selectedTask",selected);
  List<Map<String,Object>> ranked=new ArrayList<>();
  if(selected!=null) for(Volunteer v:volunteers.findAll()) {
   int skill=overlap(v.getSkills(),selected.getRequiredSkills());
   int location=contains(v.getLocation(),selected.getLocation())?100:35;
   int availability=(v.getAvailability()!=null && !v.getAvailability().isBlank())?75:25;
   int experience=Math.min(100, (v.getExperienceYears()==null?0:v.getExperienceYears())*20);
   int reliability=v.getReliability()==null?70:v.getReliability();
   int interest=overlap(v.getInterests(),selected.getTitle()+" "+selected.getDescription());
   int score=(int)Math.round(skill*.40+availability*.25+location*.15+interest*.10+experience*.05+reliability*.05);
   Map<String,Object> row=new HashMap<>(); row.put("volunteer",v); row.put("score",score); row.put("skill",skill); ranked.add(row);
  }
  ranked.sort((a,b)->Integer.compare((int)b.get("score"),(int)a.get("score")));
  m.addAttribute("ranked",ranked); return "matching";
 }
 private int overlap(String a,String b) {
  if(a==null||b==null||a.isBlank()||b.isBlank()) return 0;
  String[] tokens=b.toLowerCase().split("[,\\s]+"); int hits=0, total=0;
  for(String token:tokens) if(token.length()>2){total++; if(a.toLowerCase().contains(token)) hits++;}
  return total==0?0:Math.min(100,(hits*100)/total);
 }
 private boolean contains(String a,String b){return a!=null&&b!=null&&a.trim().equalsIgnoreCase(b.trim());}
 @PostMapping("/assign") public String assign(@RequestParam Long taskId,@RequestParam Long volunteerId,@RequestParam Integer score) {
  VolunteerTask task=tasks.findById(taskId).orElseThrow(); Volunteer volunteer=volunteers.findById(volunteerId).orElseThrow();
  boolean exists=assignments.findAll().stream().anyMatch(x->x.getTask().getId().equals(taskId)&&x.getVolunteer().getId().equals(volunteerId));
  if(!exists){Assignment a=new Assignment(); a.setTask(task); a.setVolunteer(volunteer); a.setMatchScore(score); assignments.save(a);}
  return "redirect:/matching?taskId="+taskId+"&assigned";
 }
}
