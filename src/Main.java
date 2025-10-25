import org.apache.catalina.startup.Tomcat;
import java.io.File;

public class Main {
    public static void main(String[] args) throws Exception {
        // Port for Tomcat
        int port = 8081;

        // Web content directory
        String webContentFolder = "Web/ROOT"; // create this folder in project root

        File webDir = new File(webContentFolder);
        if (!webDir.exists()) {
            System.out.println("Web folder not found: " + webDir.getAbsolutePath());
            return;
        }

        // Create Tomcat instance
        Tomcat tomcat = new Tomcat();
        tomcat.setPort(port);

        // Add webapp
        tomcat.addWebapp("/", webDir.getAbsolutePath());
        System.out.println("Webapp path: " + webDir.getAbsolutePath());

        // Disable JSP compilation errors for JDK 22 (optional, may need Eclipse JDT jar later)
        System.setProperty("org.apache.jasper.compiler.disablejsr199", "false");

        // Start Tomcat
        tomcat.start();
        System.out.println("Tomcat should now be listening on: " + port);

        // Keep Tomcat running
        tomcat.getServer().await();
    }
}
