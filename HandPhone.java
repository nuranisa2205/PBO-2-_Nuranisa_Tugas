public class HandPhone {
    String jenis_hp;
    int tahun_pembuatan;

    public HandPhone(String jenis_hp, int tahun_pembuatan) {
        this.jenis_hp = jenis_hp;
        this.tahun_pembuatan = tahun_pembuatan;
    }

    public String getJenis () {
        return jenis_hp;
    }

    public int getTahunPembuatan () {
        return tahun_pembuatan;
    }

    public static void main(String args[]) {
        HandPhone hp = new HandPhone("SAMSUNG",2020);
        System.out.println(hp.getJenis());
        System.out.println(hp.getTahunPembuatan());
    }

}