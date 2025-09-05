package com.application.repository;

import com.application.entity.StudentApplicationTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentApplicationTransactionRepository extends JpaRepository<StudentApplicationTransaction, Integer> {
}