package br.com.fiap;

public class UsaRadio {
    public static void main(String[] args) {
        // teste mocado
        // declaração e instanciação de um objeto
        Radio radio1 = new Radio();
        radio1.volume = 8;
        radio1.estacao = 89.1f;
        radio1.trocarEstacao(92.5f);
        radio1.aumentarVolume();
        radio1.aumentarVolume();
        System.out.printf("Estação: " + radio1.estacao + "\nVolume: " + radio1.volume);
    }
}
