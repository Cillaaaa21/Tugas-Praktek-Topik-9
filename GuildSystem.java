import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class GuildSystem {
    public static void main(String[] args) {
        System.out.println("=====SISTEM ROMBAGAN GUILD MAGES=====\n");

        // ^--- 1. SET (Pencegah KTP Dobel) ---
        // ^Menggunakan HashSet untuk memastikan data ID unik (tidak ada duplikat)
        Set<String> registeredID = new HashSet<>();
        
        //^Memasukkan 3 ID, dimana "A01" sengaja dimasukkan dua kali
        registeredID.add("A01");
        registeredID.add("A02");
        registeredID.add("A01"); // ^Upaya duplikasi, akan diabaikan oleh Set

        //^Output: Cetak ukuran Set (Hasilnya harus 2, bukan 3)
        System.out.println("1. PENCEGAH DATA DOBEL (Set):");
        System.out.println("   Total Member Terdaftar: " + registeredID.size());
        System.out.println("   (Bukti: A01 hanya terhitung 1x)\n");

        // ^--- 2. LIST (History Log) ---
        // ^Menggunakan ArrayList untuk menyimpan urutan login (Index 0, 1, 2...)
        ArrayList<String> loginHistory = new ArrayList<>();
        
        loginHistory.add("A01 logged in");
        loginHistory.add("A02 logged in");

        //^Output: Perulangan untuk menampilkan log
        System.out.println("2. RIWAYAT LOGIN (List):");
        for (String log : loginHistory) {
            System.out.println("   - " + log);
        }
        System.out.println();

        // ^--- 3. MAP (Database Job Class Cepat) ---
        // ^Menggunakan HashMap untuk relasi ID -> Job Class Langsung (O(1) lookup)
        Map<String, String> memberJob = new HashMap<>();
        
        //^Memasukkan data cepat (Key: ID, Value: Job)
        memberJob.put("A01", "Sniper");
        memberJob.put("A02", "Healer");

        //^Output: Ambil data Job ID "A02" secara instan
        System.out.println("3. DATABASE JOB CLASS (Map):");
        System.out.println("   Job Class ID A02: " + memberJob.get("A02"));
    }
}