public class Gato {  //Abstração do que o gato será
    //CARACTERISTICAS = Atributos da classe
    public String nome;
    public String cor_do_pelo;
    public String cor_dos_olhos;
    public String raca;
    public int idade;
    public boolean pedigree;

    //CONSTRUTOR
    public Gato(){}

    //AÇOES = Métodos da classe
    public void miar(){
        System.out.println(nome+" está miando.");
    }
    public void arranhar(String vitima, int quantidade){
        System.out.println(nome+" esta arranhando "+vitima+" "+quantidade+" vezes");
    }
    public void comer(){
        System.out.println(nome+" está comendo...");
    }
}
