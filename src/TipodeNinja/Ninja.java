package TipodeNinja;

public class Ninja {
    public static void main(String[] args) {
        System.out.println("Esses sao os ninjas de konoha:");
        //Meu jeito
        //Ninja1;
        int Idade = 16;
        String Ninja1 = "Naruto";
        String NomedaMissao = "Tirando Passarinho da gaiola";
        String Objetivo = "Buscar refens";
        char Nivel = 'D';
        String StatusdaMissao1 = "Em andamento";

        //Verificar idade do ninja1
        if (Idade < 15) {
            if (Nivel == 'C' || Nivel == 'D') {
                StatusdaMissao1= "Concluida";


            } else {
                StatusdaMissao1= "Nao concluida";
            }

        } else {
            StatusdaMissao1 = "Concluida";
        }

        //Ninja2
        int Idade2 = 10;
        String Ninja2 = "Konohamaru";
        String NomedaMissao2 = "Virando homenzinho";
        String Objetivo2 = "Para dd fanatismo com o Naruto";
        char Nivel2 = 'S';
       String StatusdaMissao2 = "Em andamento";

        //Verificar idade do ninja2
        if (Idade2<15){
            if(Nivel2 == 'C' || Nivel2 == 'D' ){
                StatusdaMissao2 = "Concluida";

            }else
                StatusdaMissao2 = "Nao concluida, nao tem idade suficiente";


        }else
            StatusdaMissao2 = "Concluida";


        //Ninja3
        int Idade3 = 16;
        String Ninja3 = "Sasuke";
        String NomedaMissao3 = "Treino imersivo";
        String Objetivo3 = "Aumentar o odio pelo irmao";
        char Nivel3 = 'C';
        String StatusdaMissao3 = "Em andamento ";

        //Verificar idade do ninja2
        if(Idade3<16){

            if(Nivel3 == 'D' || Nivel3 == 'C'){
            StatusdaMissao3 = "Concluida";
            }else
            StatusdaMissao3 = "Nao concluida, nao tem idade suficiente";
        }else
            StatusdaMissao3 = "Concluida";

        System.out.println("Prmieiro Ninja:");
        System.out.println("Nome:" + Ninja1);
        System.out.println("Missao:" + NomedaMissao);
        System.out.println("Missao:" + Objetivo);
        System.out.println("Nivel:" + Nivel);
       //System.out.println("Status:" + StatusdaMissao1);
        System.out.println("Status da missão: " + StatusdaMissao1);//Precisva do System.out.println
        //para entrar na validação
        System.out.println("\n");
        System.out.println("-------------------------------");

        System.out.println("Segundo Ninja:");
        System.out.println("Nome:" + Ninja2);
        System.out.println("Missao:" + NomedaMissao2);
        System.out.println("Missao:" + Objetivo2);
        System.out.println("Nivel:" + Nivel2);
        //System.out.println("Status:" + StatusdaMissao2);
        System.out.println("\n");
        System.out.println("Status da missão2: " + StatusdaMissao2);
        System.out.println("-------------------------------"); // Só para deixar visualmente mais bonito

        System.out.println("Terceiro Ninja:");
        System.out.println("Nome:" + Ninja3);
        System.out.println("Missao:" + NomedaMissao3);
        System.out.println("Missao:" + Objetivo3);
        System.out.println("Nivel:" + Nivel3);
        //System.out.println("Status da missão2: " + StatusdaMissao3);
        System.out.println("Status:\n" + StatusdaMissao3);

    }

}