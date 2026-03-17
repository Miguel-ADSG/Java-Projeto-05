package br.com.fiap;

public class UsaArCondicionado {
    public static void main(String[] args) {
        ArCondicionado arCod1 = new ArCondicionado();
        arCod1.temperatura = 19;
        arCod1.modo = "Turbo";
        arCod1.trocarModo("Ambiente");
        arCod1.diminuirTemperatura();
        arCod1.diminuirTemperatura();
        arCod1.diminuirTemperatura();
        System.out.println("Modo: " + arCod1.modo + "\nTemperatura: " + arCod1.temperatura);
    }
}
