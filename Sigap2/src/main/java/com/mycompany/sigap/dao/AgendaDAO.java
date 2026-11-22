package com.mycompany.sigap.dao;

import com.mycompany.sigap.model.Agenda;
import jakarta.persistence.EntityManager;
import java.util.List;

public class AgendaDAO {

    private EntityManager entityManager;

    public void setEntityManager(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public Agenda cariById(Long id) {
        return entityManager.find(Agenda.class, id);
    }

    public List<Agenda> getAll() {
        return entityManager
                .createQuery("FROM Agenda", Agenda.class)
                .getResultList();
    }

    public void simpanAtauUpdate(Agenda obj) {
        entityManager.merge(obj);
    }
}
