package ru.netology.afisha;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AfishaManagerTest {

    @Test
    void shouldAddMovie() {
        AfishaManager manager = new AfishaManager();
        Movie movie = new Movie("Бладшот");

        manager.add(movie);

        Movie[] all = manager.findAll();
        Movie[] expected = new Movie[]{new Movie("Бладшот")};
        assertArrayEquals(expected, all);
    }

    @Test
    void shouldFindAllMovies() {
        AfishaManager manager = new AfishaManager();

        manager.add(new Movie("Бладшот"));
        manager.add(new Movie("Вперёд"));

        Movie[] all = manager.findAll();
        Movie[] expected = new Movie[]{
                new Movie("Бладшот"),
                new Movie("Вперёд")
        };
        assertArrayEquals(expected, all);
    }

    @Test
    void shouldFindLastWithDefaultLimit() {
        AfishaManager manager = new AfishaManager();

        manager.add(new Movie("Бладшот"));
        manager.add(new Movie("Вперёд"));
        manager.add(new Movie("Отель Белград"));
        manager.add(new Movie("Джентельмены"));
        manager.add(new Movie("Человек-невидимка"));
        manager.add(new Movie("Тролли. Мировой тур"));

        Movie[] last = manager.findLast();
        Movie[] expected = new Movie[]{
                new Movie("Тролли. Мировой тур"),
                new Movie("Человек-невидимка"),
                new Movie("Джентельмены"),
                new Movie("Отель Белград"),
                new Movie("Вперёд")
        };
        assertArrayEquals(expected, last);
    }

    @Test
    void shouldFindLastWithCustomLimit() {
        AfishaManager manager = new AfishaManager(3);

        manager.add(new Movie("Бладшот"));
        manager.add(new Movie("Вперёд"));
        manager.add(new Movie("Отель Белград"));
        manager.add(new Movie("Джентельмены"));

        Movie[] last = manager.findLast();
        Movie[] expected = new Movie[]{
                new Movie("Джентельмены"),
                new Movie("Отель Белград"),
                new Movie("Вперёд")
        };
        assertArrayEquals(expected, last);
    }

    @Test
    void shouldFindLastWhenLessThanLimit() {
        AfishaManager manager = new AfishaManager(10);

        manager.add(new Movie("Бладшот"));
        manager.add(new Movie("Вперёд"));

        Movie[] last = manager.findLast();
        Movie[] expected = new Movie[]{
                new Movie("Вперёд"),
                new Movie("Бладшот")
        };
        assertArrayEquals(expected, last);
    }

    @Test
    void shouldFindLastWhenEmpty() {
        AfishaManager manager = new AfishaManager();

        Movie[] last = manager.findLast();
        Movie[] expected = new Movie[0];
        assertArrayEquals(expected, last);
    }

    @Test
    void shouldCreateManagerWithDefaultLimit() {
        AfishaManager manager = new AfishaManager();
        Movie[] emptyArray = new Movie[0];
        assertArrayEquals(emptyArray, manager.findAll());
    }

    @Test
    void shouldCreateManagerWithCustomLimit() {
        AfishaManager manager = new AfishaManager(7);
        Movie[] emptyArray = new Movie[0];
        assertArrayEquals(emptyArray, manager.findAll());
    }

    @Test
    void shouldReturnCorrectOrderForFindAll() {
        AfishaManager manager = new AfishaManager();

        manager.add(new Movie("Фильм 1"));
        manager.add(new Movie("Фильм 2"));
        manager.add(new Movie("Фильм 3"));

        Movie[] all = manager.findAll();
        Movie[] expected = new Movie[]{
                new Movie("Фильм 1"),
                new Movie("Фильм 2"),
                new Movie("Фильм 3")
        };

        assertArrayEquals(expected, all);
    }

    @Test
    void shouldReturnExactLimit() {
        AfishaManager manager = new AfishaManager(5);

        // Добавляем ровно 5 фильмов
        manager.add(new Movie("Фильм 1"));
        manager.add(new Movie("Фильм 2"));
        manager.add(new Movie("Фильм 3"));
        manager.add(new Movie("Фильм 4"));
        manager.add(new Movie("Фильм 5"));

        Movie[] last = manager.findLast();
        Movie[] expected = new Movie[]{
                new Movie("Фильм 5"),
                new Movie("Фильм 4"),
                new Movie("Фильм 3"),
                new Movie("Фильм 2"),
                new Movie("Фильм 1")
        };

        assertArrayEquals(expected, last);

        // Добавляем еще один
        manager.add(new Movie("Фильм 6"));
        last = manager.findLast();
        expected = new Movie[]{
                new Movie("Фильм 6"),
                new Movie("Фильм 5"),
                new Movie("Фильм 4"),
                new Movie("Фильм 3"),
                new Movie("Фильм 2")
        };

        assertArrayEquals(expected, last);
    }
}