public class Vehicle{
    double velocidade;
    public Vehicle(double velocidadeInicial){
            this.velocidade = velocidadeInicial;
        }

        public double acccelerate(){
            this.velocidade *= 2;
            if(this.velocidade > 200){
                this.velocidade = 200;
                throw new MaxVelocityException(this.velocidade);
            }
            return this.velocidade;
        }

    public double getVelocidade() {
        return velocidade;
    }
}


