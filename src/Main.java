import controller.ProduitsController;
import entity.Produits;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {

    static ProduitsController controller;

    public static void main(String[] args) throws ClassNotFoundException {
        String url = "jdbc:mysql://localhost:3306/produit";

        Produits produit = new Produits("1", "le apin", "nourriture", 4, 200);
        try{
            Class.forName(url);
            Connection connection = DriverManager.getConnection(url, "cherel", "l@o_nel_123");
            controller.insertProduit(connection, produit);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}