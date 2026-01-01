import br.com.dio.desafio.dominio.Bootcamp;
import br.com.dio.desafio.dominio.Curso;
import br.com.dio.desafio.dominio.Dev;
import br.com.dio.desafio.dominio.Mentoria;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Curso curso1 = new Curso();

        curso1.setTitulo("Curso Java");
        curso1.setDescricao("description java");
        curso1.setCargaHoraria(6);

        Mentoria mentoria1 = new Mentoria();
        mentoria1.setTitulo("Power Bank com IA");
        mentoria1.setDescricao("Tecnologias bancárias usando IA");
        mentoria1.setData(LocalDate.now());

//        System.out.println(curso1);
//        System.out.println(mentoria1);
//        System.out.println(mentoria1.calcularXp());

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setNome("Bootcamp CI&T Java");
        bootcamp.setDescricao("Descrição Bootcamp CI&T Java");
        bootcamp.getConteudos().add(curso1);
        bootcamp.getConteudos().add(mentoria1);

        Dev dev1 = new Dev();
        dev1.setNome("Pablo");
        dev1.inscreverBootcamp(bootcamp);
        System.out.println("Conteúdos Inscritos" + dev1.getConteudosInscritos());
        System.out.println("-");
        dev1.progredir();
        dev1.progredir();
        System.out.println("Conteúdos Inscritos" + dev1.getConteudosInscritos());
        System.out.println("Conteúdos Concluídos" + dev1.getConteudosConcluidos());
        System.out.println("XP: " + dev1.calcularTotalXp());

        System.out.println("--------------------------------");

        Dev dev2 = new Dev();
        dev2.setNome("Carlos");
        dev2.inscreverBootcamp(bootcamp);
        System.out.println("Conteúdos Inscritos" + dev2.getConteudosInscritos());
        System.out.println("-");
        dev2.progredir();
        System.out.println("Conteúdos Inscritos" + dev2.getConteudosInscritos());
        System.out.println("Conteúdos Concluídos" + dev2.getConteudosConcluidos());
        System.out.println("XP: " + dev2.calcularTotalXp());
    }
}