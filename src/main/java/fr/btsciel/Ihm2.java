package fr.btsciel;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Ihm2 {
    public static void main(String[] args) {
        try {
            int jour = 18;
            int mois = 03;
            int annee = 2029;
            int[] monTableau = new int[3];
            Path chemin = Paths.get("date.bin");
            OutputStream out = Files.newOutputStream(chemin);
            DataOutputStream dos = new DataOutputStream(out);
            dos.writeInt(jour);
            dos.writeInt(mois);
            dos.writeInt(annee);

            InputStream in = Files.newInputStream(chemin);
            DataInputStream dis = new DataInputStream(in);
            int taille = monTableau.length;
            for (int i = 0; i < taille; i++) {
                monTableau[i] = dis.readInt();
                System.out.println(monTableau[i]);
            }
            LocalDate date = LocalDate.of(monTableau[2],monTableau[1],monTableau[0]);
            System.out.println(date);


        }catch (Exception e){
            System.err.println(e.getMessage());
        }
    }
}
