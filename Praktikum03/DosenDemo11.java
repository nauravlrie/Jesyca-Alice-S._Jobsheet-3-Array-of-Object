import java.util.Scanner;

public class DosenDemo11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        Dosen11[] arrayOfDosen = new Dosen11[3];

        String kode, nama;
        boolean jenisKelamin;
        int usia;


        for (int i = 0; i < 3; i++) {
            System.out.println("Masukkan Data Dosen ke-" + (i + 1));

            System.out.print("Kode : ");
            kode = sc.nextLine();

            System.out.print("Nama : ");
            nama = sc.nextLine();

            System.out.print("Jenis Kelamin (L/P) : ");
            String jk = sc.nextLine();
            jenisKelamin = jk.equalsIgnoreCase("L");

            System.out.print("Usia : ");
            usia = Integer.parseInt(sc.nextLine());

            System.out.println("------------------------------");

            arrayOfDosen[i] = new Dosen11(kode, nama, jenisKelamin, usia);
        }
        
        DataDosen11.dataSemuaDosen(arrayOfDosen);
        DataDosen11.jumlahDosenPerJenisKelamin(arrayOfDosen);
        DataDosen11.rerataUsiaDosenPerJenisKelamin(arrayOfDosen);
        DataDosen11.infoDosenPalingTua(arrayOfDosen);
        DataDosen11.infoDosenPalingMuda(arrayOfDosen);
    }
    
}
