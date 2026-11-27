package com.mycompany.sigap.dao;

import com.mycompany.sigap.model.Jadwal;
import jakarta.persistence.EntityManager;
import java.util.List;

public class JadwalDAO {

    private EntityManager entityManager;

    public void setEntityManager(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public Jadwal cariById(Long id) {
        return entityManager.find(Jadwal.class, id);
    }

    public List<Jadwal> getAll() {
        return entityManager
                .createQuery("FROM Jadwal", Jadwal.class)
                .getResultList();
    }

    public void simpanAtauUpdate(Jadwal obj) {
        entityManager.merge(obj);
    }

    public void hapus(Long id) {
        Jadwal j = cariById(id);
        if (j != null) entityManager.remove(j);
    }
}
