import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.math.BigInteger;
import java.util.*;

public class PolynomialConstantFinder {
    public static void main(String[] args) throws Exception {
        // Change this to your JSON file path
        String filePath = "testcase.json";
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(new File(filePath));

        JsonNode keys = root.get("keys");
        int n = keys.get("n").asInt();
        int k = keys.get("k").asInt();
        int degree = k - 1;

        List<BigInteger> roots = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            JsonNode node = root.get(String.valueOf(i));
            if (node == null) continue;
            int base = node.get("base").asInt();
            String value = node.get("value").asText();
            BigInteger rootValue = new BigInteger(value, base);
            roots.add(rootValue);
        }

        // Only use the first 'degree' roots if more are provided
        if (roots.size() > degree) {
            roots = roots.subList(0, degree);
        }

        // Compute the constant term c = (-1)^degree * (r1 * r2 * ... * r_degree)
        BigInteger c = BigInteger.ONE;
        for (BigInteger r : roots) {
            c = c.multiply(r);
        }
        if (degree % 2 != 0) {
            c = c.negate();
        }

        System.out.println("Roots (decimal): " + roots);
        System.out.println("Degree: " + degree);
        System.out.println("Constant term c: " + c);
    }
}
