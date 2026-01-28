package com.example.job_portal_app;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.job_portal_app.model.JobPost;
import com.example.job_portal_app.service.JobService;

@Controller
public class JobController {

    @Autowired
    private JobService service;

    @GetMapping(value={"/", "home"})
    public String home() {
        System.out.println("Home method hello");
        return "home";
    }

    @GetMapping("addjob")
    public String addJob() {
        return "addjob";
    }

    @PostMapping("handleForm")
    public String handleForm(JobPost jobpost) {
        service.addJob(jobpost);
        return "success";
    }

    @GetMapping("viewalljobs")
    public String viewJobs(Model m) {
        List<JobPost> jobs = service.getAllJobs();
        m.addAttribute("jobPosts", jobs);
        return "viewalljobs";
    }
}
