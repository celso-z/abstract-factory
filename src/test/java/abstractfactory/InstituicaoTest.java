package abstractfactory;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class InstituicaoTest {
	 @Test
	 void deveGerarFrequenciasGraduacao() {
		 FabricaAbstrata fabrica = new FabricaGraduacao();
	     Instituicao instituicao = new Instituicao(fabrica);
	     assertEquals(100, instituicao.getFrequencia());
	 }

	    @Test
	    void deveEmitirFrequenciasEscolar() {
	        FabricaAbstrata fabrica = new FabricaEscola();
	        Instituicao instituicao = new Instituicao(fabrica);
	        assertEquals(10, instituicao.getFrequencia());
	    }

	    @Test
	    void deveEmitirDepartamentoGraduacao() {
	        FabricaAbstrata fabrica = new FabricaGraduacao();
	        Instituicao instituicao = new Instituicao(fabrica);
	        assertEquals("Computação", instituicao.getDepartamento());
	    }

	    @Test
	    void deveEmitirDepartamentoEscolar() {
	    	FabricaAbstrata fabrica = new FabricaEscola();
	        Instituicao instituicao = new Instituicao(fabrica);
	        assertEquals("Colégio Pio X", instituicao.getDepartamento());
	    }

}
