package ru.vsu.cs.group4.dend1t;

public class BookLibDemo {
    public static void main(String[] args) {
        Storage<Book> storage = new Storage<>("library_data");

        Storage<Book>.Cell root = storage.new Cell(1, "Библиотека", "Главный зал");
        storage.setRoot(root);

        Storage<Book>.Cell shelf1 = storage.new Cell(2, "Полка 1", "Фантастика");
        Storage<Book>.Cell slot1 = storage.new Cell(4, "Ячейка 1", false);

        root.addChildLast(shelf1);
        shelf1.addChildLast(slot1);

        Book book = new Book("Дюна", "Фрэнк Герберт", new String[]{"фантастика", "классика"});
        slot1.place(book);

        System.out.println("Путь к ячейке 4: " + slot1.getFullPath());
        System.out.println("Занята ли ячейка 4: " + slot1.isReserved());
    }
}