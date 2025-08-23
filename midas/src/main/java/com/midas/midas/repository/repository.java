package com.midas.midas.repository;


import com.midas.midas.Entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface repository extends JpaRepository<Customer,Integer> {
}
