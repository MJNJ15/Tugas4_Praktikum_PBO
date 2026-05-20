/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jiddan.sistem_pengelolaan_data_movie.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import jiddan.sistem_pengelolaan_data_movie.util.KoneksiDB;

/**
 *
 * @author MJNJ
 */
public class MovieDAOImplements implements MovieDAOInterface {

    @Override
    public void create(Movie movie) {
        try(Connection conn = KoneksiDB.getConnection()) {
            String judul = movie.getJudul();
            double alur = movie.getAlur();
            double penokohan = movie.getPenokohan();
            double akting = movie.getAkting();
            double nilai = movie.hitungNilai();
            
            String sql = "INSERT INTO movie( judul, alur, penokohan, akting, nilai) VALUES (?, ?, ?, ?, ?)";
            
            PreparedStatement ps = conn.prepareStatement(sql);
            
            ps.setString(1, judul);
            ps.setDouble(2, alur);
            ps.setDouble(3, penokohan);
            ps.setDouble(4, akting);
            ps.setDouble(5, nilai);
            
            ps.executeUpdate();
            
        }catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public List<Movie> getAll() {
        List<Movie> list = new ArrayList<>();

        try(Connection conn = KoneksiDB.getConnection()) {
            String sql = "SELECT * FROM movie";
            
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet result = ps.executeQuery();
            
            while (result.next()) {
                String id = result.getString("id");
                String judul = result.getString("judul");
                double alur = result.getDouble("alur");
                double penokohan = result.getDouble("penokohan");
                double akting = result.getDouble("akting");
                double nilai = result.getDouble("nilai");
                
                Movie movie = new Movie(judul, alur, penokohan, akting, nilai, id);
                
                list.add(movie);
            }
            
        }catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Error", JOptionPane.ERROR_MESSAGE);
        }
        
        return list;
    }

    @Override
    public void update(Movie movie) {
       try(Connection conn = KoneksiDB.getConnection()) {
            String id = movie.getId();
            String judul = movie.getJudul();
            double alur = movie.getAlur();
            double penokohan = movie.getPenokohan();
            double akting = movie.getAkting();
            double nilai = movie.hitungNilai();
            
            String sql = "UPDATE movie SET judul=?, alur=?,  penokohan=?, akting=?, nilai=? WHERE id=?";
            
            PreparedStatement ps = conn.prepareStatement(sql);
            
            ps.setString(1, judul);
            ps.setDouble(2, alur);
            ps.setDouble(3, penokohan);
            ps.setDouble(4, akting);
            ps.setDouble(5, nilai);
            ps.setString(6, id);
            
            ps.executeUpdate();
            
        }catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void delete(String id) {
        try(Connection conn = KoneksiDB.getConnection()) { 
            String sql = "DELETE FROM movie WHERE id=?";
            
            PreparedStatement ps = conn.prepareStatement(sql);
            
            ps.setString(1, id);
            
            ps.executeUpdate();
            
        }catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
