package com.resumebuild.Repository;



import com.resumebuild.Entity.Resume;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ResumeRepository extends JpaRepository<Resume, Long> {
    // IT will only fetch a resume  if it belongs to the userId .USED FOR AUTHORIZATION
    Optional<Resume> findByIdAndUserId(Long id, Long userId);
    
    List<Resume> findByUserId(Long userId);
}
