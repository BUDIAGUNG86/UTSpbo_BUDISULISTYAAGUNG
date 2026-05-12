import model.menuModels;
import views.menuView;
import controllers.menuController;

public class Main {
    public static void main(String[] args) {
        // Membuat objek pendukung
        menuModels siakadModel = new menuModels();
        menuView siakadView = new menuView();
        
        // Menghubungkan ke Controller
        menuController siakadControl = new menuController(siakadModel, siakadView);

        // Jalankan Aplikasi
        siakadControl.jalankanSistem();
    }
}