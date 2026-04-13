import java.util.ArrayList;
import java.util.List;

public class GymSystem {
    private List<Member> members = new ArrayList<>();

    public void addMember(String tipe, String id, String nama) {
        if (findMember(id) != null) {
            System.out.println("Member sudah terdaftar");
            return;
        }
        Member m;
        if (tipe.equalsIgnoreCase("REGULER")) {
            m = new Regular(id, nama);
        } else {
            m = new VIP(id, nama);
        }
        members.add(m);
        System.out.println(tipe.toUpperCase() + " " + id + " berhasil ditambahkan");
    }
    public void topUp(String id, int jumlah) {
        Member m = findMember(id);
        if (m == null) {
            System.out.println("Member tidak ditemukan");
            return;

        }
        m.topUp(jumlah);
        System.out.println("Saldo " + id + ": " + m.getSaldo());
    }
    public void buy(String id, String layanan, int sesi) {
        Member m = findMember(id);
        if (m == null) {
            System.out.println("Member tidak ditemukan");
            return;
        }
        int total = m.buy(layanan, sesi);
        if(total == -1) {
            System.out.println("Layanan tidak valid");
            return;
        }
        if (m.getSaldo() < total) {
            System.out.println("Saldo " + id + " tidak cukup");
            return;
        }
        m.topUp(-total);
        System.out.println("Total bayar " + id + ": " + total);
        System.out.println("Saldo " + id + ": " + m.getSaldo());
    }
    public void check(String id) {
        Member m = findMember(id);
        if (m == null) {
            System.out.println("Member tidak ditemukan");
            return;
        }
        System.out.println(m.getInfo());
    }
    public int count() {
        return members.size();
    }
    public Member findMember(String id) {
        for (Member m : members) {
            if (m.getId().equals(id))
                return m;
        }  return null;
    }
}
