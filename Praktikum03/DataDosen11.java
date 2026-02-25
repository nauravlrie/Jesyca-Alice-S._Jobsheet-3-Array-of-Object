public class DataDosen11 {
    static void dataSemuaDosen (Dosen11[] arrayOfDosen) {
        System.out.println("=== DATA DOSEN ====");
        for (Dosen11 dosen : arrayOfDosen) {
            dosen.cetakInfo();
        }
    } 
    static void jumlahDosenPerJenisKelamin(Dosen11[] arrayOfDosen) {
        int laki = 0;
        int perempuan = 0;

        for (Dosen11 dosen : arrayOfDosen) {
            if (dosen.jenisKelamin) {
                laki++;
            } else {
                perempuan++;
            }
        }
        System.out.println("Jumlah Dosen Laki-laki: " + laki);
        System.out.println("Jumlah Dosen Perempuan: " + perempuan);
    }

    static void rerataUsiaDosenPerJenisKelamin(Dosen11[] arrayOfDosen) {
        int totalLaki = 0, totalPerempuan = 0;
        int laki = 0, perempuan = 0;

        for (Dosen11 dosen : arrayOfDosen) {
            if (dosen.jenisKelamin) {
                totalLaki += dosen.usia;
                laki++;
            } else {
                totalPerempuan += dosen.usia;
                perempuan++;
            }
         }

        if (laki > 0)
            System.out.println("Rata-rata Usia Laki-laki   : " + (totalLaki / laki));
        if (perempuan > 0)
            System.out.println("Rata-rata Usia Perempuan : " + (totalPerempuan / perempuan));
    }
    static void infoDosenPalingTua(Dosen11[] arrayOfDosen) {
        Dosen11 tertua = arrayOfDosen[0];

        for (Dosen11 dosen : arrayOfDosen) {
            if (dosen.usia > tertua.usia) {
                tertua = dosen;
            }
        }

        System.out.println("=== Dosen Paling Tua ===");
        tertua.cetakInfo();
    }

    static void infoDosenPalingMuda(Dosen11[] arrayOfDosen) {
        Dosen11 termuda = arrayOfDosen[0];

        for (Dosen11 dosen : arrayOfDosen) {
            if (dosen.usia < termuda.usia) {
                termuda = dosen;
            }
        }

        System.out.println("=== Dosen Paling Muda ===");
        termuda.cetakInfo();
    }
}
