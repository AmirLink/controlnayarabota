import java.util.List;

public class Main {
    public static void main(String[] args) {
        TaskBoard board = new TaskBoard();

        board.add(new Task(1, "Изобрести летающий чайник", "Пин", 5, false));
        board.add(new Task(2, "Придумать авантюру до обеда", "Крош", 4, false));
        board.add(new Task(3, "Съесть всё варенье", "Крош", 5, false));
        board.add(new Task(4, "Протереть коллекцию кактусов", "Ёжик", 3, false));
        board.add(new Task(5, "Испечь пирожки на всю поляну", "Совунья", 4, true));
        board.add(new Task(6, "Сочинить оду осеннему листу", "Бараш", 2, false));

        System.out.println("=== Доска дел Ромашковой долины ===");
        board.getAll().forEach(System.out::println);

        System.out.println("\n=== Что там у Кроша? ===");
        System.out.println(board.openTitlesFor("Крош"));

        System.out.println("\n=== Кто чем занят ===");
        board.groupByAssignee().forEach((hero, tasks) -> {
            System.out.println(hero + ":");
            tasks.forEach(task -> System.out.println("  - " + task.getTitle()));
        });

        System.out.println("\n=== Поиск задач ===");
        System.out.println("Задача 1: " + board.findById(1).map(Task::getTitle).orElse("потерялась"));
        System.out.println("Задача 42: " + board.findById(42).map(Task::getTitle).orElse("Ёлки-иголки, такой нет!"));

        System.out.println("\n=== Бараш передумал ===");
        System.out.println("Ода удалена: " + board.remove(6));
        System.out.println("Удалить ещё раз: " + board.remove(6));

        List<Task> copy = board.getAll();
        copy.clear();
        System.out.println("\nНюша стёрла копию списка, а на доске всё ещё задач: " + board.getAll().size());
    }
}