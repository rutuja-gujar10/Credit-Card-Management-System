package com.orm.dao;

import javax.transaction.Transactional;

import org.springframework.orm.hibernate5.HibernateTemplate;

import com.orm.entity.Customer;

public class CustomerDao {

    private HibernateTemplate hibernateTemplate;

    public HibernateTemplate getHibernateTemplate() {
        return hibernateTemplate;
    }

    public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
        this.hibernateTemplate = hibernateTemplate;
    }

    // Register Customer
    @Transactional
    public int saveCustomer(Customer customer) {
        return (Integer) this.hibernateTemplate.save(customer);
    }

    // Get Customer
    public Customer getCustomer(int id) {
        return this.hibernateTemplate.get(Customer.class, id);
    }
}