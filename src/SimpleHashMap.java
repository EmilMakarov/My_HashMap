import java.util.Objects;

public class SimpleHashMap<K, V> {

    private Node<K, V>[] bucket;
    private int size;
    private int threshold;
    private static final float DEFAULT_LOAD_FACTOR = 0.75f;
    private static final int DEFAULT_CAPACITY = 16;


    public SimpleHashMap() {
        this(DEFAULT_CAPACITY, DEFAULT_LOAD_FACTOR);
    }

    public SimpleHashMap(int initialCapacity) {
        this(initialCapacity, DEFAULT_LOAD_FACTOR);
    }

    public SimpleHashMap(int initialCapacity, float loadFactor) {
        if (initialCapacity <= 0 || loadFactor <= 0) {
            throw new IllegalArgumentException("Illegal initial capacity or load factor");
        }
        this.threshold = (int) (initialCapacity * loadFactor);
        this.bucket = new Node[initialCapacity];

    }

    public int hash(Object key) {
        return (key == null) ? 0 : (key.hashCode()) ^ (key.hashCode() >>> 16);
    }

    public int index(int hash, int length) {
        return hash & (length - 1);
    }

    public int size() {
        return size;
    }

    public void resize() {
        Node<K, V>[] oldBuckets = bucket;
        int oldCapacity = oldBuckets.length;
        int newCapacity = oldCapacity << 1;
        threshold = (int) (newCapacity * DEFAULT_LOAD_FACTOR);
        Node<K, V>[] newBuckets = new Node[newCapacity];
        for (Node<K, V> oldBucket : oldBuckets) {
            while (oldBucket != null) {
                Node<K, V> next = oldBucket.next;
                int newIndex = index(oldBucket.hash, newCapacity);
                oldBucket.next = newBuckets[newIndex];
                newBuckets[newIndex] = oldBucket;
                oldBucket = next;
            }
        }
        bucket = newBuckets;
    }

    public V put(K key, V value) {
        int hash = hash(key);
        int index = index(hash, bucket.length);
        Node<K, V> node = bucket[index];
        while (node != null) {
            if (node.hash == hash && Objects.equals(node.key, key)) {
                V oldValue = node.value;
                node.value = value;
                return oldValue;
            }
            node = node.next;
        }
        Node<K, V> anotherNode = new Node<>(key, value, hash, bucket[index]);
        bucket[index] = anotherNode;
        size++;
        if (size >= threshold) {
            resize();
        }
        return null;
    }

    public V remove(K key) {
        int hash = hash(key);
        int index = index(hash, bucket.length);
        Node<K, V> prev = null;
        Node<K, V> node = bucket[index];
        while (node != null) {
            if (node.hash == hash && Objects.equals(node.key, key)) {
                if (prev == null) {
                    bucket[index] = node.next;

                } else prev.next = node.next;
                size--;
                return node.value;
            }
            prev = node;
            node = node.next;

        }
        return null;
    }

    public V get(K key) {
        int hash = hash(key);
        int index = index(hash, bucket.length);
        Node<K, V> node = bucket[index];
        while (node != null) {
            if (node.hash == hash && Objects.equals(node.key, key)) {
                return node.value;
            }
            node = node.next;
        }
        return null;
    }
}
