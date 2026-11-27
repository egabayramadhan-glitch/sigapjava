package com.mycompany.sigap.dao;

import com.mycompany.sigap.model.Laporan;
import jakarta.persistence.EntityManager;
import java.util.List;

public class LaporanDAO {

    private EntityManager entityManager;

    public void setEntityManager(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public Laporan cariById(String id) {
        return entityManager.find(Laporan.class, id);
    }

    public List<Laporan> getAll() {
        return entityManager
                .createQuery("FROM Laporan", Laporan.class)
                .getResultList();
    }

    public void simpanAtauUpdate(Laporan obj) {
        entityManager.merge(obj);
    }
}
