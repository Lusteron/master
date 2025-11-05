package Elementos;

import org.openqa.selenium.By;

public class Elementos {
	private By btnAbraSuaConta = By.xpath("//button[@title=\"Abra sua conta\"]");
	private By campoNome = By.id("nome");
	private By campoTelefone = By.id("celular");
	private By campoEmail = By.id("email");
	private By campoCpf = By.id("cpf");
	private By campoDataNascimento = By.id("dataNascimento");
	private By campoMarcado = By.xpath("//label[@for=\"conta-digital-pf\"]");
	private By btnContinuar = By.xpath("//button[@title=\"Continuar\"]");
	private By texto1 = By.xpath("//p[@class=\"sc-cPiKLX egBLiq\"]");
	
	private By campoNomeEmpresarial = By.xpath("//input[@placeholder=\"Digite o nome da empresa\"]");
	private By campoCnpjEmpresarial = By.xpath("//input[@placeholder=\"Digite o CNPJ da empresa\"]");
	private By campoMarcadoCnpj = By.xpath("//label[@class=\"fs-14 lh-17 form-label-check fs-12 lh-15\"]");
	private By btnAbraSuaContaCnpj = By.xpath("//a[@class=\"style__Button-sc-1hj702z-3 hPOFPh mt-3\"]");
	
	public By getCampoNomeEmpresarial() {
		return campoNomeEmpresarial;
	}
	public By getCampoCnpjEmpresarial() {
		return campoCnpjEmpresarial;
	}
	public By getCampoMarcadoCnpj() {
		return campoMarcadoCnpj;
	}
	public By getBtnAbraSuaContaCnpj() {
		return btnAbraSuaContaCnpj;
	}
	public By getBtnAbraSuaConta() {
		return btnAbraSuaConta;
	}
	public By getCampoNome() {
		return campoNome;
	}
	public By getCampoTelefone() {
		return campoTelefone;
	}
	public By getCampoEmial() {
		return campoEmail;
	}
	public By getCampoCpf() {
		return campoCpf;
	}
	public By getCampoDataNascimento() {
		return campoDataNascimento;
	}
	public By getCampoMarcado() {
		return campoMarcado;
	}
	public By getBtnContinuar() {
		return btnContinuar;
	}
	public By getCampoEmail() {
		return campoEmail;
	}
	public By getTexto1() {
		return texto1;
	}
	
}
