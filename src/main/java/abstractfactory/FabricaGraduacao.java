package abstractfactory;

public class FabricaGraduacao implements FabricaAbstrata {

	@Override
	public Aluno createAluno() {
		return new AlunoGraduacao();
	}

	@Override
	public Professor createProfessor() {
		return new ProfessorGraduacao();
	}

}
