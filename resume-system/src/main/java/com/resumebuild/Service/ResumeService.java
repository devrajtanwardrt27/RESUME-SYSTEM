package com.resumebuild.Service;

import com.resumebuild.Entity.Resume;
import com.resumebuild.Entity.User;
import com.resumebuild.Repository.ResumeRepository;
import com.resumebuild.Repository.UserRepository;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResumeService {

    private  ResumeRepository resumeRepository;
    private  UserRepository userRepository;

    private User getUserById(Long userId) {
        return userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
    }

    public Resume createResume(Resume resume, Long userId) {
        User user = getUserById(userId);
        resume.setUser(user); 
        resume.setTitle("New Resume - " + user.getEmail());
        return resumeRepository.save(resume);
    }

    public List<Resume> getAllResumes(Long userId) {
        return resumeRepository.findByUserId(userId);
    }

    // Authorization: Get a specific resume ONLY if the user owns it
    public Resume getResumeById(Long resumeId, Long userId) {
        return resumeRepository.findByIdAndUserId(resumeId, userId)
            .orElseThrow(() -> new RuntimeException("Resume not found or access denied for ID: " + resumeId));
    }

    public Resume updateResume(Long resumeId, Long userId, Resume updatedResume) {
        Resume existingResume = getResumeById(resumeId, userId); // Ownership check happens here
        
        existingResume.setTitle(updatedResume.getTitle());
        
        return resumeRepository.save(existingResume);
    }

    public void deleteResume(Long resumeId, Long userId) {
        Resume resumeToDelete = getResumeById(resumeId, userId); 
        resumeRepository.delete(resumeToDelete);
    }
}