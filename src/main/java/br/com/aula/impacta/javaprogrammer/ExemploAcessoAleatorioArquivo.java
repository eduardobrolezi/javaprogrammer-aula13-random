package br.com.aula.impacta.javaprogrammer;

import java.io.IOException;
import java.io.RandomAccessFile;

public class ExemploAcessoAleatorioArquivo {
    public static void main(String[] args) {
        try{
            RandomAccessFile randomico = new RandomAccessFile("GerarArquivo.txt", "rw");
            for (int i = 0; i < 7; i++) {
                randomico.seek(i);
                System.out.println(randomico.readChar());
            }
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}
