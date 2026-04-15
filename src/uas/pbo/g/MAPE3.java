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
public class MAPE3 {

    private double[] data;
    private double[] ramalan;
    private double[] kesalahan;
    private double[] PE;
    private double[] APE;
    private double MAPE;

    public MAPE3() {
        setData(data);
        setRamalan();
        hitungKesalahan();
        hitungPE();
        hitungAPE();
        setHitungMape();
    }

    public void setData(double[] data) {
        this.data = data;
    }

    public double[] getData() {
        return data;
    }

    public void setRamalan() {
        ramalan = new double[data.length];
        ramalan[0] = data[0];
        for (int i = 1; i < data.length; i++) {
            double ratarata = 0;
            for (int j = 0; j <= i; j++) {
                ratarata += data[j];
            }
            ramalan[i] = ratarata / (i + 1);
        }

    }

    public void setRamalan(double[] ramalan) {
        this.ramalan = ramalan;
    }

    public double[] getRamalan() {
        return ramalan;
    }

    public void hitungKesalahan() {
        kesalahan = new double[data.length];
        for (int i = 0; i < kesalahan.length; i++) {
            kesalahan[i] = data[i] - ramalan[i];
        }
    }

    public double[] getKesalahan() {
        return kesalahan;
    }

    public void hitungPE() {
        PE = new double[data.length];
        for (int i = 0; i < PE.length; i++) {
            this.PE[i] = kesalahan[i] / data[i] * 100;
        }
    }

    public double[] getPE() {
        return PE;
    }

    public void hitungAPE() {
        APE = new double[data.length];
        for (int i = 0; i < APE.length; i++) {
            this.APE[i] = Math.abs(PE[i]);
        }
    }

    public double[] getAPE() {
        return APE;
    }

    public void setHitungMape() {
        double TotalApe = 0;
        for (int i = 0; i < APE.length; i++) {
            TotalApe += APE[i];

        }
        MAPE = TotalApe / APE.length;
    }

    public double getMape() {
        return MAPE;
    }

    public void cetakData() {

        int maxDataLength = 0;
        int maxRamalanLength = 0;
        int maxKesalahanLength = 0;
        int maxPeLength = 0;
        int maxApeLength = 0;

        for (int i = 0; i < kesalahan.length; i++) {
            String dataStr = String.valueOf(data[i + 1]);
            String ramalanStr = String.valueOf(ramalan[i]);
            String kesalahanStr = String.valueOf(kesalahan[i]);
            String peStr = String.valueOf(PE[i]);
            String apeStr = String.valueOf(APE[i]);

            if (dataStr.length() > maxDataLength) {
                maxDataLength = dataStr.length();
            }
            if (ramalanStr.length() > maxRamalanLength) {
                maxRamalanLength = ramalanStr.length();
            }
            if (kesalahanStr.length() > maxKesalahanLength) {
                maxKesalahanLength = kesalahanStr.length();
            }
            if (peStr.length() > maxPeLength) {
                maxPeLength = peStr.length();
            }
            if (apeStr.length() > maxApeLength) {
                maxApeLength = apeStr.length();
            }

        }
        System.out.println(String.format("%-" + (maxDataLength + 2) + "s %-" + (maxRamalanLength + 2) + "s %-" + (maxKesalahanLength + 2) + "s %-" + (maxPeLength + 2) + "s %s", "Data", "Ramalan", "Kesalahan", "PE", "APE"));
        System.out.println(data[0]);
        System.out.println(String.format("%-" + (maxDataLength + 2) + "s %-" + (maxRamalanLength + 2) + "s %-" + (maxKesalahanLength + 2) + "s %-" + (maxPeLength + 2) + "s %s", data[0], ramalan[0], kesalahan[0], PE[0], APE[0]));

        for (int i = 1; i < kesalahan.length; i++) {
            String dataStr = String.valueOf(data[i]);
            String ramalanStr = String.valueOf(ramalan[i]);
            String kesalahanStr = String.valueOf(kesalahan[i]);
            String peStr = String.valueOf(PE[i]);
            String apeStr = String.valueOf(APE[i]);
            System.out.println(String.format("%-" + (maxDataLength + 2) + "s %-" + (maxRamalanLength + 2) + "s %-" + (maxKesalahanLength + 2) + "s %-" + (maxPeLength + 2) + "s %s", dataStr, ramalanStr, kesalahanStr, peStr, apeStr));
        }
        System.out.println("\t\t " + ramalan[19]);
        System.out.println("MAPE: " + getMape());

    }

}
