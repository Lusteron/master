package Steps;

import Elementos.Elementos;
import Metodos.Metodos;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Steps {

	Elementos e = new Elementos();
	Metodos m = new Metodos();

	@Given("que acesso ambiente de testes {string}")
	public void que_acesso_ambiente_de_testes(String url) {
		m.abrirNavegador(url);
	}

	@When("quando clicar no botão abra sua conta")
	public void quando_clicar_no_botão_abra_sua_conta() throws InterruptedException {
		m.pausa(5000);
		m.clicar(e.getBtnAbraSuaConta());
	}

	@When("preencher o formulário de abertura de conta com {string} {string} {string} {string} {string}")
	public void preencher_o_formulário_de_abertura_de_conta_com(String nome, String telefone, String cpf,
			String dataNascimento, String email) throws InterruptedException {
		m.pausa(5000);
		m.preencherCampo(nome, e.getCampoNome());
		m.preencherCampo(telefone, e.getCampoTelefone());
		m.preencherCampo(cpf, e.getCampoCpf());
		m.preencherCampo(dataNascimento, e.getCampoDataNascimento());
		m.preencherCampo(email, e.getCampoEmail());
	}

	@When("clicar no checkbox autorizando")
	public void clicar_no_checkbox_autorizando() {
		m.clicar(e.getCampoMarcado());
	}

	@When("clicar no botão continuar")
	public void clicar_no_botão_continuar() {
		m.clicar(e.getBtnContinuar());
	}

	@Then("valido o texto {string}")
	public void valido_o_texto(String string) throws InterruptedException {
		m.pausa(5000);
		m.validadorDeTexto(e.getTexto1());
	}
	@Given("preencher o formulário de abertura de conta com {string} {string}")
	public void preencher_o_formulário_de_abertura_de_conta_com(String nomeEmpresarial, String cnpj) throws InterruptedException {
		m.pausa(3000);
	    m.preencherCampo(nomeEmpresarial, e.getCampoNomeEmpresarial());
	    m.preencherCampo(cnpj, e.getCampoCnpjEmpresarial());
	}

	@Given("clicar no checkbox autorizando cnpj")
	public void clicar_no_checkbox_autorizando_cnpj() {
	    m.clicar(e.getCampoMarcadoCnpj());
	}

	@Given("clicar no botão abri conta")
	public void clicar_no_botão_abri_conta() throws InterruptedException {
		m.pausa(2000);
		m.clicar(e.getBtnAbraSuaContaCnpj());
	 
	}

}

