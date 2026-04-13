 class VIP extends Member {
    public VIP(String id, String nama) {
        super(id, nama);
    }
    @Override
    public  String getTipe() {
        return "VIP";
    }
     @Override
     public int hitungPembayaran(int hargaDasar, int sesi) {
        int hrgDasar = hargaDasar * sesi;

        if(sesi > 5) {
            hrgDasar = hrgDasar - (int)(hrgDasar * 0.10);
        }
        int diskonVIP = (int)(hargaDasar * sesi * 0.15);
        int subTotal = hrgDasar - diskonVIP;

        int pajak = (int)(subTotal * 0.05);
        int total = subTotal + pajak;
        return Math.max(total, 0);
     }
 }
