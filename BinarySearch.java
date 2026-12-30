package assnm;
import java.util.Scanner;
public class BinarySearch {
        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            int[] ports = {21, 22, 25, 53, 80, 110, 143, 443, 3306};

            System.out.print("Enter port number: ");
            int port = sc.nextInt();

            int low = 0;
            int high = ports.length - 1;
            int comparisions =0;
            boolean found = false;

            while (low <= high) {

                int mid = (low + high) / 2;

                if (ports[mid] == port) {
                    System.out.println("Port found!");
                    System.out.println("Port Number: " + port);
                    System.out.println("Position: " + (mid + 1));
                    found = true;
                    break;
                }
                else if (ports[mid] < port) {
                    low = mid + 1;
                }
                else {
                    high = mid - 1;
                }
            }

            if (!found) {
                System.out.println("Port not found");
            }

            sc.close();
        }
    }

