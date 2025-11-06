package com.app;

import com.app.entity.Card;
import com.app.entity.Cheque;
import com.app.entity.Payment;
import com.app.util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class FirstActivity {

    public static void main(String[] args) {

        Transaction transaction=null;
        Payment payment=new Payment();
        payment.setAmount(5000);

        Card card=new Card();
        card.setCardNo(1111);
        card.setCardtype("Visa");
        card.setAmount(6000);

        Cheque cheque=new Cheque();
        cheque.setChequetype("Bearer");
        cheque.setChequeNo(3333);
        cheque.setAmount(7000);


        try(Session session= HibernateUtil.openFactory().openSession())
        {
            transaction=session.beginTransaction();
            session.persist(payment);
            session.persist(card);
            session.persist(cheque);

            transaction.commit();

            System.out.println("Record Inserted !");

        }catch (Exception e) {

            if(transaction!=null){
                transaction.rollback();
            }

        }
    }
}
