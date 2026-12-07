package ru.vsu.cs.group4.dend1t;

public class BookLibDemo {
    public static void main(String[] args) {
        Storage<Book> root = new Storage<>("library_data", 1, "Библиотека", "Главный зал");

        Storage<Book> shelf1 = new Storage<>(2, "Полка 1", "Русская классика");
        Storage<Book> shelf2 = new Storage<>(3, "Полка 2", "Поэзия");
        Storage<Book> slot1 = new Storage<>(4, "Ячейка 1", false);
        Storage<Book> duplicate = new Storage<>(5, "Полка 1", "Дубликат");

        root.addChildLast(shelf1);
        root.addChildLast(shelf2);
        root.addChildLast(duplicate);
        shelf1.addChildLast(slot1);

        Book book1 = new Book("Преступление и наказание", "Фёдор Достоевский", new String[]{"классика", "роман"});
        slot1.place(book1);

        Book book2 = new Book("Война и мир", "Лев Толстой", new String[]{"классика", "эпопея"});
        slot1.place(book2);

        System.out.println("Путь к ячейке 4: " + slot1.getFullPath());
        System.out.println("Книга: " + slot1.getDepot());

        FileManager.editBookTitle(slot1, "Идиот");
        FileManager.editBookAuthor(slot1, "Ф. М. Достоевский");
        FileManager.editBookTags(slot1, new String[]{"русская классика", "XIX век"});
        System.out.println("После редактирования: " + slot1.getDepot());

        Book taken = slot1.take();
        System.out.println("Взяли почитать: " + taken);
        System.out.println("Пустая: " + slot1.isEmpty() + ", зарезервирована: " + slot1.isReserved());
        System.out.println("Зарезервирована за: " + slot1.getReservedFor());

        slot1.pop();
        System.out.println("После pop() зарезервирована: " + slot1.isReserved());
        System.out.println("После pop() isEmpty: " + slot1.isEmpty());

        MyArrayList<Storage<Book>> children = root.getChildren();
        System.out.println("Дети корня:");
        for (int i = 0; i < children.size(); i++) {
            Storage<Book> child = children.get(i);
            System.out.println(" - " + child.getName() + " (" + child.getFullPath() + ")");
        }
    }
}