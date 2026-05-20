/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jiddan.sistem_pengelolaan_data_movie.model;

/**
 *
 * @author MJNJ
 */
abstract public class BaseEntity {  
    private final String id;

    public BaseEntity(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

}
