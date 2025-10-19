package com.resumebuild.Controller;


import com.resumebuild.Entity.Resume;
import com.resumebuild.Service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/resumes")
@RequiredArgsConstructor
public class ResumeController {

    private  ResumeService resumeService;
    
    
    private Long getCurrentUserId() {
       
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName(); // This is the user's email
        
        return 1L; 
    }

    @PostMapping
    public ResponseEntity<Resume> createResume(@RequestBody Resume resume) {
        Long userId = getCurrentUserId();
        Resume newResume = resumeService.createResume(resume, userId);
        return new ResponseEntity<>(newResume, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Resume>> getAllUserResumes() {
        Long userId = getCurrentUserId();
        List<Resume> resumes = resumeService.getAllResumes(userId);
        return ResponseEntity.ok(resumes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Resume> getResumeById(@PathVariable Long id) {
        Long userId = getCurrentUserId();
        Resume resume = resumeService.getResumeById(id, userId); // Ownership check inside service
        return ResponseEntity.ok(resume);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Resume> updateResume(@PathVariable Long id, @RequestBody Resume resume) {
        Long userId = getCurrentUserId();
        Resume updatedResume = resumeService.updateResume(id, userId, resume); // Ownership check inside service
        return ResponseEntity.ok(updatedResume);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteResume(@PathVariable Long id) {
        Long userId = getCurrentUserId();
        resumeService.deleteResume(id, userId); // Ownership check inside service
        return ResponseEntity.ok("Resume deleted successfully!");
    }
}
