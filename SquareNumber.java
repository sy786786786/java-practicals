import javax.jws.WebService;
import javax.jws.WebMethod;

@WebService(serviceName = "SquareNumber")
public class SquareNumber {

    @WebMethod(operationName = "square")
    public int square(int number) {

        int result = number * number;

        return result;
    }
}