package segurancaMetadados;

public class Main {
    static void main() {
        Usuario usuario = new Usuario();
        System.out.println("Teste com Segurança: ");

        usuario.login();

        System.out.println("Teste sem seguranca: ");

        usuario.loginSemSenha();
    }


}
