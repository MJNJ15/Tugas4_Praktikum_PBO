/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jiddan.sistem_pengelolaan_data_movie.controller;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import jiddan.sistem_pengelolaan_data_movie.model.Movie;
import jiddan.sistem_pengelolaan_data_movie.model.MovieDAOImplements;
import jiddan.sistem_pengelolaan_data_movie.view.MainMenuView;

/**
 *
 * @author MJNJ
 */
public class MainMenuController {
    private MainMenuView mainMenuView;
    private MovieDAOImplements movieDAO;
    private boolean statusSelectData;
    private List<Movie> movie;
    
    
    public MainMenuController(MainMenuView mMV) {
        mainMenuView = mMV;
        movieDAO = new MovieDAOImplements();
        statusSelectData = false;
        loadData();
        refreshTabel();
    }
    
    public List<Movie> getMovie() {
        return this.movie;
    }
    
    public void setMovie(List<Movie> m) {
        this.movie = m;
    }
    
    public void run() {
        mainMenuView.setVisible(true);
    }
    
    public void loadData() {
        try {
            List<Movie> list = movieDAO.getAll();
            setMovie(list);
        }catch (Exception e) {
            JOptionPane.showMessageDialog(null, e, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void refreshTabel() {
        try {
            DefaultTableModel model = mainMenuView.getTableModel();
            List<Movie> list = getMovie();
            model.setRowCount(0);
            for(Movie movie : list) {
               model.addRow(new Object[]{
                   movie.getJudul(),
                   (movie.getAlur()),
                   (movie.getPenokohan()),
                   (movie.getAkting()),
                   (movie.getNilai())
               });
            }
        } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void  tabelMovieMouseClickedHandle() {
        try {
            JTable tabelMovie = mainMenuView.getTabelMovie();
            int baris = tabelMovie.getSelectedRow();

            // ambil data dari tabel sesuai kolom
            String idSelect = movie.get(baris).getId();
            String judulSelect = tabelMovie.getValueAt(baris, 0).toString();
            String alurSelect = tabelMovie.getValueAt(baris, 1).toString();
            String penokohanSelect = tabelMovie.getValueAt(baris, 2).toString();
            String aktingSelect = tabelMovie.getValueAt(baris, 3).toString();
            String nilaiSelect = tabelMovie.getValueAt(baris, 4).toString();

            // set data ke field inputan
            mainMenuView.setIdSelect(idSelect);
            mainMenuView.setJudul(judulSelect);
            mainMenuView.setAlur(alurSelect);
            mainMenuView.setPenokohan(penokohanSelect);
            mainMenuView.setAkting(aktingSelect);
            mainMenuView.setNilai(nilaiSelect);
            statusSelectData = true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void  clearMouseClickedHandle() {
        try {
            mainMenuView.setIdSelect("");
            mainMenuView.setJudul("");
            mainMenuView.setAlur("");
            mainMenuView.setPenokohan("");
            mainMenuView.setAkting("");
            mainMenuView.setNilai("");
            statusSelectData = false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void updateMouseClickedHandle() {
        try {
            String idSelect = mainMenuView.getId();
            String judulSelect = mainMenuView.getJudul();
            double alurSelect = Double.parseDouble(mainMenuView.getAlur());
            double penokohanSelect = Double.parseDouble(mainMenuView.getPenokohan());
            double aktingSelect = Double.parseDouble(mainMenuView.getAkting());

            if (alurSelect > 5 ||  alurSelect < 0) {
                JOptionPane.showMessageDialog(null, "Input harus 0-5!", "Warning", JOptionPane.INFORMATION_MESSAGE);
                return;
            } else if (penokohanSelect > 5 || penokohanSelect < 0) {
                JOptionPane.showMessageDialog(null, "Input harus 0-5!", "Warning", JOptionPane.INFORMATION_MESSAGE);
                return;
            } else if (aktingSelect > 5 || aktingSelect < 0) {
                JOptionPane.showMessageDialog(null, "Input harus 0-5!", "Warning", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            movieDAO.update(new Movie(judulSelect, alurSelect, penokohanSelect, aktingSelect, 0, idSelect));
            JOptionPane.showMessageDialog(null, "Data Film Berhasil Diupdate!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            clearMouseClickedHandle();
            loadData();
            refreshTabel();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void deleteMouseClickedHandle() {
        try {
            String idSelect = mainMenuView.getId();

            int pilihan = JOptionPane.showConfirmDialog(null,
                    "Apakah Anda yakin ingin menghapus data ini?",
                    "Konfirmasi Hapus",
                    JOptionPane.YES_NO_OPTION);

            if (pilihan == JOptionPane.YES_OPTION) {
                movieDAO.delete(idSelect);
                JOptionPane.showMessageDialog(null, "Data Film Berhasil Dihapus!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Data Film Batal Dihapus!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            }

            clearMouseClickedHandle();
            loadData();
            refreshTabel();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void tambahMouseClickedHandle() {
        try {
            if(statusSelectData) {
                JOptionPane.showMessageDialog(null, "Masih Dalam Status Select Data!", "Warning", JOptionPane.INFORMATION_MESSAGE);
            }else {
                String judulSelect = mainMenuView.getJudul();
                double alurSelect = Double.parseDouble(mainMenuView.getAlur());
                double penokohanSelect = Double.parseDouble(mainMenuView.getPenokohan());
                double aktingSelect = Double.parseDouble(mainMenuView.getAkting());

                movieDAO.create(new Movie(judulSelect, alurSelect, penokohanSelect, aktingSelect, 0, ""));
                clearMouseClickedHandle();
                loadData();
                refreshTabel();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
