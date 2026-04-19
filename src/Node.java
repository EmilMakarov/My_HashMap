public class Node<K, V> {
    K key;
    V value;
    Node<K, V> next;
    int hash;

    public Node(K key, V value, int hash, Node<K, V> next) {
        this.key = key;
        this.value = value;
        this.hash = hash;
        this.next = next;
    }

}

