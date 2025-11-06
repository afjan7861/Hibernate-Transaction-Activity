package com.app.entity;

import jakarta.persistence.Entity;

@Entity
public class Card extends Payment {


    private int cardNo;

    private String cardtype;

    public int getCardNo() {
        return cardNo;
    }

    public void setCardNo(int cardNo) {
        this.cardNo = cardNo;
    }

    public String getCardtype() {
        return cardtype;
    }

    public void setCardtype(String cardtype) {
        this.cardtype = cardtype;
    }
}
