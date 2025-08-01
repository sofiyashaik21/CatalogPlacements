import org.json.JSONObject;
import org.json.JSONArray;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class SecretFinder {

    public static void main(String[] args) throws Exception {
        // Reading input from the JSON file
        String content = new String(Files.readAllBytes(Paths.get("input.json")));
        JSONObject obj = new JSONObject(content);

        // Get the "n" value
        int n = obj.getInt("n");

        // Get the "roots" array from JSON
        JSONArray roots = obj.getJSONArray("roots");

        // Initialize an array of Roots
        List<Root> rootList = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            JSONObject root = roots.getJSONObject(i);

            // Decoding the 'y' value from base to integer
            String yEncoded = root.getString("y");
            int base = root.getInt("base");
            int y = Integer.parseInt(yEncoded, base);

            int x = root.getInt("x");

            // Add the root pair (x, decoded y)
            rootList.add(new Root(x, y));
        }

        // Calculate secret using Lagrange interpolation
        int secret = lagrangeInterpolation(rootList);
        System.out.println("The secret is: " + secret);
    }

    // Method to perform Lagrange Interpolation at x=0
    public static int lagrangeInterpolation(List<Root> roots) {
        double result = 0.0;

        // We interpolate at x = 0
        int x = 0;

        for (int i = 0; i < roots.size(); i++) {
            double term = roots.get(i).y * 1.0;
            for (int j = 0; j < roots.size(); j++) {
                if (i != j) {
                    double xi = roots.get(i).x;
                    double xj = roots.get(j).x;
                    term *= (x - xj) / (xi - xj);
                }
            }
            result += term;
        }

        return (int) Math.round(result); // or just (int)result, if always integer
    }

    // Root class to store x, y pairs
    static class Root {
        int x, y;

        Root(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }
}