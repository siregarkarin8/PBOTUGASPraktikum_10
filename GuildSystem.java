import java.io.*;
import java.util.ArrayList;

public class GuildSystem {
    public static void main(String[] args) {
        // ====== SKENARIO SAVE ======
        ArrayList<Member> guildMembers = new ArrayList<>();
        guildMembers.add(new Member("M001", "Alice"));
        guildMembers.add(new Member("M002", "Bob"));
        guildMembers.add(new Member("M003", "Charlie"));

        // Serialization (Save ke file)
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("guild_data.dat"))) {
            oos.writeObject(guildMembers);
            System.out.println("Data guild berhasil disimpan!");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // ====== SKENARIO LOAD ======
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("guild_data.dat"))) {
            // ⚠️ Downcasting ArrayList
            ArrayList<Member> loadedMembers = (ArrayList<Member>) ois.readObject();

            System.out.println("\nData guild hasil load:");
            for (Member m : loadedMembers) {
                System.out.println("ID: " + m.getId() + ", Nama: " + m.getNama());
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
