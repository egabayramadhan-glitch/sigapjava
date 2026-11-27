package com.mycompany.sigap.util;

import com.mycompany.sigap.model.Agenda;
import java.awt.Component;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import javax.swing.JOptionPane;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.view.JasperViewer;

/** Menampilkan laporan JasperReports (preview + tombol print bawaan JasperViewer). */
public class ReportUtil {

    private static final String LAPORAN_AGENDA = "/reports/Simple_Blue.jrxml";

    public static void cetakAgenda(Component parent, List<Agenda> data) {
        if (data == null || data.isEmpty()) {
            JOptionPane.showMessageDialog(parent, "Belum ada data agenda untuk dicetak.",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        // 1. File .jrxml dibaca dari classpath (src/main/resources/reports)
        try (InputStream in = ReportUtil.class.getResourceAsStream(LAPORAN_AGENDA)) {
            if (in == null) {
                throw new FileNotFoundException("File laporan tidak ditemukan: " + LAPORAN_AGENDA);
            }
            // 2. Compile .jrxml -> JasperReport
            JasperReport jr = JasperCompileManager.compileReport(in);
            // 3. Sumber data: list Agenda dari service (field = nama getter, mis. namaKegiatan)
            JRBeanCollectionDataSource ds = new JRBeanCollectionDataSource(data);
            // 4. Isi laporan
            JasperPrint jp = JasperFillManager.fillReport(jr, new HashMap<String, Object>(), ds);
            // 5. Tampilkan (false = jangan menutup aplikasi saat viewer ditutup)
            JasperViewer.viewReport(jp, false);
        } catch (JRException | java.io.IOException e) {
            JOptionPane.showMessageDialog(parent, "Gagal mencetak laporan: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
}
