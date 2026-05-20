/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package jiddan.sistem_pengelolaan_data_movie.model;

import java.util.List;

/**
 *
 * @author MJNJ
 */
public interface MovieDAOInterface {
    void create(Movie movie);
    List<Movie> getAll();
    void update(Movie movie);
    void delete(String id);
}
