package com.saurabh.Fullstack_CRUD.repo;

import com.saurabh.Fullstack_CRUD.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Long> {

}
