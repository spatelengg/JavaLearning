package com.demo.application.repository;

import org.springframework.data.jpa.repository.Query;

import com.demo.domain.*;

public interface IUserRepository extends IBaseRepository<User, Integer> {

    @Query("SELECT t FROM User t WHERE t.userName = ?1")
    User findByUserName(String userName);
}
