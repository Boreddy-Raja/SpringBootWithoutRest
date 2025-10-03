package com.first.app.JobApp.Controller;

import com.first.app.JobApp.Model.JobPost;
import com.first.app.JobApp.Service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class JobController {

    @Autowired
    JobService jobservice;

    @RequestMapping({"/","/home"})
    public String home(){

        return "home";
    }

    @RequestMapping("/addjob")
    public String addjob(){

        return "addjob";
    }

    @GetMapping("/viewalljobs")
    public String viewalljobs(Model model){

        List<JobPost> jobs= jobservice.viewalljobs();

        model.addAttribute("jobPosts",jobs);

        return "viewalljobs";
    }

    @PostMapping("/handleForm")
    public String submitjob(JobPost jobPost){

        jobservice.submitjob(jobPost);

        return "success";
    }

    @GetMapping("/findjob")
    public String findJob(){

        return "findjob";
    }

    @GetMapping("/searchjobbyid")
    public String searchJobById(@RequestParam int postId, Model model){

       model.addAttribute("response",jobservice.searchJobById(postId));

        return "foundjob";
    }
}
