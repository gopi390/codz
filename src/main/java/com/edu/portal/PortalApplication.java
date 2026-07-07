package com.edu.portal;

import com.edu.portal.model.LearningPath;
import com.edu.portal.model.StudentProgress;
import com.edu.portal.repository.LearningPathRepository;
import com.edu.portal.repository.StudentProgressRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PortalApplication {

    public static void main(String[] args) {
        SpringApplication.run(PortalApplication.class, args);
    }

    @Bean
    public CommandLineRunner seedDatabase(LearningPathRepository pathRepo, StudentProgressRepository progressRepo) {
        return args -> {
            LearningPath fullStack = new LearningPath("Java Full-Stack Engineering Blueprint", "Master structural architecture including Core Java ecosystems, Spring Boot microservices framework integrations, and modern responsive DOM UI web systems.", 12);
            LearningPath cloudOps = new LearningPath("Cloud Infrastructure & Enterprise Deployment", "Automate complex containerized environments natively using Docker, Kubernetes structures, pipeline environments, and continuous deployment matrices.", 8);
            LearningPath uiUx = new LearningPath("Semantic Frameworks & Responsive UX Systems", "Deep dive mapping out semantic HTML document objects, cross-browser compatibility engines, and layout styling paradigms using Tailwind styling parameters.", 6);
            
            pathRepo.save(fullStack);
            pathRepo.save(cloudOps);
            pathRepo.save(uiUx);

            StudentProgress sp1 = new StudentProgress();
            sp1.setStudentId(1L);
            sp1.setLearningPath(fullStack);
            sp1.setModulesCompleted(4);
            sp1.setCurrentStatus("IN_PROGRESS");

            StudentProgress sp2 = new StudentProgress();
            sp2.setStudentId(1L);
            sp2.setLearningPath(cloudOps);
            sp2.setModulesCompleted(8);
            sp2.setCurrentStatus("COMPLETED");

            StudentProgress sp3 = new StudentProgress();
            sp3.setStudentId(1L);
            sp3.setLearningPath(uiUx);
            sp3.setModulesCompleted(1);
            sp3.setCurrentStatus("IN_PROGRESS");

            progressRepo.save(sp1);
            progressRepo.save(sp2);
            progressRepo.save(sp3);
        };
    }
}
