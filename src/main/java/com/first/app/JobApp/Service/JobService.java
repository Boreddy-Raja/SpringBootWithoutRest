package com.first.app.JobApp.Service;

import com.first.app.JobApp.Model.JobPost;
import com.first.app.JobApp.Repo.Jobrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    @Autowired
    Jobrepo jobrepo;

    public List<JobPost> viewalljobs() {

        return jobrepo.viewalljobs();
    }

    public void submitjob(JobPost jobPost) {
        jobrepo.submitjob(jobPost);
    }

    public JobPost searchJobById(int id) {

        return jobrepo.searchJobById(id);
    }
}
