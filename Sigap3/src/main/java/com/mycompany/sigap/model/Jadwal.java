package com.mycompany.sigap.model;

import jakarta.persistence.*;

@Entity
@Table(name = "jadwal_siskamling")
public class Jadwal {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String hari, jam, petugas, lokasi;

    public Jadwal() {}
    public Jadwal(String hari, String jam, String petugas, String lokasi) {
        this.hari = hari; this.jam = jam; this.petugas = petugas; this.lokasi = lokasi;
    }
    public Long getId() { return id; }
    public String getHari() { return hari; }
    public String getJam() { return jam; }
    public String getPetugas() { return petugas; }
    public String getLokasi() { return lokasi; }
}
