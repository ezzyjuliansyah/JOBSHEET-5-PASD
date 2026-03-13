package minggu5;

public class MainLatihanPraktikum {
    public static void main(String[] args) {

        int uts[] = { 78, 85, 90, 76, 92, 88, 80, 82 };
        int uas[] = { 82, 80, 87, 79, 90, 85, 86, 84 };

        LatihanPraktikum lt = new LatihanPraktikum();

        int maxUTS = lt.maxDC(uts, 0, uts.length - 1);
        System.out.println("Nilai UTS tertinggi (DC): " + maxUTS);

        int minUTS = lt.minDC(uts, 0, uts.length - 1);
        System.out.println("Nilai UTS terendah (DC): " + minUTS);

        double rataUAS = lt.rataBF(uas);
        System.out.println("Rata-rata nilai UAS (BF): " + rataUAS);
    }
}
