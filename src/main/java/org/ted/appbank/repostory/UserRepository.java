package org.ted.appbank.repostory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.ted.appbank.model.Users;


public interface UserRepository extends JpaRepository<Users, Long> {
}
