import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

public class TaskBoard {
    private final Map<Integer, Task> tasks = new HashMap<>();

    public void add(Task task) {
        Objects.requireNonNull(task, "Задача не может быть null");

        if (tasks.containsKey(task.getId())) {
            throw new IllegalArgumentException(
                    "Задача с ID " + task.getId() + " уже существует"
            );
        }

        tasks.put(task.getId(), task);
    }

    public Optional<Task> findById(int id) {
        return Optional.ofNullable(tasks.get(id));
    }

    public boolean remove(int id) {
        return tasks.remove(id) != null;
    }

    public List<Task> getAll() {
        return new ArrayList<>(tasks.values());
    }

    public List<String> openTitlesFor(String assignee) {
        Objects.requireNonNull(assignee, "Исполнитель не может быть null");

        return tasks.values().stream()
                .filter(task -> !task.isDone())
                .filter(task -> task.getAssignee().equals(assignee))
                .sorted(Comparator.comparingInt(Task::getPriority).reversed())
                .map(Task::getTitle)
                .collect(Collectors.toList());
    }

    public Map<String, List<Task>> groupByAssignee() {
        return tasks.values().stream()
                .collect(Collectors.groupingBy(Task::getAssignee));
    }
}