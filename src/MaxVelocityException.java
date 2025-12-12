public class MaxVelocityException extends RuntimeException{
    public MaxVelocityException(double velocidade){
        super("Vehicle is at maximum speed.");
        System.out.println("Current speed: " + velocidade);
    }
}
