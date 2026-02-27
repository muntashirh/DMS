package com.example.DMS.Repository;

import com.example.DMS.Entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {
    Boolean existsByFirstNameAndLastName(String firstName, String lastName);

}
