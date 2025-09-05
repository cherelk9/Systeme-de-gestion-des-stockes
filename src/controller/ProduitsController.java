package controller;

import entity.Produits;
import repository.ProduitRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProduitsController implements ProduitRepository {
    Produits produits ;

    @Override
    public void insertProduits(Connection connection, List<Produits> produitsList) throws SQLException {
        connection.setAutoCommit(false);

        String sql = "INSERT INTO produits (id, title, type, price, quantity) VALUES (?, ?, ?, ?)";
        try( connection; PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            for (var prod: produitsList)
            {

                preparedStatement.setString(1, prod.id());
                preparedStatement.setString(2, prod.title());
                preparedStatement.setString(3, prod.type());
                preparedStatement.setInt(4, prod.price());
                preparedStatement.setInt(5, prod.quantity());
                connection.setSavepoint();
                connection.rollback();
            }
            int [] result = preparedStatement.executeBatch();
            System.out.println("Inserted rows :" +result.length);
        }
        connection.rollback();
        connection.setSavepoint();
        connection.commit();
        connection.close();
    }

    @Override
    public void insertProduit(Connection connection, Produits prod) throws SQLException {
        connection.setAutoCommit(false);

        String sql = "INSERT INTO produits (id, title, type, price, quantity) VALUES (?, ?, ?, ?)";
        try ( connection ; PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, prod.id());
            preparedStatement.setString(2, prod.title());
            preparedStatement.setString(3, prod.type());
            preparedStatement.setInt(4, prod.price());
            preparedStatement.setInt(5, prod.quantity());
            connection.setSavepoint();
            connection.setSavepoint();
            connection.commit();
            //connection.close();
        }
        System.out.println("le produit " +prod.title()+ " a bien ete enregistre");

    }

    @Override
    public void getProduitByName(Connection connection, String name) throws SQLException {

        String sql = "SELECT * FROM produits WHERE name = ?";
        List <Produits> produitsList = new ArrayList<>();
        try (connection;
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet rs = preparedStatement.executeQuery()
        ) {

            while (rs.next()) {

                String id = rs.getString(produits.id());
                String title = rs.getString(produits.title());
                String type = rs.getString(produits.type());
                Integer price = rs.getInt(produits.price());
                Integer quantity = rs.getInt(produits.quantity());

                produitsList.add(new Produits(id, title, type, price, quantity));

            }
            produitsList.forEach(p->System.out.println(p.toString()));
        }

    }

    @Override
    public void getAllProduit(Connection connection) throws SQLException {

        String sql = "SELECT * FROM produits WHERE ";
        List <Produits> produitsList = new ArrayList<>();
        try (connection;
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet rs = preparedStatement.executeQuery()
        ) {

            while (rs.next()) {

                String id = rs.getString(produits.id());
                String title = rs.getString(produits.title());
                String type = rs.getString(produits.type());
                Integer price = rs.getInt(produits.price());
                Integer quantity = rs.getInt(produits.quantity());

                produitsList.add(new Produits(id, title, type, price, quantity));

            }
            produitsList.forEach(p->System.out.println(p.toString()));
    }}


    @Override
    public void updateProduitQuantity(Connection connection, String id ,Integer quantity) throws SQLException {
        String sql = "UPDATE produits SET quantity = ? WHERE id = ?";

        try (connection;
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, quantity);
            preparedStatement.setString(2, id);
            preparedStatement.executeUpdate();
            System.out.println("a mise a jour a ete effectue");
        }
        System.out.println("fait !");

    }

    @Override
    public void updateProduitPrice(Connection connection, String id, Integer price) throws SQLException {
        String sql = "UPDATE produits SET price = ? WHERE id = ?";

        try (connection;
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, price);
            preparedStatement.setString(2, id);
            preparedStatement.executeUpdate();
            System.out.println("a mise a jour a ete effectue");
        }
        System.out.println("fait !");
    }

    @Override
    public void deleteProduitByName(Connection connection, String name) throws SQLException {
        String sql ="DELETE FROM produits WHERE name = ?";

        try (connection; PreparedStatement preparedStatement = connection.prepareStatement(sql)){
             if (preparedStatement.executeUpdate(name)==1)
                 System.out.println("ok !");
        }
    }
}
