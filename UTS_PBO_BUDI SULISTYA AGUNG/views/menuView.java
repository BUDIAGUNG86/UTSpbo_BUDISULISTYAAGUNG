package views;

import domains.menuDomain;
import java.util.ArrayList;

public class menuView {
    public void cetakHeader() {
        System.out.println("\n=======================================");
        System.out.println("   SISTEM INFORMASI AKADEMIK (SIAKAD)  ");
        System.out.println("=======================================");
    }

    public void cetakDetailUser(menuDomain m) {
        if (m != null) {
            String jabatan = (m.Role == 2) ? "Dosen" : "Mahasiswa";
            System.out.println("NIM/NIDN : " + m.IdPelanggan);
            System.out.println("Nama     : " + m.NamaPelanggan);
            System.out.println("Status   : " + jabatan);
            System.out.println("Akun     : " + (m.Activated ? "Aktif" : "Non-Aktif"));
        } else {
            System.out.println("Error: Data tidak ditemukan!");
        }
        System.out.println("---------------------------------------");
    }
}