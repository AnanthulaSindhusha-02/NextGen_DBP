package com.nextgen.digitalbanking.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nextgen.digitalbanking.model.Branch;

@Repository
public interface BranchDao extends JpaRepository<Branch, Integer> {

}
