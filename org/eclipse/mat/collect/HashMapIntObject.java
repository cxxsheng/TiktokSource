package org.eclipse.mat.collect;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes49.dex */
public final class HashMapIntObject<E> implements Serializable {
    public static final long serialVersionUID = 2;
    public int capacity;
    public transient int[] keys;
    public int limit;
    public int size;
    public int step;
    public transient boolean[] used;
    public transient E[] values;

    public interface Entry<E> {
        int getKey();

        E getValue();
    }

    public int size() {
        return this.size;
    }

    /* renamed from: org.eclipse.mat.collect.HashMapIntObject$3, reason: invalid class name */
    public class AnonymousClass3 implements Iterator<Entry<E>> {
        public int i = -1;
        public int n;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.n < HashMapIntObject.this.size) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public Entry<E> next() {
            int i;
            boolean[] zArr;
            do {
                i = this.i + 1;
                this.i = i;
                zArr = HashMapIntObject.this.used;
                if (i >= zArr.length) {
                    throw new NoSuchElementException();
                }
            } while (!zArr[i]);
            this.n++;
            return new Entry<E>() { // from class: org.eclipse.mat.collect.HashMapIntObject.3.1
                @Override // org.eclipse.mat.collect.HashMapIntObject.Entry
                public int getKey() {
                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                    return HashMapIntObject.this.keys[anonymousClass3.i];
                }

                @Override // org.eclipse.mat.collect.HashMapIntObject.Entry
                public E getValue() {
                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                    return HashMapIntObject.this.values[anonymousClass3.i];
                }
            };
        }

