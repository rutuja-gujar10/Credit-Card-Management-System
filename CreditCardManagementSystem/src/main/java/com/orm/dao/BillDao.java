package com.orm.dao;

import javax.transaction.Transactional;

import org.springframework.orm.hibernate5.HibernateTemplate;

import com.orm.entity.Bill;

public class BillDao {

    private HibernateTemplate hibernateTemplate;

    public HibernateTemplate getHibernateTemplate() {
        return hibernateTemplate;
    }

    public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
        this.hibernateTemplate = hibernateTemplate;
    }

    // Generate Bill
    @Transactional
    public int saveBill(Bill bill) {
        return (Integer) this.hibernateTemplate.save(bill);
    }

    // Get Bill
    public Bill getBill(int id) {
        return this.hibernateTemplate.get(Bill.class, id);
    }
}