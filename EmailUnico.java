import java.util.HashSet;
import java.util.Scanner;

public class EmailUnico {
    
    // Função para normalizar o email
    public static String normalizarEmail(String email) {
        // Separar nome local e domínio
        String[] partes = email.split("@");
        String nomeLocal = partes[0];
        String dominio = partes[1];
        
        // Remover tudo após o primeiro '+'
        if (nomeLocal.contains("+")) {
            nomeLocal = nomeLocal.substring(0, nomeLocal.indexOf("+"));
        }
        
        // Remover todos os '.'
        nomeLocal = nomeLocal.replace(".", "");
        
        return nomeLocal + "@" + dominio;
    }
    
    public static int contarEmailsUnicos(String[] emails) {
        HashSet<String> emailsUnicos = new HashSet<>();
        
        for (String email : emails) {
            String emailNormalizado = normalizarEmail(email);
            emailsUnicos.add(emailNormalizado);
        }
        
        return emailsUnicos.size();
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== CONTADOR DE EMAILS ÚNICOS ===\n");
        
        System.out.print("Quantos emails você deseja informar? ");
        int quantidade = sc.nextInt();
        sc.nextLine(); // Consumir a quebra de linha
        
        String[] emails = new String[quantidade];
        
        System.out.println("Informe os emails (um por linha):");
        for (int i = 0; i < quantidade; i++) {
            System.out.print((i + 1) + ": ");
            emails[i] = sc.nextLine().trim();
        }
        
        int resultado = contarEmailsUnicos(emails);
        
        System.out.println("\n=== RESULTADO ===");
        System.out.println("Quantidade de emails únicos: " + resultado);
        
        // Mostrar quais são os emails únicos
        HashSet<String> emailsUnicos = new HashSet<>();
        System.out.println("\nEmails únicos:");
        for (String email : emails) {
            String normalizado = normalizarEmail(email);
            if (!emailsUnicos.contains(normalizado)) {
                emailsUnicos.add(normalizado);
                System.out.println("  - " + normalizado);
            }
        }
        
        sc.close();
    }
}
