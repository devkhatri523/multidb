package com.javatutorial.testmultipleconnect.repoitory.prod;

import com.javatutorial.testmultipleconnect.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdRepo extends JpaRepository<Payment,Integer> {
}
