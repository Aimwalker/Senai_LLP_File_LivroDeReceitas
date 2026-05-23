import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RecipeBook {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Livro de Receitas ---");

        // 1. Recebe o nome da receita
        System.out.print("Digite o nome da receita: ");
        String recipeName = scanner.nextLine();

        // 2. Recebe os ingredientes
        List<String> ingredients = new ArrayList<>();
        System.out.println("\nDigite os ingredientes (descrição e quantidade). Digite 'fim' na descrição para parar.");
        int ingredientCount = 1;
        while (true) {
            System.out.print("Ingrediente " + ingredientCount + " - Descrição: ");
            String description = scanner.nextLine();
            if (description.equalsIgnoreCase("fim")) {
                break;
            }
            System.out.print("Ingrediente " + ingredientCount + " - Quantidade: ");
            String quantity = scanner.nextLine();
            ingredients.add(description + " - " + quantity);
            ingredientCount++;
        }

        // 3. Recebe as instruções passo-a-passo
        List<String> instructions = new ArrayList<>();
        System.out.println("\nDigite as instruções passo-a-passo. Digite 'fim' para parar.");
        int stepCount = 1;
        while (true) {
            System.out.print("Passo " + stepCount + ": ");
            String instruction = scanner.nextLine();
            if (instruction.equalsIgnoreCase("fim")) {
                break;
            }
            instructions.add(instruction);
            stepCount++;
        }

        // 4. Salva em um arquivo
        String fileName = recipeName.replaceAll("[^a-zA-Z0-9.-]", "_") + ".txt"; // Sanitize filename
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            // Nome da receita
            writer.write(recipeName);
            writer.newLine();
            writer.newLine(); // Pula uma linha

            // Ingredientes numerados
            writer.write("Ingredientes:");
            writer.newLine();
            for (int i = 0; i < ingredients.size(); i++) {
                writer.write((i + 1) + ". " + ingredients.get(i));
                writer.newLine();
            }
            writer.newLine(); // Pula uma linha

            // Instruções numeradas
            writer.write("Instruções:");
            writer.newLine();
            for (int i = 0; i < instructions.size(); i++) {
                writer.write((i + 1) + ". " + instructions.get(i));
                writer.newLine();
            }

            System.out.println("\nReceita '" + recipeName + "' salva com sucesso em '" + fileName + "'");

        } catch (IOException e) {
            System.err.println("Erro ao salvar a receita: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
