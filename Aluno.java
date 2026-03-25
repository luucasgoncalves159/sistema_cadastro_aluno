class Aluno {
    
    private String nome;
    private int matricula;
    private double nota;
    
    public Aluno(String nome, int matricula, double nota){
        this.nome = nome;
        this.matricula = matricula;
        setNota(nota);
        
    }
    
    public void setNota(double nota){

            if (nota < 0 || nota > 10){
                throw new IllegalArgumentException ("Nota invalida! Digite uma nota de 0 a 10");
            }
            this.nota = nota;
    
    }

    @Override
    public String toString (){
        return "Nome: " + nome + ", Matricula: " + matricula + ", Nota: " + nota;

    }
}