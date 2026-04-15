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
public class Statistik extends MAPE3 {

    public Statistik(double[] data) {
        setData(data);
        setRamalan();
        hitungKesalahan();
        hitungPE();
        hitungAPE();
        setHitungMape();
    }

    public void setRamalan() {
        double min = getData()[0];
        double max = getData()[0];
        for (int i = 0; i < getData().length; i++) {
            if (getData()[i] <= min) {
                min = getData()[i];
            } else if (getData()[i] > max) {
                max = getData()[i];
            }
        }
        double ramalanData[] = new double[getData().length];
        for (int i = 0; i < ramalanData.length; i++) {
            ramalanData[i] = (min + max) / 2;
        }
        super.setRamalan(ramalanData);

    }

    public void cetakData() {
        System.out.println("Data\tRamalan\tKesalahan\tPE\tAPE");
        for (int i = 0; i < getData().length - 1; i++) {
            System.out.println(getData()[i] + "\t" + getRamalan()[i] + "\t" + getKesalahan()[i] + "\t" + getPE()[i] + "\t" + getAPE()[i]);
        }
        System.out.println(getData()[9] + "\t" + getRamalan()[9] + "\t" + getKesalahan()[9] + "\t" + getPE()[8] + "\t" + getAPE()[8]);
        System.out.println("Mape = " + getMape());
    }
}
