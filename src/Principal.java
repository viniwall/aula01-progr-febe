public class Principal {
    public static void main(String[] args) {
        Gato g1 = new Gato();
        Gato g2 = new Gato();
        g1.nome = "Lince";
        g2.nome = "Garfield";
        g1.idade = 2;
        g1.pedigree = true;
        g1.cor_do_pelo = "Branco";
        g1.cor_dos_olhos = "Azuis";
        g1.arranhar(g2.nome, 3);
        g1.comer();
    }
}
