import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;

class Day1 {
    void main() {
        Path inputFilePath = Path.of("input.txt");
        
        try {
            List<String> lines = Files.readAllLines(inputFilePath);
            Map<Integer, Integer> ids = new HashMap<>();
            
            for (String line : lines) {
                Integer id = Integer.parseInt(line);
                ids.put(id, ids.getOrDefault(id, 0) + 1);
            }

            int part1 = part1(ids);
            int part2 = part2(ids);
                
            System.out.println("Part 1: " + part1);
            System.out.println("Part 2: " + part2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    int part1(Map<Integer, Integer> ids) {
        return ids.entrySet().stream()
            .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
            .collect(Collectors.toList())
            .subList(0, 3)
            .stream()
            .map(entry -> entry.getKey())
            .reduce((a, b) -> a * b)
            .orElse(0);
    }
    
    int part2(Map<Integer, Integer> ids) {
        return ids.entrySet().stream()
            .sorted(Map.Entry.<Integer, Integer>comparingByValue())
            .collect(Collectors.toList())
            .subList(0, 3)
            .stream()
            .map(entry -> entry.getKey())
            .reduce((a, b) -> a * b)
            .orElse(0);
    }
}
