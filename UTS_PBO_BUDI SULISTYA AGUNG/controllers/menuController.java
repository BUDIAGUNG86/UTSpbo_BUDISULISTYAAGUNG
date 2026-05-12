package controllers;

import model.menuModels;
import views.menuView;
import domains.menuDomain;

public class menuController {
    private menuModels model;
    private menuView view;

    public menuController(menuModels model, menuView view) {
        this.model = model;
        this.view = view;
    }

    public void jalankanSistem() {
        view.cetakHeader();

        // 1. Tampilkan semua data
        System.out.println("LOG: Menampilkan semua data mahasiswa...");
        for (menuDomain m : model.getAllData()) {
            view.cetakDetailUser(m);
        }

        // 2. Simulasi Pencarian Data
        System.out.println("\nLOG: Melakukan pencarian NIM 13.2025.1.81009...");
        menuDomain hasilCari = model.cariById("13.2025.1.81009");
        view.cetakDetailUser(hasilCari);
    }
}