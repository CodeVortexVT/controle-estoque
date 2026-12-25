package io.github.codevortexvt.persistence;

import io.github.codevortexvt.model.Product;
import io.github.codevortexvt.model.ProductNotFoundException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Inventory {

    private final String url;

    public Inventory(String file) {
        this.url = "jdbc:sqlite:" + file;
    }

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(url);
    }

    public void createTable() throws SQLException {
        String sql = """
                CREATE TABLE IF NOT EXISTS inventory (
                id INTEGER PRIMARY KEY,
                name_product STRING NOT NULL,
                price REAL NOT NULL CHECK (preco >= 0),
                qty INTEGER NOT NULL DEFAULT 0 CHECK (qtd >= 0)
                """;
        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        }
    }

    public Product insert(Product product) throws SQLException {
        String sql = "INSERT INTO inventory(name_product, price, qty) VALUES (?,?,?)";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, product.getName());
            ps.setDouble(2, product.getPrice());
            ps.setInt(3, product.getQuantity());
            ps.executeUpdate();

            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT last_insert_rowid()")) {
                rs.next();
                return new Product(rs.getInt(1), product.getName(),
                        product.getPrice(), product.getQuantity());
            }
        }
    }

    public void update(Product product) throws SQLException {
        if (product.getId() <= 0) {
            throw new IllegalArgumentException("Este produto ainda não foi cadastrado no estoque.");
        }
        String sql = "UPDATE inventory SET name = ?, price = ?, quantity = ? WHERE id = ?";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, product.getName());
            ps.setDouble(2, product.getPrice());
            ps.setInt(3, product.getQuantity());
            ps.executeUpdate();
        }
    }

    public void delete(Product product) throws SQLException {
        if (product.getId() <= 0) {
            throw new IllegalArgumentException("Este produto ainda não foi cadastrado no estoque.");
        }
        String sql = "DELETE FROM inventory WHERE id = ?";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, product.getId());
            if (ps.executeUpdate() == 0) {
                throw new ProductNotFoundException(product.getId());
            }
        }
    }

    public Optional<Product> selectById(int id) throws SQLException {
        String sql = "SELECT name, price, quantity FROM inventory WHERE id = ?";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(readLine(rs)) : Optional.empty();
            }
        }
    }

    public List<Product> selectAll() throws SQLException {
        String sql = "Select name, price, quantity FROM inventory";
        List<Product> products = new ArrayList<>();
        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                products.add(readLine(rs));
            }

        }
        return products;
    }

    private Product readLine(ResultSet rs) throws SQLException {
        return new Product(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getDouble("price"),
                rs.getInt("quantity")
        );
    }

    public double totalValueInStock() throws SQLException{
        String sql = "SELECT COALESCE(SUM(price * quantity), 0) AS total_value FROM inventory";
        try(Connection conn = connect();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)){
            return rs.next() ? rs.getDouble("total_value") : 0.0;
        }
    }
}
