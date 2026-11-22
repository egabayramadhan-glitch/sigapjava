package com.mycompany.sigap.dao;

import com.mycompany.sigap.model.Warga;
import jakarta.persistence.EntityManager;
import java.util.List;

public class WargaDAO {

    private EntityManager entityManager;

    // IMPLEMENTASI DI: Setter Injection (EntityManager disuntikkan Spring)
    public void setEntityManager(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    // Mencari berdasarkan ID, null jika belum ada
    public Warga cariById(String id) {
        return entityManager.find(Warga.class, id);
    }

    // Mengambil semua data
    public List<Warga> getAll() {
        return entityManager
                .createQuery("FROM Warga", Warga.class)
                .getResultList();
    }

    // Menyimpan data baru atau memperbarui data yang sudah ada
    public void simpanAtauUpdate(Warga obj) {
        entityManager.merge(obj);
    }
}
