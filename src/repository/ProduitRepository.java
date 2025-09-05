package repository;

import entity.Produits;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public interface ProduitRepository {

    void insertProduits(Connection connection, List<Produits> produitsList ) throws SQLException;
    void insertProduit(Connection connection, Produits produits) throws SQLException;
    void getProduitByName(Connection connection, String name) throws SQLException;
    void getAllProduit(Connection connection) throws SQLException;
    void updateProduitQuantity(Connection connection, String id, Integer quantity) throws SQLException;
    void updateProduitPrice(Connection connection, String id, Integer price) throws SQLException;
    void deleteProduitByName(Connection connection, String name) throws SQLException;

}
