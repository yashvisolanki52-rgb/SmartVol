package com.smartvol.model;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity @Table(name="tasks")
public class VolunteerTask {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String title;
 @Column(length=1500) private String description;
 private String location;
 private LocalDate taskDate;
 private String startTime;
 private String endTime;
 @Column(length=1000) private String requiredSkills;
 private Integer requiredVolunteers = 1;
 private String priority = "Medium";
 private String status = "Open";
 public Long getId(){return id;} public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public String getLocation(){return location;} public void setLocation(String v){location=v;}
 public LocalDate getTaskDate(){return taskDate;} public void setTaskDate(LocalDate v){taskDate=v;}
 public String getStartTime(){return startTime;} public void setStartTime(String v){startTime=v;}
 public String getEndTime(){return endTime;} public void setEndTime(String v){endTime=v;}
 public String getRequiredSkills(){return requiredSkills;} public void setRequiredSkills(String v){requiredSkills=v;}
 public Integer getRequiredVolunteers(){return requiredVolunteers;} public void setRequiredVolunteers(Integer v){requiredVolunteers=v;}
 public String getPriority(){return priority;} public void setPriority(String v){priority=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
}
