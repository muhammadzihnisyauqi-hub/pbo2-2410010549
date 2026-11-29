/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package id.ac.uniska.pbo2.siperpus;

/**
 *
 * @author LOQ
 */


import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.siperpus.controller.BukuController;
import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.dao.memori.BukuDaoMemori;
import id.ac.uniska.pbo2.siperpus.view.PanelBuku;
import javax.swing.SwingUtilities;

public class AplikasiBuku {

    public static void main(String[] args) {

        FlatLightLaf.setup();

        SwingUtilities.invokeLater(() -> {

            BukuDao dao = BukuDaoMemori.denganContoh();

            PanelBuku jendela = new PanelBuku();

            jendela.setTitle("Siperpus: Data Buku");
            jendela.setLocationRelativeTo(null);

            new BukuController(dao, jendela);

            jendela.setVisible(true);
        });
    }
}