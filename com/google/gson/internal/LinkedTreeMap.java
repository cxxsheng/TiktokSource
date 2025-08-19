package com.google.gson.internal;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.parcel.runtime.AutoParcelManager;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes49.dex */
public final class LinkedTreeMap<K, V> extends AbstractMap<K, V> implements Serializable, Parcelable {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final Parcelable.Creator<LinkedTreeMap> CREATOR = new C445510HSg(LinkedTreeMap.class);
    public static final Comparator<Comparable> NATURAL_ORDER = new Comparator<Comparable>() { // from class: com.google.gson.internal.LinkedTreeMap.1
        @Override // java.util.Comparator
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    };
    public Comparator<? super K> comparator;
    public LinkedTreeMap<K, V>.EntrySet entrySet;
    public final Node<K, V> header;
    public LinkedTreeMap<K, V>.KeySet keySet;
    public int modCount;
    public Node<K, V> root;
    public int size;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.root, i);
        parcel.writeInt(this.size);
        parcel.writeInt(this.modCount);
        parcel.writeParcelable(this.header, i);
        parcel.writeParcelable(this.entrySet, i);
        parcel.writeParcelable(this.keySet, i);
    }

    public static final class Node<K, V> implements Map.Entry<K, V>, Parcelable {
        public static final Parcelable.Creator<Node> CREATOR = new C445510HSg(Node.class);
        public int height;
        public final K key;
        public Node<K, V> left;
        public Node<K, V> next;
        public Node<K, V> parent;
        public Node<K, V> prev;
        public Node<K, V> right;
        public V value;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.parent, i);
            parcel.writeParcelable(this.left, i);
            parcel.writeParcelable(this.right, i);
            parcel.writeParcelable(this.next, i);
            parcel.writeParcelable(this.prev, i);
            AutoParcelManager autoParcelManager = AutoParcelManager.getInstance();
            K k = this.key;
            autoParcelManager.getClass();
            AutoParcelManager.LIZJ(k, i, parcel);
            AutoParcelManager autoParcelManager2 = AutoParcelManager.getInstance();
            V v = this.value;
            autoParcelManager2.getClass();
            AutoParcelManager.LIZJ(v, i, parcel);
            parcel.writeInt(this.height);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.value;
        }

        public Node() {
            this.prev = this;
            this.next = this;
        }

        public Node<K, V> first() {
            Node<K, V> node = this;
            for (Node<K, V> node2 = this.left; node2 != null; node2 = node2.left) {
                node = node2;
            }
            return node;
        }

        public Node<K, V> last() {
            Node<K, V> node = this;
            for (Node<K, V> node2 = this.right; node2 != null; node2 = node2.right) {
                node = node2;
            }
            return node;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            int iHashCode;
            K k = this.key;
            int iHashCode2 = 0;
            if (k == null) {
                iHashCode = 0;
            } else {
                iHashCode = k.hashCode();
            }
            V v = this.value;
            if (v != null) {
                iHashCode2 = v.hashCode();
            }
            return iHashCode ^ iHashCode2;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.key);
            sb.append("=");
            sb.append(this.value);
            return StringBuilderCache.release(sb);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.value;
            this.value = v;
            return v2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k = this.key;
            if (k == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k.equals(entry.getKey())) {
                return false;
            }
            V v = this.value;
            if (v == null) {
                if (entry.getValue() != null) {
                    return false;
                }
            } else if (!v.equals(entry.getValue())) {
                return false;
            }
            return true;
        }

        public Node(Parcel parcel) {
            this.prev = this;
            this.next = this;
            this.parent = (Node) parcel.readParcelable(Node.class.getClassLoader());
            this.left = (Node) parcel.readParcelable(Node.class.getClassLoader());
            this.right = (Node) parcel.readParcelable(Node.class.getClassLoader());
            this.next = (Node) parcel.readParcelable(Node.class.getClassLoader());
            this.prev = (Node) parcel.readParcelable(Node.class.getClassLoader());
            this.key = (K) AutoParcelManager.getInstance().LIZIZ(parcel);
            this.value = (V) AutoParcelManager.getInstance().LIZIZ(parcel);
            this.height = parcel.readInt();
        }

        public Node(Node<K, V> node, K k, Node<K, V> node2, Node<K, V> node3) {
            this.parent = node;
            this.key = k;
            this.height = 1;
            this.next = node2;
            this.prev = node3;
            node3.next = this;
            node2.prev = this;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public class EntrySet extends AbstractSet<Map.Entry<K, V>> implements Parcelable {
        public static final Parcelable.Creator<EntrySet> CREATOR = new C445510HSg(EntrySet.class);

        public EntrySet(Parcel parcel) {
            LinkedTreeMap.this = (LinkedTreeMap) parcel.readParcelable(LinkedTreeMap.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(LinkedTreeMap.this, i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new LinkedTreeMap<K, V>.LinkedTreeMapIterator<Map.Entry<K, V>>() { // from class: com.google.gson.internal.LinkedTreeMap.EntrySet.1
                @Override // java.util.Iterator
                public Map.Entry<K, V> next() {
                    return nextNode();
                }

                {
                    LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.size;
        }

        public EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if ((obj instanceof Map.Entry) && LinkedTreeMap.this.findByEntry((Map.Entry) obj) != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Node<K, V> nodeFindByEntry;
            if (!(obj instanceof Map.Entry) || (nodeFindByEntry = LinkedTreeMap.this.findByEntry((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedTreeMap.this.removeInternal(nodeFindByEntry, true);
            return true;
        }
    }

    public final class KeySet extends AbstractSet<K> implements Parcelable {
        public static final Parcelable.Creator<KeySet> CREATOR = new C445510HSg(KeySet.class);

        public KeySet(Parcel parcel) {
            LinkedTreeMap.this = (LinkedTreeMap) parcel.readParcelable(LinkedTreeMap.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(LinkedTreeMap.this, i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new LinkedTreeMap<K, V>.LinkedTreeMapIterator<K>() { // from class: com.google.gson.internal.LinkedTreeMap.KeySet.1
                @Override // java.util.Iterator
                public K next() {
                    return nextNode().key;
                }

                {
                    LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.size;
        }

        public KeySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (LinkedTreeMap.this.removeInternalByKey(obj) != null) {
                return true;
            }
            return false;
        }
    }

    public LinkedTreeMap() {
        this(NATURAL_ORDER);
    }

    private Object writeReplace() {
        return new LinkedHashMap(this);
    }

    public abstract class LinkedTreeMapIterator<T> implements Iterator<T> {
        public int expectedModCount;
        public Node<K, V> lastReturned;
        public Node<K, V> next;

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.next != LinkedTreeMap.this.header) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final void remove() {
            Node<K, V> node = this.lastReturned;
            if (node != null) {
                LinkedTreeMap.this.removeInternal(node, true);
                this.lastReturned = null;
                this.expectedModCount = LinkedTreeMap.this.modCount;
                return;
            }
            throw new IllegalStateException();
        }

        public final Node<K, V> nextNode() {
            Node<K, V> node = this.next;
            LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
            if (node != linkedTreeMap.header) {
                if (linkedTreeMap.modCount == this.expectedModCount) {
                    this.next = node.next;
                    this.lastReturned = node;
                    return node;
                }
                throw new ConcurrentModificationException();
            }
            throw new NoSuchElementException();
        }

        public LinkedTreeMapIterator() {
            this.next = LinkedTreeMap.this.header.next;
            this.expectedModCount = LinkedTreeMap.this.modCount;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedTreeMap<K, V>.EntrySet entrySet = this.entrySet;
        if (entrySet == null) {
            LinkedTreeMap<K, V>.EntrySet entrySet2 = new EntrySet();
            this.entrySet = entrySet2;
            return entrySet2;
        }
        return entrySet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedTreeMap<K, V>.KeySet keySet = this.keySet;
        if (keySet == null) {
            LinkedTreeMap<K, V>.KeySet keySet2 = new KeySet();
            this.keySet = keySet2;
            return keySet2;
        }
        return keySet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.root = null;
        this.size = 0;
        this.modCount++;
        Node<K, V> node = this.header;
        node.prev = node;
        node.next = node;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (findByObject(obj) != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Node<K, V> findByObject(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return find(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Node<K, V> nodeFindByObject = findByObject(obj);
        if (nodeFindByObject != null) {
            return nodeFindByObject.value;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        Node<K, V> nodeRemoveInternalByKey = removeInternalByKey(obj);
        if (nodeRemoveInternalByKey != null) {
            return nodeRemoveInternalByKey.value;
        }
        return null;
    }

    public Node<K, V> removeInternalByKey(Object obj) {
        Node<K, V> nodeFindByObject = findByObject(obj);
        if (nodeFindByObject != null) {
            removeInternal(nodeFindByObject, true);
        }
        return nodeFindByObject;
    }

    public LinkedTreeMap(Comparator<? super K> comparator) {
        this.header = new Node<>();
        this.comparator = comparator == null ? NATURAL_ORDER : comparator;
    }

    public Node<K, V> findByEntry(Map.Entry<?, ?> entry) {
        Node<K, V> nodeFindByObject = findByObject(entry.getKey());
        if (nodeFindByObject != null && equal(nodeFindByObject.value, entry.getValue())) {
            return nodeFindByObject;
        }
        return null;
    }

    private void rotateLeft(Node<K, V> node) {
        int i;
        int i2;
        Node<K, V> node2 = node.left;
        Node<K, V> node3 = node.right;
        Node<K, V> node4 = node3.left;
        Node<K, V> node5 = node3.right;
        node.right = node4;
        if (node4 != null) {
            node4.parent = node;
        }
        replaceInParent(node, node3);
        node3.left = node;
        node.parent = node3;
        int i3 = 0;
        if (node2 != null) {
            i = node2.height;
        } else {
            i = 0;
        }
        if (node4 != null) {
            i2 = node4.height;
        } else {
            i2 = 0;
        }
        int iMax = Math.max(i, i2) + 1;
        node.height = iMax;
        if (node5 != null) {
            i3 = node5.height;
        }
        node3.height = Math.max(iMax, i3) + 1;
    }

    private void rotateRight(Node<K, V> node) {
        int i;
        int i2;
        Node<K, V> node2 = node.left;
        Node<K, V> node3 = node.right;
        Node<K, V> node4 = node2.left;
        Node<K, V> node5 = node2.right;
        node.left = node5;
        if (node5 != null) {
            node5.parent = node;
        }
        replaceInParent(node, node2);
        node2.right = node;
        node.parent = node2;
        int i3 = 0;
        if (node3 != null) {
            i = node3.height;
        } else {
            i = 0;
        }
        if (node5 != null) {
            i2 = node5.height;
        } else {
            i2 = 0;
        }
        int iMax = Math.max(i, i2) + 1;
        node.height = iMax;
        if (node4 != null) {
            i3 = node4.height;
        }
        node2.height = Math.max(iMax, i3) + 1;
    }

    public LinkedTreeMap(Parcel parcel) {
        this(NATURAL_ORDER);
        this.root = (Node) parcel.readParcelable(Node.class.getClassLoader());
        this.size = parcel.readInt();
        this.modCount = parcel.readInt();
        this.header = (Node) parcel.readParcelable(Node.class.getClassLoader());
        this.entrySet = (EntrySet) parcel.readParcelable(EntrySet.class.getClassLoader());
        this.keySet = (KeySet) parcel.readParcelable(KeySet.class.getClassLoader());
    }

    private boolean equal(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj != null && obj.equals(obj2)) {
                return true;
            }
            return false;
        }
        return true;
    }

    private void replaceInParent(Node<K, V> node, Node<K, V> node2) {
        Node<K, V> node3 = node.parent;
        node.parent = null;
        if (node2 != null) {
            node2.parent = node3;
        }
        if (node3 != null) {
            if (node3.left == node) {
                node3.left = node2;
                return;
            } else {
                node3.right = node2;
                return;
            }
        }
        this.root = node2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        if (k != null) {
            Node<K, V> nodeFind = find(k, true);
            V v2 = nodeFind.value;
            nodeFind.value = v;
            return v2;
        }
        throw new NullPointerException("key == null");
    }

    private void rebalance(Node<K, V> node, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        while (node != null) {
            Node<K, V> node2 = node.left;
            Node<K, V> node3 = node.right;
            int i5 = 0;
            if (node2 != null) {
                i = node2.height;
            } else {
                i = 0;
            }
            if (node3 != null) {
                i2 = node3.height;
            } else {
                i2 = 0;
            }
            int i6 = i - i2;
            if (i6 == -2) {
                Node<K, V> node4 = node3.left;
                Node<K, V> node5 = node3.right;
                if (node5 != null) {
                    i4 = node5.height;
                } else {
                    i4 = 0;
                }
                if (node4 != null) {
                    i5 = node4.height;
                }
                int i7 = i5 - i4;
                if (i7 == -1 || (i7 == 0 && !z)) {
                    rotateLeft(node);
                } else {
                    rotateRight(node3);
                    rotateLeft(node);
                }
                if (z) {
                    return;
                }
            } else if (i6 == 2) {
                Node<K, V> node6 = node2.left;
                Node<K, V> node7 = node2.right;
                if (node7 != null) {
                    i3 = node7.height;
                } else {
                    i3 = 0;
                }
                if (node6 != null) {
                    i5 = node6.height;
                }
                int i8 = i5 - i3;
                if (i8 == 1 || (i8 == 0 && !z)) {
                    rotateRight(node);
                } else {
                    rotateLeft(node2);
                    rotateRight(node);
                }
                if (z) {
                    return;
                }
            } else if (i6 == 0) {
                node.height = i + 1;
                if (z) {
                    return;
                }
            } else {
                node.height = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            node = node.parent;
        }
    }

    public void removeInternal(Node<K, V> node, boolean z) {
        Node<K, V> nodeFirst;
        int i;
        if (z) {
            Node<K, V> node2 = node.prev;
            node2.next = node.next;
            node.next.prev = node2;
        }
        Node<K, V> node3 = node.left;
        Node<K, V> node4 = node.right;
        Node<K, V> node5 = node.parent;
        int i2 = 0;
        if (node3 != null) {
            if (node4 != null) {
                if (node3.height > node4.height) {
                    nodeFirst = node3.last();
                } else {
                    nodeFirst = node4.first();
                }
                removeInternal(nodeFirst, false);
                Node<K, V> node6 = node.left;
                if (node6 != null) {
                    i = node6.height;
                    nodeFirst.left = node6;
                    node6.parent = nodeFirst;
                    node.left = null;
                } else {
                    i = 0;
                }
                Node<K, V> node7 = node.right;
                if (node7 != null) {
                    i2 = node7.height;
                    nodeFirst.right = node7;
                    node7.parent = nodeFirst;
                    node.right = null;
                }
                nodeFirst.height = Math.max(i, i2) + 1;
                replaceInParent(node, nodeFirst);
                return;
            }
            replaceInParent(node, node3);
            node.left = null;
        } else if (node4 != null) {
            replaceInParent(node, node4);
            node.right = null;
        } else {
            replaceInParent(node, null);
        }
        rebalance(node5, false);
        this.size--;
        this.modCount++;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0025 A[PHI: r1 r5
      0x0025: PHI (r1v5 java.lang.Comparable) = (r1v4 java.lang.Comparable), (r1v7 java.lang.Comparable) binds: [B:16:0x0024, B:7:0x000e] A[DONT_GENERATE, DONT_INLINE]
      0x0025: PHI (r5v2 com.google.gson.internal.LinkedTreeMap$Node<K, V>) = (r5v0 com.google.gson.internal.LinkedTreeMap$Node<K, V>), (r5v5 com.google.gson.internal.LinkedTreeMap$Node<K, V>) binds: [B:16:0x0024, B:7:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0010  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x001f -> B:7:0x000e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.gson.internal.LinkedTreeMap.Node<K, V> find(K r8, boolean r9) {
        /*
            r7 = this;
            java.util.Comparator<? super K> r6 = r7.comparator
            com.google.gson.internal.LinkedTreeMap$Node<K, V> r5 = r7.root
            r2 = 0
            if (r5 == 0) goto L2c
            java.util.Comparator<java.lang.Comparable> r0 = com.google.gson.internal.LinkedTreeMap.NATURAL_ORDER
            if (r6 != r0) goto L24
            r1 = r8
            java.lang.Comparable r1 = (java.lang.Comparable) r1
        Le:
            if (r1 == 0) goto L25
            K r0 = r5.key
            int r4 = r1.compareTo(r0)
        L16:
            if (r4 != 0) goto L19
            return r5
        L19:
            if (r4 >= 0) goto L21
            com.google.gson.internal.LinkedTreeMap$Node<K, V> r0 = r5.left
        L1d:
            if (r0 == 0) goto L2d
            r5 = r0
            goto Le
        L21:
            com.google.gson.internal.LinkedTreeMap$Node<K, V> r0 = r5.right
            goto L1d
        L24:
            r1 = r2
        L25:
            K r0 = r5.key
            int r4 = r6.compare(r8, r0)
            goto L16
        L2c:
            r4 = 0
        L2d:
            if (r9 != 0) goto L30
            return r2
        L30:
            com.google.gson.internal.LinkedTreeMap$Node<K, V> r3 = r7.header
            r2 = 1
            if (r5 != 0) goto L65
            java.util.Comparator<java.lang.Comparable> r0 = com.google.gson.internal.LinkedTreeMap.NATURAL_ORDER
            if (r6 != r0) goto L5b
            boolean r0 = r8 instanceof java.lang.Comparable
            if (r0 != 0) goto L5b
            java.lang.ClassCastException r2 = new java.lang.ClassCastException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.Class r0 = r8.getClass()
            java.lang.String r0 = r0.getName()
            r1.append(r0)
            java.lang.String r0 = " is not Comparable"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        L5b:
            com.google.gson.internal.LinkedTreeMap$Node r1 = new com.google.gson.internal.LinkedTreeMap$Node
            com.google.gson.internal.LinkedTreeMap$Node<K, V> r0 = r3.prev
            r1.<init>(r5, r8, r3, r0)
            r7.root = r1
            goto L73
        L65:
            com.google.gson.internal.LinkedTreeMap$Node r1 = new com.google.gson.internal.LinkedTreeMap$Node
            com.google.gson.internal.LinkedTreeMap$Node<K, V> r0 = r3.prev
            r1.<init>(r5, r8, r3, r0)
            if (r4 >= 0) goto L80
            r5.left = r1
        L70:
            r7.rebalance(r5, r2)
        L73:
            int r0 = r7.size
            int r0 = r0 + 1
            r7.size = r0
            int r0 = r7.modCount
            int r0 = r0 + 1
            r7.modCount = r0
            return r1
        L80:
            r5.right = r1
            goto L70
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.LinkedTreeMap.find(java.lang.Object, boolean):com.google.gson.internal.LinkedTreeMap$Node");
    }
}
