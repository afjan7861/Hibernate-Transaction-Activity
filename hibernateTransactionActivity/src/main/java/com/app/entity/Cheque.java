package com.app.entity;

import jakarta.persistence.Entity;

@Entity
public class Cheque extends Payment {

    private int chequeNo;

    private String chequetype;

    public int getChequeNo() {
        return chequeNo;
    }

    public void setChequeNo(int chequeNo) {
        this.chequeNo = chequeNo;
    }

    public String getChequetype() {
        return chequetype;
    }

    public void setChequetype(String chequetype) {
        this.chequetype = chequetype;
    }
}
