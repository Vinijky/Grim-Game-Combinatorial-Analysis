import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Grim grim = new Grim();

        System.out.println("Diga o Graph: ");
        String graph = scanner.nextLine();
        grim.setGraph(graph);

        Grundy grundy = new Grundy(grim);
        int xor = grundy.xor();
        if(xor == 0){
            System.out.println("Jogador 2 favorável! ");
        }else{
            System.out.println("Jogador 1 favorável! ");
        }
    }
}