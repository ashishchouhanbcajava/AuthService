package com.AuthService.AuthService.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.AuthService.AuthService.Beans.AuthUser;


@Repository
public interface AuthUserRepository extends JpaRepository<AuthUser, Long> {

	@Query("FROM AuthUser au where au.username=:username")
	AuthUser findByUsername(String username);
}
