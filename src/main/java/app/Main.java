package app;

import view.MahasiswaView;
import controller.MahasiswaController;

public class Main {
    public static void main(String[] args) {

        MahasiswaView view = new MahasiswaView();

        new MahasiswaController(view);

        view.tampilkan();
    }
}