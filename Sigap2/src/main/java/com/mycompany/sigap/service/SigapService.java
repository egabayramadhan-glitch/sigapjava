package com.mycompany.sigap.service;

import com.mycompany.sigap.dao.AgendaDAO;
import com.mycompany.sigap.dao.LaporanDAO;
import com.mycompany.sigap.dao.WargaDAO;
import com.mycompany.sigap.model.Agenda;
import com.mycompany.sigap.model.Laporan;
import com.mycompany.sigap.model.Warga;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;

public class SigapService {

    private LaporanDAO laporanDAO;
    private AgendaDAO agendaDAO;
    private WargaDAO wargaDAO;

    public void setLaporanDAO(LaporanDAO laporanDAO) { this.laporanDAO = laporanDAO; }
    public void setAgendaDAO(AgendaDAO agendaDAO) { this.agendaDAO = agendaDAO; }
    public void setWargaDAO(WargaDAO wargaDAO) { this.wargaDAO = wargaDAO; }

    @Transactional
    public void kirimLaporan(Laporan laporan) {
        if (laporan.getNamaPelapor() == null || laporan.getNamaPelapor().isBlank()
                || laporan.getJudul() == null || laporan.getJudul().isBlank()
                || laporan.getDeskripsi() == null || laporan.getDeskripsi().isBlank()) {
            throw new IllegalArgumentException("Nama pelapor, judul, dan deskripsi tidak boleh kosong.");
        }
        laporanDAO.simpanAtauUpdate(laporan);
    }

    @Transactional(readOnly = true)
    public List<Laporan> getAllLaporan() {
        return laporanDAO.getAll();
    }

    @Transactional
    public void updateStatusLaporan(String id, String statusBaru) {
        Laporan l = laporanDAO.cariById(id);
        if (l == null) {
            throw new IllegalArgumentException("Laporan dengan ID " + id + " tidak ditemukan.");
        }
        l.setStatus(statusBaru);
    }
    @Transactional
    public void simpanAgenda(Agenda agenda) {
        if (agenda.getNamaKegiatan() == null || agenda.getNamaKegiatan().isBlank()) {
            throw new IllegalArgumentException("Nama kegiatan tidak boleh kosong.");
        }
        agendaDAO.simpanAtauUpdate(agenda);
    }

    @Transactional(readOnly = true)
    public List<Agenda> getAllAgenda() {
        return agendaDAO.getAll();
    }
    @Transactional
    public void simpanWarga(Warga warga) {
        if (warga.getNik() == null || warga.getNik().isBlank()
                || warga.getNama() == null || warga.getNama().isBlank()) {
            throw new IllegalArgumentException("NIK dan nama warga tidak boleh kosong.");
        }
        wargaDAO.simpanAtauUpdate(warga);
    }

    @Transactional(readOnly = true)
    public List<Warga> getAllWarga() {
        return wargaDAO.getAll();
    }
}
