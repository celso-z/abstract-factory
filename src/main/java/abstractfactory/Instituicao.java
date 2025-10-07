package abstractfactory;

import java.util.ArrayList;

public class Instituicao {
	private ArrayList<Aluno> alunos;
    private ArrayList<Professor> professores;
    
    public Instituicao(FabricaAbstrata fabrica) {
    	this.alunos = new ArrayList();
    	this.professores = new ArrayList();
        this.alunos.add(fabrica.createAluno());
        this.professores.add(fabrica.createProfessor());
    }
    public ArrayList<Integer> getFrequencias() {
    	ArrayList<Integer> list = new ArrayList();
        for(Aluno aluno: this.alunos){
        	list.add(aluno.getFrequencia());
        }
    	return list;
    }
    public ArrayList<String> getDepartamentos() {
    	ArrayList<String> list = new ArrayList();
        for(Professor professor: this.professores){
        	list.add(professor.getDepartamento());
        }
    	return list;
    }
}
