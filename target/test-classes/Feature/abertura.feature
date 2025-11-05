# Author: Luiz
@qualquercoisa
Feature: Validado o fluxo de cadastro de abertura de conta e
  I want to use this template for my feature file


  @formularioaberturacontapf
  Scenario Outline:: Validando Fluxo de Cadastro de Abertura de conta PF 
    #Given que acesse o banco inter 
    Given que acesso ambiente de testes "https://inter.co"
    When quando clicar no botão abra sua conta
   # And preencher o formulário de abertura de conta 
    And preencher o formulário de abertura de conta com <nome> <telefone> <cpf> <Data nascimento> <Email>
    And clicar no checkbox autorizando
    And clicar no botão continuar 
    Then valido o texto "Protinho! recebemos os seus dados"
    

    Examples: 
		|nome             | telefone    | cpf         | Data nascimento   | Email                  |
		|"Luiz fernando"  |"48984026760"|"12657639925"|"19/09/2000"       | "luizfas1909@gmail.com"|
	@formularioaberturacontapj
  Scenario Outline:: Validando Fluxo de Cadastro de Abertura de conta PJ 
    #Given que acesse o banco inter 
    Given que acesso ambiente de testes "https://inter.co/empresas/conta-digital/pessoa-juridica"
   # And preencher o formulário de abertura de conta 
    And preencher o formulário de abertura de conta com <nome empresarial> <cnpj>
    And clicar no checkbox autorizando cnpj
    And clicar no botão abri conta 
 
    

    Examples: 
		|nome empresarial      | cnpj                |
		|"Luiz fernando"       |"21022400000178"        |