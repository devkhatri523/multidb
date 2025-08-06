package com.javatutorial.testmultipleconnect.repoitory.uat;

import com.javatutorial.testmultipleconnect.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UatRepo extends JpaRepository<Payment,Integer> {
}
