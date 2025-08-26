//Luiz Felipe Campos da Silva RM555591
package org.example;

public class Apdex {
    public String ApdexCalc(float fullScore, float toleratedScore, float satisfactoryScore){
        if ((satisfactoryScore + toleratedScore) > fullScore ){
            return "Erro";
        }
        float result = (satisfactoryScore + (toleratedScore / 2)) / fullScore;
        if (result <= 0.49){
            return "Inaceitável";
        }
        else if (result <= 0.69){
            return "Ruim";
        }
        else if (result <= 0.84){
            return "Razoável";
        }
        else if (result <= 0.93){
            return "Bom";
        }
        else if (result <= 1.0){
            return "Excelente";
        }
        else {
            return "Erro";
        }
    }
}
