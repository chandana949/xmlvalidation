import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
public class DTDValidator {
   public static void main(String[] args) {
       try {
           System.out.println("DTD Validation Started...");
           DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
           factory.setValidating(true);
           factory.setNamespaceAware(true);
           factory.newDocumentBuilder().parse(new File("bookstore.xml"));
           System.out.println("No errors found.");
           System.out.println("XML is VALID according to DTD.");
       } catch (Exception e) {
           System.out.println("DTD Validation Error: " + e.getMessage());
       }
   }
}
