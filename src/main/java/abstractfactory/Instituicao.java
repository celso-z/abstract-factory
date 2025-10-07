package abstractfactory;

import java.util.ArrayList;

public class Instituicao {
	private Aluno aluno;
    private Professor professor;
    
    public Instituicao(FabricaAbstrata fabrica) {
    	this.aluno = fabrica.createAluno();
    	this.professor = fabrica.createProfessor();
    }
    public Integer getFrequencia() {
    	return this.aluno.getFrequencia();
    }
    public String getDepartamento() {
    	return this.professor.getDepartamento();
    }
}
