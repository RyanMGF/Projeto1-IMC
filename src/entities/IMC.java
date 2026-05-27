package entities;

public class IMC {
public String nome;
public Double peso;
public Double altura;

    public Double calcularIMC(){
        return peso/(altura*altura);

    }
    public String mostrarIMC(){
        if (calcularIMC()< 18.5){
            return "Magreza";
        } else if (calcularIMC() >= 18.5 && calcularIMC() <= 24.9){
            return"Normal";
        }  else if (calcularIMC() >= 25 && calcularIMC() <= 29.9){
            return"Sobrepeso";
        }  else if (calcularIMC() >= 30 && calcularIMC() <= 39.9){
            return "Obesidade grau II";
        } else if (calcularIMC() > 40) {
            return "Obesidade grau III";
        }
        else{
            return "Você tá ferrado";
        }
    }

    public String toString(){
        return String.format(
                "Nome: %s\n" +
                 "Peso: %.2f kg | Altura: %.2f m\n" +
                 "IMC: %.2f -> Classificação: %s", nome, peso, altura, calcularIMC(), mostrarIMC()
        );
    }
}
