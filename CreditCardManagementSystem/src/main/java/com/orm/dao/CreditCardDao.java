package com.orm.dao;

import javax.transaction.Transactional;

import org.springframework.orm.hibernate5.HibernateTemplate;

import com.orm.entity.CreditCard;

public class CreditCardDao {

    private HibernateTemplate hibernateTemplate;

    public HibernateTemplate getHibernateTemplate() {
        return hibernateTemplate;
    }

    public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
        this.hibernateTemplate = hibernateTemplate;
    }

    // Apply Credit Card
    @Transactional
    public int saveCard(CreditCard card) {
        return (Integer) this.hibernateTemplate.save(card);
    }

    // Get Card Details
    public CreditCard getCard(int id) {
        return this.hibernateTemplate.get(CreditCard.class, id);
    }

    // Update Card
    @Transactional
    public void updateCard(CreditCard card) {
        this.hibernateTemplate.update(card);
    }
}