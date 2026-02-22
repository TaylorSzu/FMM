package com.taylorsz.fmm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.taylorsz.fmm.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

}
