package controller;
import dao.EtudiantDao;
import view.EtudiantView;

import java.sql.SQLException;

import controller.EtudiantController;
public class Main {

	public static void main(String[] args) throws SQLException {
		EtudiantDao ed = new EtudiantDao();
		EtudiantView ev = new EtudiantView();
		EtudiantController ec = new EtudiantController(ed,ev);
        ec.debut();
	}

}

