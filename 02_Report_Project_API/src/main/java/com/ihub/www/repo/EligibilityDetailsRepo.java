package com.ihub.www.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ihub.www.entity.EligibilityDetails;

public interface EligibilityDetailsRepo extends JpaRepository<EligibilityDetails, Integer>  {
	

}
