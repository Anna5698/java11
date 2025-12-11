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
        assertEquals(1, all.length);
        assertEquals("Бладшот", all[0].getTitle());
    }

    @Test
    void shouldFindAllMovies() {
        AfishaManager manager = new AfishaManager();

        manager.add(new Movie("Бладшот"));
        manager.add(new Movie("Вперёд"));

        Movie[] all = manager.findAll();
        assertEquals(2, all.length);
        assertEquals("Бладшот", all[0].getTitle());
        assertEquals("Вперёд", all[1].getTitle());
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
        assertEquals(5, last.length);
        assertEquals("Тролли. Мировой тур", last[0].getTitle());
        assertEquals("Человек-невидимка", last[1].getTitle());
    }

    @Test
    void shouldFindLastWithCustomLimit() {
        AfishaManager manager = new AfishaManager(3);

        manager.add(new Movie("Бладшот"));
        manager.add(new Movie("Вперёд"));
        manager.add(new Movie("Отель Белград"));
        manager.add(new Movie("Джентельмены"));

        Movie[] last = manager.findLast();
        assertEquals(3, last.length);
        assertEquals("Джентельмены", last[0].getTitle());
        assertEquals("Отель Белград", last[1].getTitle());
        assertEquals("Вперёд", last[2].getTitle());
    }

    @Test
    void shouldFindLastWhenLessThanLimit() {
        AfishaManager manager = new AfishaManager(10);

        manager.add(new Movie("Бладшот"));
        manager.add(new Movie("Вперёд"));

        Movie[] last = manager.findLast();
        assertEquals(2, last.length);
        assertEquals("Вперёд", last[0].getTitle());
        assertEquals("Бладшот", last[1].getTitle());
    }

    @Test
    void shouldFindLastWhenEmpty() {
        AfishaManager manager = new AfishaManager();

        Movie[] last = manager.findLast();
        assertEquals(0, last.length);
    }
}
