import dao.DisciplinaDAO;
import dao.DisciplinaDAOImp;
import db.DB;
import model.Disciplina;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        DisciplinaDAO dao = new DisciplinaDAOImp(DB.getConexao());

        // testando insert
        System.out.println("=== INSERT ===");
        Disciplina d1 = new Disciplina("Programação Orientada a Objetos II", 80);
        dao.insert(d1);
        System.out.println(d1);

        Disciplina d2 = new Disciplina("Estrutura de Dados", 60);
        dao.insert(d2);
        System.out.println(d2);

        // testando findById
        System.out.println("\n=== FIND BY ID ===");
        Disciplina encontrada = dao.findById(d1.getIdDisciplina());
        System.out.println(encontrada);

        // testando update
        System.out.println("\n=== UPDATE ===");
        d1.setNomedisciplina("POO II - Padrões de Projeto");
        d1.setCargahoraria(100);
        dao.update(d1);
        System.out.println(dao.findById(d1.getIdDisciplina()));

        // testando findAll
        System.out.println("\n=== FIND ALL ===");
        List<Disciplina> lista = dao.findAll();
        for (Disciplina d : lista) {
            System.out.println(d);
        }

        // testando deleteById
        System.out.println("\n=== DELETE ===");
        dao.deleteById(d2.getIdDisciplina());
        System.out.println("Após deletar d2:");
        lista = dao.findAll();
        for (Disciplina d : lista) {
            System.out.println(d);
        }

        DB.closeConnection();
    }
}
