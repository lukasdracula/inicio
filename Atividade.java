import java.util.Scanner;
class AtividadePratica {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int senha = (1234);
        int tentativa = (2);
        System.out.print("Digite a senha: ");
        int senhadigitada = entrada.nextInt();
        if (senhadigitada == senha) {
            System.out.println("Correto! Acesso liberado.");
        } else {
            System.out.println("Tente novamente: ");
            System.out.println("Só tem 1 tentativa: ");
            senhadigitada = entrada.nextInt();
            if (senhadigitada == senha) {
                System.out.println("Correto! Acesso liberado.");
            } else {
                System.out.println("Bloqueado! Redefinir senha.");
                entrada.close();
            }

        }
    }
}