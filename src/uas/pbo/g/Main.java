/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package uas.pbo.g;

/**
 *
 * @author WINDOWS 11
 */
public class Main {

    public static void main(String[] args) {
        MAPE3 mp = new MAPE3();
        double data[] = {46.163, 46.998, 47.816, 48.311, 48.758, 49.164, 49.548, 49.9915, 50.315, 50.768};
        Statistik st = new Statistik(data);
        st.cetakData();
    }

}
