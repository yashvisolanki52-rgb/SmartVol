package com.smartvol.repo;
import com.smartvol.model.Volunteer; import org.springframework.data.jpa.repository.JpaRepository;
public interface VolunteerRepository extends JpaRepository<Volunteer,Long> {}
