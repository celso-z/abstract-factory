package abstractfactory;

public class FabricaEscola implements FabricaAbstrata {

	@Override
	public Aluno createAluno() {
		return new AlunoEscolar();
	}

	@Override
	public Professor createProfessor() {
		return new ProfessorEscolar();
	}

}
