package fr.btsciel;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;

public class Ihm {
    public static void main(String[] args) {
        try {
            double min = Double.MAX_VALUE;
            double max = Double.MIN_VALUE;
            Path chemin = Paths.get("data.bin");
            Path cheminCible = Paths.get("cible.bin");
            double valeurtot = 0;
            OutputStream out = Files.newOutputStream(chemin);
            DataOutputStream dos = new DataOutputStream(out);
            Random rand = new Random();
            double[] monTableau = new double[7];
            double[] monTableauCible = new double[monTableau.length + 3];

            for (int i = 0; i < monTableau.length; i++) {
                monTableau[i] = rand.nextDouble(-10, 10);
            }
            for (int j = 0; j < monTableau.length; j++) {
                dos.writeDouble(monTableau[j]);
            }
            dos.close();

            System.out.println("\nFichier Data");
            InputStream in = Files.newInputStream(chemin);
            DataInputStream dis = new DataInputStream(in);
            for (int i = 0; i < monTableau.length; i++) {
                double valeur = dis.readDouble();
                monTableauCible[i] = valeur;
                valeurtot += valeur;
                System.out.println(valeur);
            }
            dis.close();

            double moyenne = valeurtot / monTableau.length;
            monTableauCible[monTableau.length] = moyenne;
            System.out.println("Moyenne : " + moyenne);
            for (Double d : monTableau) {
                if (d < min) {
                    min = d;
                }else if(d > max){
                    max = d;
                }
            }
            System.out.println("Max : " + max);
            monTableauCible[monTableau.length + 1] = max;
            System.out.println("Min : " + min);
            monTableauCible[monTableau.length + 2] = min;

            OutputStream outCible = Files.newOutputStream(cheminCible);
            DataOutputStream dosCible = new DataOutputStream(outCible);
            for (int i = 0; i < monTableauCible.length; i++) {
                dosCible.writeDouble(monTableauCible[i]);
            }
            dosCible.close();

            System.out.println("\nFichier Cible");
            InputStream inCible = Files.newInputStream(cheminCible);
            DataInputStream disCible = new DataInputStream(inCible);
            for (int i = 0; i < monTableauCible.length; i++) {
                double valeur = disCible.readDouble();
                System.out.println(valeur);
            }
            dis.close();


        }catch (Exception e){
            System.err.println("Erreur d'écriture " + e.getMessage());
        }

    }
}
