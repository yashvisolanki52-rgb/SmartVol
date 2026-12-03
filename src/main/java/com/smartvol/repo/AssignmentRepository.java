package com.smartvol.repo;
import com.smartvol.model.Assignment; import org.springframework.data.jpa.repository.JpaRepository;
public interface AssignmentRepository extends JpaRepository<Assignment,Long> { long countByStatus(String status); }
