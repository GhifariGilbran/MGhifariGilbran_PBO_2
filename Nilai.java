// File: Nilai.java
public class Nilai {
    String nim, nama;
    double absen, tugas, uts, uas, akhir;

    void Nilai(String nim, String nama, double absen, double tugas, double uts, double uas) {
        this.nim = nim;
        this.nama = nama;
        this.absen = absen;
        this.tugas = tugas;
        this.uts = uts;
        this.uas = uas;

        // Hitung nilai akhir
        this.akhir = (0.1 * absen) + (0.2 * tugas) + (0.3 * uts) + (0.4 * uas);
    }

    void CetakNilai() {
        System.out.println("NIM              : " + nim);
        System.out.println("Nama             : " + nama);
        System.out.println("Nilai Absen[10%] : " + absen);
        System.out.println("Nilai Tugas[20%] : " + tugas);
        System.out.println("Nilai UTS [30%]  : " + uts);
        System.out.println("Nilai UAS [40%]  : " + uas);
        System.out.println("Nilai Akhir      : " + akhir);
    }
}
