import java.util.ArrayList;

public class ControlePresenca {
    public static void main(String[] args) {

        ArrayList<String> alunos = new ArrayList<>();

        alunos.add("Ana");
        alunos.add("Wesley");
        alunos.add("Marley");

        System.out.println("Lista atual: ");
        for(String aluno : alunos){
            System.out.println(aluno);
        }

        alunos.remove(1);

        System.out.println("Lista Final:");
        for (String aluno : alunos) {

            System.out.println(aluno);
        }
    }
}
