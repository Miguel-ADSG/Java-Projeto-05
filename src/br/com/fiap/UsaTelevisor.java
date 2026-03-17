package br.com.fiap;

public class UsaTelevisor {
    public static void main(String[] args) {
        Televisor televisor1 = new Televisor();
        televisor1.volume = 5;
        televisor1.canal = 7;
        televisor1.trocarCanal(200);
        televisor1.aumentarVolume();
        televisor1.aumentarVolume();
        televisor1.diminuirVolume();
        System.out.printf("Canal: " + televisor1.canal + "\nVolume: " + televisor1.volume);
    }
}
