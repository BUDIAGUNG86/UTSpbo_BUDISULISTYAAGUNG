package model;

import domains.menuDomain;
import java.util.ArrayList;

public class menuModels {
    private ArrayList<menuDomain> databaseMahasiswa = new ArrayList<>();

    public menuModels() {
        // Simulasi Database
        tambahMahasiswa("13.2025.1.81009", "Budi Sulistya", 3, "budi_s", "pass123");
        tambahMahasiswa("2026002", "Agung Wijaya", 3, "agung_w", "pass456");
        tambahMahasiswa("410110150087", "MUCHAMAD KURNIAWAN, S.Kom., M.Kom.", 2, "kurniawan86", "dosen789");
    }

    private void tambahMahasiswa(String id, String nama, int role, String user, String pass) {
        menuDomain m = new menuDomain();
        m.IdPelanggan = id;
        m.NamaPelanggan = nama;
        m.Role = role;
        m.UserName = user;
        m.Password = pass;
        m.Activated = true;
        m.DateCreated = "2026-05-12";
        databaseMahasiswa.add(m);
    }

    public ArrayList<menuDomain> getAllData() {
        return databaseMahasiswa;
    }

    public menuDomain cariById(String id) {
        for (menuDomain m : databaseMahasiswa) {
            if (m.IdPelanggan.equals(id)) return m;
        }
        return null;
    }
}