package com.orm.dao;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.orm.hibernate5.HibernateTemplate;

import com.orm.entity.Transaction;

public class TransactionDao {

    private HibernateTemplate hibernateTemplate;

    public HibernateTemplate getHibernateTemplate() {
        return hibernateTemplate;
    }

    public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
        this.hibernateTemplate = hibernateTemplate;
    }

    // Save Transaction
    @Transactional
    public int saveTransaction(Transaction transaction) {
        return (Integer) this.hibernateTemplate.save(transaction);
    }

    // Get All Transactions
    public List<Transaction> getAllTransactions() {
        return this.hibernateTemplate.loadAll(Transaction.class);
    }
}