package com.smartvol.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="assignments", uniqueConstraints=@UniqueConstraint(columnNames={"task_id","volunteer_id"}))
public class Assignment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="task_id") private VolunteerTask task;
 @ManyToOne(optional=false) @JoinColumn(name="volunteer_id") private Volunteer volunteer;
 private Integer matchScore;
 private String status = "Assigned";
 private LocalDateTime createdAt = LocalDateTime.now();
 public Long getId(){return id;} public VolunteerTask getTask(){return task;} public void setTask(VolunteerTask v){task=v;}
 public Volunteer getVolunteer(){return volunteer;} public void setVolunteer(Volunteer v){volunteer=v;}
 public Integer getMatchScore(){return matchScore;} public void setMatchScore(Integer v){matchScore=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}
