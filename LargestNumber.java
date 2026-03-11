import javax.jws.WebService;
import javax.jws.WebMethod;

@WebService(serviceName = "LargestNumber")
public class LargestNumber {

    @WebMethod(operationName = "findLargest")
    public int findLargest(int a, int b, int c) {

        int largest = a;

        if (b > largest) {
            largest = b;
        }

        if (c > largest) {
            largest = c;
        }

        return largest;
    }
}
