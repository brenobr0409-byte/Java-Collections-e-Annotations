package segurancaMetadados;

public class Usuario implements Autentificavel {
    @Override
    public void login() {
        System.out.println("Login seguro realizado com sucesso.");
    }

    @Deprecated
    public void loginSemSenha(){

        System.out.println("Login legado realizado (Inseguro).");
    }
}
