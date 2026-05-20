/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package jiddan.sistem_pengelolaan_data_movie;

import jiddan.sistem_pengelolaan_data_movie.controller.MainMenuController;
import jiddan.sistem_pengelolaan_data_movie.view.MainMenuView;

/**
 *
 * @author MJNJ
 */
public class Sistem_Pengelolaan_Data_Movie {

    public static void main(String[] args) {
       MainMenuView mMV = new MainMenuView();
       MainMenuController mMC = new MainMenuController(mMV);
       mMV.setMainMenuController(mMC);
       mMC.run();
    }
}
