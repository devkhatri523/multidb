package com.javatutorial.testmultipleconnect.service;

import com.javatutorial.testmultipleconnect.entity.Payment;
import com.javatutorial.testmultipleconnect.model.PaymentMethod;
import com.javatutorial.testmultipleconnect.repoitory.prod.ProdRepo;
import com.javatutorial.testmultipleconnect.repoitory.uat.UatRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CompareService {
    @Autowired
    ProdRepo prodRepo;

    @Autowired
    UatRepo uatRepo;

    public void saveData(){
        Payment payment = new Payment();
        payment.setAmount(BigDecimal.TEN);
        payment.setId(12356);
        payment.setOrderId(1235);
        payment.setPaymentMethod(PaymentMethod.BITCOIN);
        payment.setCreatedDate(LocalDateTime.now());
        payment.setUpdatedAt(LocalDateTime.now());

        List<Payment> payments = prodRepo.findAll();
        List<Payment> payments2 =uatRepo.findAll();
        System.out.println("saved");

    }

}
