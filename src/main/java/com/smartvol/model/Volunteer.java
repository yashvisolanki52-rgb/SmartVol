package com.smartvol.model;
import jakarta.persistence.*;
@Entity @Table(name="volunteers")
public class Volunteer {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @OneToOne(optional=false) @JoinColumn(name="user_id", unique=true) private AppUser user;
 private String location;
 @Column(length=1000) private String skills;
 @Column(length=1000) private String interests;
 private String availability;
 private Integer experienceYears = 0;
 private Integer reliability = 75;
 public Long getId(){return id;} public AppUser getUser(){return user;} public void setUser(AppUser v){user=v;}
 public String getLocation(){return location;} public void setLocation(String v){location=v;}
 public String getSkills(){return skills;} public void setSkills(String v){skills=v;}
 public String getInterests(){return interests;} public void setInterests(String v){interests=v;}
 public String getAvailability(){return availability;} public void setAvailability(String v){availability=v;}
 public Integer getExperienceYears(){return experienceYears;} public void setExperienceYears(Integer v){experienceYears=v;}
 public Integer getReliability(){return reliability;} public void setReliability(Integer v){reliability=v;}
}
