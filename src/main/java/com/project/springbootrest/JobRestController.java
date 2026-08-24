package com.project.springbootrest;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.project.springbootrest.model.JobPost;
import com.project.springbootrest.service.JobService;

@RestController
@CrossOrigin(origins= "http://localhost:3000")
public class JobRestController{
	@Autowired
	public JobService service;
	@GetMapping("jobposts")
	
	public List<JobPost> getAllJobs() {
		return service.returnAllJobPosts();
	}
	@GetMapping("jobpost/{postId}")
	public JobPost getJob(@PathVariable int postId) {
		return service.getJob(postId);
	}
	
	@PostMapping("jobpost")
		public void addJobPost(@RequestBody JobPost job) {
			service.addJobPost(job);
			
		}
	
	@PutMapping("jobpost")
	public void updateJobPost(@RequestBody JobPost jobPost) {
		service.updateJobPost(jobPost);
	}
	
	@DeleteMapping("jobpost/{postId}")
	public String deleteJobPost(@PathVariable int postId) {
		service.deleteJobPost(postId);
		return "Deleted";
	}
	@GetMapping("load")
	public void loadPost() {
		service.loadPost();
	}
		
}