        public AnonymousClass3() {
        }
    }

    public Iterator<Entry<E>> entries() {
        return new AnonymousClass3();
    }

    public IteratorInt keys() {
        return new IteratorInt() { // from class: org.eclipse.mat.collect.HashMapIntObject.1
            public int i = -1;
            public int n;

            @Override // org.eclipse.mat.collect.IteratorInt
            public boolean hasNext() {
                if (this.n < HashMapIntObject.this.size) {
                    return true;
                }
                return false;
            }

            @Override // org.eclipse.mat.collect.IteratorInt
            public int next() {
                int i;
                HashMapIntObject hashMapIntObject;
                boolean[] zArr;
                do {
                    i = this.i + 1;
                    this.i = i;
                    hashMapIntObject = HashMapIntObject.this;
                    zArr = hashMapIntObject.used;
                    if (i >= zArr.length) {
                        throw new NoSuchElementException();
                    }
                } while (!zArr[i]);
                this.n++;
                return hashMapIntObject.keys[i];
            }
        };
    }

    public Iterator<E> values() {
        return new Iterator<E>() { // from class: org.eclipse.mat.collect.HashMapIntObject.2
            public int i = -1;
            public int n;

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.n < HashMapIntObject.this.size) {
                    return true;
                }
                return false;
            }

            @Override // java.util.Iterator
            public E next() {
                int i;
                HashMapIntObject hashMapIntObject;
                boolean[] zArr;
                do {
                    i = this.i + 1;
                    this.i = i;
                    hashMapIntObject = HashMapIntObject.this;
                    zArr = hashMapIntObject.used;
                    if (i >= zArr.length) {
                        throw new NoSuchElementException();
                    }
                } while (!zArr[i]);
                this.n++;
                return hashMapIntObject.values[i];
            }
        };
    }

    public HashMapIntObject() {
        this(10);
    }

    public void clear() {
        this.size = 0;
        this.used = new boolean[this.capacity];
    }

    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    public int[] getAllKeys() {
        int[] iArr = new int[this.size];
        int i = 0;
        int i2 = 0;
        while (true) {
            boolean[] zArr = this.used;
            if (i < zArr.length) {
                if (zArr[i]) {
                    iArr[i2] = this.keys[i];
                    i2++;
                }
                i++;
            } else {
                return iArr;
            }
        }
    }

    public Object[] getAllValues() {
        Object[] objArr = new Object[this.size];
        int i = 0;
        int i2 = 0;
        while (true) {
            boolean[] zArr = this.used;
            if (i < zArr.length) {
                if (zArr[i]) {
                    objArr[i2] = this.values[i];
                    i2++;
                }
                i++;
            } else {
                return objArr;
            }
        }
    }

    public HashMapIntObject(int i) {
        init(i);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        int i = 0;
        while (true) {
            boolean[] zArr = this.used;
            if (i < zArr.length) {
                if (zArr[i]) {
                    objectOutputStream.writeInt(this.keys[i]);
                    objectOutputStream.writeObject(this.values[i]);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public boolean containsKey(int i) {
        int i2 = Integer.MAX_VALUE & i;
        int i3 = this.capacity;
        while (true) {
            int i4 = i2 % i3;
            if (this.used[i4]) {
                if (this.keys[i4] == i) {
                    return true;
                }
                i2 = i4 + this.step;
                i3 = this.capacity;
            } else {
                return false;
            }
        }
    }

    private void init(int i) {
        this.capacity = PrimeFinder.findNextPrime(i);
        this.step = Math.max(1, PrimeFinder.findPrevPrime(i / 3));
        this.limit = (int) (this.capacity * 0.75d);
        clear();
        int i2 = this.capacity;
        this.keys = new int[i2];
        this.values = (E[]) new Object[i2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.step = Math.max(1, PrimeFinder.findPrevPrime(this.capacity / 3));
        int i = this.capacity;
        this.used = new boolean[i];
        this.keys = new int[i];
        this.values = (E[]) new Object[i];
        for (int i2 = 0; i2 < this.size; i2++) {
            putQuick(objectInputStream.readInt(), objectInputStream.readObject());
        }
    }

    private void resize(int i) {
        int i2;
        boolean[] zArr;
        int i3 = this.size;
        boolean[] zArr2 = this.used;
        int[] iArr = this.keys;
        E[] eArr = this.values;
        init(i);
        for (int i4 = 0; i4 < zArr2.length; i4++) {
            if (zArr2[i4]) {
                int i5 = iArr[i4];
                int i6 = Integer.MAX_VALUE & i5;
                int i7 = this.capacity;
                while (true) {
                    i2 = i6 % i7;
                    zArr = this.used;
                    if (!zArr[i2]) {
                        break;
                    }
                    i6 = i2 + this.step;
                    i7 = this.capacity;
                }
                zArr[i2] = true;
                this.keys[i2] = i5;
                this.values[i2] = eArr[i4];
            }
        }
        this.size = i3;
    }

    public E get(int i) {
        int i2 = Integer.MAX_VALUE & i;
        int i3 = this.capacity;
        while (true) {
            int i4 = i2 % i3;
            if (this.used[i4]) {
                if (this.keys[i4] == i) {
                    return this.values[i4];
                }
                i2 = i4 + this.step;
                i3 = this.capacity;
            } else {
                return null;
            }
        }
    }

    public <T> T[] getAllValues(T[] tArr) {
        if (tArr.length < this.size) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.size));
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            boolean[] zArr = this.used;
            if (i >= zArr.length) {
                break;
            }
            if (zArr[i]) {
                tArr[i2] = this.values[i];
                i2++;
            }
            i++;
        }
        int length = tArr.length;
        int i3 = this.size;
        if (length > i3) {
            tArr[i3] = null;
        }
        return tArr;
    }

    public E remove(int i) {
        int i2;
        boolean[] zArr;
        int i3 = i & UserPublishActiveness.INVALID_VALUE;
        int i4 = this.capacity;
        while (true) {
            int i5 = i3 % i4;
            boolean[] zArr2 = this.used;
            if (zArr2[i5]) {
                if (this.keys[i5] == i) {
                    E e = this.values[i5];
                    zArr2[i5] = false;
                    this.size--;
                    int i6 = i5 + this.step;
                    int i7 = this.capacity;
                    while (true) {
                        int i8 = i6 % i7;
                        boolean[] zArr3 = this.used;
                        if (zArr3[i8]) {
                            int i9 = this.keys[i8];
                            zArr3[i8] = false;
                            int i10 = i9 & UserPublishActiveness.INVALID_VALUE;
                            int i11 = this.capacity;
                            while (true) {
                                i2 = i10 % i11;
                                zArr = this.used;
                                if (zArr[i2]) {
                                    i10 = i2 + this.step;
                                    i11 = this.capacity;
                                }
                            }
                            zArr[i2] = true;
                            this.keys[i2] = i9;
                            E[] eArr = this.values;
                            eArr[i2] = eArr[i8];
                            i6 = i8 + this.step;
                            i7 = this.capacity;
                        } else {
                            return e;
                        }
                    }
                } else {
                    i3 = i5 + this.step;
                    i4 = this.capacity;
                }
            } else {
                return null;
            }
        }
    }

    private void putQuick(int i, E e) {
        int i2 = Integer.MAX_VALUE & i;
        int i3 = this.capacity;
        while (true) {
            int i4 = i2 % i3;
            boolean[] zArr = this.used;
            if (zArr[i4]) {
                if (this.keys[i4] == i) {
                    this.values[i4] = e;
                    return;
                } else {
                    i2 = i4 + this.step;
                    i3 = this.capacity;
                }
            } else {
                zArr[i4] = true;
                this.keys[i4] = i;
                this.values[i4] = e;
                return;
            }
        }
    }

    public E put(int i, E e) {
        if (this.size == this.limit) {
            resize(this.capacity << 1);
        }
        int i2 = Integer.MAX_VALUE & i;
        int i3 = this.capacity;
        while (true) {
            int i4 = i2 % i3;
            boolean[] zArr = this.used;
            if (zArr[i4]) {
                if (this.keys[i4] == i) {
                    E[] eArr = this.values;
                    E e2 = eArr[i4];
                    eArr[i4] = e;
                    return e2;
                }
                i2 = i4 + this.step;
                i3 = this.capacity;
            } else {
                zArr[i4] = true;
                this.keys[i4] = i;
                this.values[i4] = e;
                this.size++;
                return null;
            }
        }
    }
}
