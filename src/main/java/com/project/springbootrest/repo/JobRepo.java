package com.project.springbootrest.repo;

import java.util.ArrayList;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.springbootrest.model.JobPost;
@Repository
public interface JobRepo extends JpaRepository<JobPost,Integer>{

	// arrayList to store store JobPost objects
 


}
