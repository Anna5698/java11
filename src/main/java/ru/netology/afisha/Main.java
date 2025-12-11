package ru.netology.afisha;

public class Main {
    public static void main(String[] args) {
        AfishaManager manager = new AfishaManager();

        manager.add(new Movie("Бладшот"));
        manager.add(new Movie("Вперёд"));
        manager.add(new Movie("Отель Белград"));
        manager.add(new Movie("Джентельмены"));
        manager.add(new Movie("Человек-невидимка"));
        manager.add(new Movie("Тролли. Мировой тур"));
        manager.add(new Movie("Номер один"));

        System.out.println("Все фильмы:");
        for (Movie movie : manager.findAll()) {
            System.out.println(movie.getTitle());
        }

        System.out.println("\nПоследние добавленные (по умолчанию 5):");
        for (Movie movie : manager.findLast()) {
            System.out.println(movie.getTitle());
        }

        // Проверка с другим лимитом
        AfishaManager manager2 = new AfishaManager(3);
        manager2.add(new Movie("Фильм 1"));
        manager2.add(new Movie("Фильм 2"));
        manager2.add(new Movie("Фильм 3"));
        manager2.add(new Movie("Фильм 4"));

        System.out.println("\nС лимитом 3:");
        for (Movie movie : manager2.findLast()) {
            System.out.println(movie.getTitle());
        }
    }
}