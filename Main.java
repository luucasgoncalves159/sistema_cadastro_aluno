

class Main {
    public static void main (String[] args) {
    try{
        
        Aluno aluno1 = new Aluno("Lucas",1,10);
        System.out.println(aluno1);
        System.out.println("Aluno criado com sucesso!");

    }catch (IllegalArgumentException e){
        System.out.println("Erro: " + e.getMessage());
    }
    
}

}