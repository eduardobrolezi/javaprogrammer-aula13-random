//package dois.exemplo;
//
//import java.io.IOException;
//import java.nio.file.Files;
//import java.nio.file.Path;
//import java.nio.file.Paths;
//
//public class ExemploDois {
//    public static void main(String[] args) {
//        try {
//            // Caminho da pasta e do arquivo
//            Path pasta = Paths.get("D:\\JavaProgrammer\\Decima Terceira Aula\\exemploAleatorio\\resources");
//            Path arquivo = pasta.resolve("poema.txt");
//
//            // Cria a pasta se não existir
//            if (!Files.exists(pasta)) {
//                Files.createDirectories(pasta);
//            }
//
////            // Conteúdo do poema
////            String conteudo = """
////                    Vento sopra suave,
////                    Folhas dançam no chão,
////                    O tempo corre leve,
////                    No compasso do coração.
////                    """;
//
////            // Escreve o texto no arquivo
////            Files.writeString(arquivo, conteudo);
//
//            System.out.println("Arquivo criado com sucesso em: " + arquivo.toAbsolutePath());
//
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
//
//        try{
//
//            Path arquivo = Paths.get("resources\\poema.txt");
//            Path novaPasta = Paths.get("resources\\textos\\rascunho\\vazio");
//            Path pasta = Paths.get("D:\\JavaProgrammer\\Decima Terceira Aula\\ exemploAleatorio");
//
//            if (!Files.exists(arquivo)) {
//                System.out.println("O item não existe.");
//            } else if (!Files.exists(arquivo)) {
//                System.out.println("O item é um diretório.");
//            } else if (Files.isRegularFile(arquivo)){
//            System.out.println("O item é um arquivo.");
//        }
//
//        System.out.println(Files.size(arquivo));
//        Files.createDirectories(novaPasta);
//        Files.list(pasta).forEach(f -> System.out.println(f.getFileName()));
//        } catch (IOException e){
//            e.printStackTrace();
//        }
//}
//}
