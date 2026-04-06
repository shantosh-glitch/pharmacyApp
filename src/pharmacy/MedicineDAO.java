package pharmacy;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MedicineDAO {

    public boolean addMedicine(Medicine m) throws SQLException {
        String sql = "INSERT INTO medicines (name, category, quantity, price, expiry_date, supplier) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, m.getName());
            ps.setString(2, m.getCategory());
            ps.setInt(3, m.getQuantity());
            ps.setDouble(4, m.getPrice());
            ps.setDate(5, Date.valueOf(m.getExpiryDate()));
            ps.setString(6, m.getSupplier());
            return ps.executeUpdate() > 0;
        }
    }

    public List<Medicine> getAllMedicines() throws SQLException {
        List<Medicine> list = new ArrayList<>();
        String sql = "SELECT * FROM medicines ORDER BY expiry_date ASC";
        try (Statement st = DBConnection.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    public boolean updateMedicine(Medicine m) throws SQLException {
        String sql = "UPDATE medicines SET name=?, category=?, quantity=?, price=?, expiry_date=?, supplier=? WHERE id=?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, m.getName());
            ps.setString(2, m.getCategory());
            ps.setInt(3, m.getQuantity());
            ps.setDouble(4, m.getPrice());
            ps.setDate(5, Date.valueOf(m.getExpiryDate()));
            ps.setString(6, m.getSupplier());
            ps.setInt(7, m.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteMedicine(int id) throws SQLException {
        String sql = "DELETE FROM medicines WHERE id=?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean checkoutMedicine(int id, int qty) throws SQLException {
        String fetchSql = "SELECT quantity FROM medicines WHERE id=?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(fetchSql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int current = rs.getInt("quantity");
                if (qty > current) return false;
                int newQty = current - qty;
                if (newQty == 0) return deleteMedicine(id);
                String updateSql = "UPDATE medicines SET quantity=? WHERE id=?";
                try (PreparedStatement ups = DBConnection.getConnection().prepareStatement(updateSql)) {
                    ups.setInt(1, newQty);
                    ups.setInt(2, id);
                    return ups.executeUpdate() > 0;
                }
            }
        }
        return false;
    }

    public List<Medicine> getExpiredMedicines() throws SQLException {
        List<Medicine> list = new ArrayList<>();
        String sql = "SELECT * FROM medicines WHERE expiry_date < CURDATE()";
        try (Statement st = DBConnection.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    public List<Medicine> getExpiringSoon(int days) throws SQLException {
        List<Medicine> list = new ArrayList<>();
        String sql = "SELECT * FROM medicines WHERE expiry_date >= CURDATE() AND expiry_date <= DATE_ADD(CURDATE(), INTERVAL ? DAY)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, days);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    public List<Medicine> searchMedicines(String keyword) throws SQLException {
        List<Medicine> list = new ArrayList<>();
        String sql = "SELECT * FROM medicines WHERE name LIKE ? OR category LIKE ? OR supplier LIKE ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            String k = "%" + keyword + "%";
            ps.setString(1, k);
            ps.setString(2, k);
            ps.setString(3, k);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    private Medicine mapRow(ResultSet rs) throws SQLException {
        return new Medicine(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("category"),
            rs.getInt("quantity"),
            rs.getDouble("price"),
            rs.getDate("expiry_date").toLocalDate(),
            rs.getString("supplier")
        );
    }
}