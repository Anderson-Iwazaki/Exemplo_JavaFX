package br.edu.ifpr.exemplo_ifpr.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class DAO<Object> {

    private static DAO instance;
    protected EntityManager em;

    public static DAO getInstance() {
        if (instance == null) {
            instance = new DAO();
        }
        return instance;
    }

    public DAO() {
        em = getEntityManager();
    }

    private EntityManager getEntityManager() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("exemplo_ifpr");
        if(em == null) {
            em = emf.createEntityManager();
        }
        return em;
    }

    public void persist (Object object){
        try {
            em.getTransaction().begin();
            em.persist(object);
            em.getTransaction().commit();
        }catch (Exception e) {
            em.getTransaction().rollback();
        }
    }

    public void merge (Object object){
        try{
            em.getTransaction().begin();
            em.merge(object);
            em.getTransaction().commit();
        }catch (Exception e) {
            em.getTransaction().rollback();
        }
    }

    public void remove(Object object){
        try{
            em.getTransaction().begin();
            em.remove(object);
            em.getTransaction().commit();
        }catch (Exception e) {
            em.getTransaction().rollback();
        }
    }
}
