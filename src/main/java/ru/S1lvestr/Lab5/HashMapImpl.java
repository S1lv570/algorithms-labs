package ru.S1lvestr.Lab5;

import java.util.ArrayList;
import java.util.LinkedList;

public class HashMapImpl<V> implements HashMap<String, V> {
    private static final int TABLE_SIZE = 300007;
    private static final int A = 31;

    private static class Node<V> {
        int hash;
        String key;
        V value;

        Node(int hash, String key, V value) {
            this.hash = hash;
            this.key = key;
            this.value = value;
        }
    }

    private final ArrayList<LinkedList<Node<V>>> table = new ArrayList<>(TABLE_SIZE);

    public HashMapImpl() {
        for (int i = 0; i < TABLE_SIZE; i++) {
            this.table.add(null);
        }
    }

    /**
     * Алгоритм хеширования строк.
     *
     * @param value ключ, по которому сохранится значение в хэш-таблицу
     * @return значение хэша
     */
    private int hashByString(String value) {
        long hash = 0;
        for (Character ch : value.toCharArray()) {
            hash = (hash * A + ch) % TABLE_SIZE;
        }
        return (int) hash;
    }

    @Override
    public void put(String key, V value) {
        int hash = this.hashByString(key);
        LinkedList<Node<V>> bucket = this.table.get(hash); // Пытаемся достать корзинку
        if (bucket == null) {
            bucket = new LinkedList<>(); // Если корзинки нет, корзинку надо создать
            this.table.set(hash, bucket); // Ну и в табличку добавить
        }
        for (Node<V> node : bucket) { // Пробегаемся по корзинке
            if (node.key.equals(key)) {
                node.value = value; //  Если ключи равны, то это в любом случае рерайт значения
                return;
            }
        }
        // А дальше нам всё равно, что с бакетом там происходит.
        // Его не было? Мы создали. Пустой бакет цикл не пробегает,
        // а если он и был полон - мы проверили его на случай рерайта значения.
        // Так что теперь со чистой совестью просто кидаем в корзинку нашу ноду
        Node<V> node = new Node<>(hash, key, value);
        bucket.add(node);
    }

    @Override
    public V getValue(String key) {
        int hash = this.hashByString(key);
        LinkedList<Node<V>> bucket = this.table.get(hash);
        if (bucket == null) return null; // Корзинки - значит и значения нет
        for (Node<V> node : bucket) {
            if (node.key.equals(key)) return node.value;
        }
        return null; // Сработает, только если корзинка есть, а нужного ключа в ней нет
    }

    @Override
    public V delete(String key) {
        int hash = this.hashByString(key);
        LinkedList<Node<V>> bucket = this.table.get(hash);
        if (bucket == null) return null;
        for (int i = 0; i < bucket.size(); i++) {
            if (bucket.get(i).key.equals(key)) {
                Node<V> node = bucket.remove(i);
                if (bucket.isEmpty()) this.table.set(hash, null);
                return node.value;
            }
        }
        return null;
    }
}
