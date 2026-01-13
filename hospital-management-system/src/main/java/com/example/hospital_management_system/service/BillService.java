package com.example.hospital_management_system.service;

import com.example.hospital_management_system.models.Bill;
import com.example.hospital_management_system.repository.BillRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BillService {
    private static final Logger logger = LoggerFactory.getLogger(BillService.class);

    @Autowired
    private BillRepo billRepo;

    public List<Bill> getAllBills() {
        try {
            System.out.println("getAllBills into service layer");
            return billRepo.findAll();
        } catch (Exception e) {
            System.out.println("Error msg: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public Bill getBillById(Long id) {
        try {
            System.out.println("getBillById into service layer");
            return billRepo.findById(id).orElse(null);
        } catch (Exception e) {
            System.out.println("Error msg: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public Bill createBill(Bill bill) {
        try {
            System.out.println("create bill into service layer");
            billRepo.save(bill);
            return bill;
        } catch (Exception e) {
            System.out.println("Error msg: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void deleteBillById(Long id) {
        try {
            logger.info("delete bill into service layer");
            billRepo.deleteById(id);
        } catch (Exception e) {
            System.out.println("Error msg: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
    public Bill updateBillById(Long id, Bill updatedBill) {
        try {
            Optional<Bill> existingBill = billRepo.findById(id);

            if (existingBill.isPresent()) {
                Bill b = existingBill.get();
                b.setAmount(updatedBill.getAmount());
                b.setStatus(updatedBill.getStatus());
                b.setPatientId(updatedBill.getPatientId());

                billRepo.save(b);
                return updatedBill;
            } else {
                logger.info("Bill not found with id: {}", id);
                return null;
            }

        } catch (Exception e) {
            System.out.println("Error msg: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
