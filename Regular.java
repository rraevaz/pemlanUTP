 class Regular extends Member {
    public Regular(String id, String nama) {
        super(id, nama);
    }
     @Override
     public String getTipe() {
         return "REGULER";
     }
    @Override
     public int hitungPembayaran(int hargaDasar, int sesi) {
        int hrgDasar = hargaDasar * sesi;

        if (sesi > 5) {
            hrgDasar = hrgDasar - (int)(hrgDasar * 0.10);
        }
        int pajak = (int)(hrgDasar * 0.05);
        int total = hrgDasar + pajak;

        return Math.max(total, 0);
    }

}
