package com.smartvol.repo;
import com.smartvol.model.VolunteerTask; import org.springframework.data.jpa.repository.JpaRepository;
public interface TaskRepository extends JpaRepository<VolunteerTask,Long> {}
