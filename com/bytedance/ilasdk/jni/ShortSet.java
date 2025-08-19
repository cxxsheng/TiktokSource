package com.bytedance.ilasdk.jni;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.NoSuchElementException;

/* loaded from: classes32.dex */
public class ShortSet extends AbstractSet<Short> {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public static class Iterator {
        public transient boolean swigCMemOwn;
        public transient long swigCPtr;

        public void finalize() {
            delete();
        }

        public short derefUnchecked() {
            return ILAMaterialSDKJNI.ShortSet_Iterator_derefUnchecked(this.swigCPtr, this);
        }

        public void incrementUnchecked() {
            ILAMaterialSDKJNI.ShortSet_Iterator_incrementUnchecked(this.swigCPtr, this);
        }

        public synchronized void delete() {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    ILAMaterialSDKJNI.delete_ShortSet_Iterator(j);
                }
                this.swigCPtr = 0L;
            }
        }

        public static long getCPtr(Iterator iterator) {
            if (iterator == null) {
                return 0L;
            }
            return iterator.swigCPtr;
        }

        public boolean isNot(Iterator iterator) {
            return ILAMaterialSDKJNI.ShortSet_Iterator_isNot(this.swigCPtr, this, getCPtr(iterator), iterator);
        }

        public static long swigRelease(Iterator iterator) {
            if (iterator != null) {
                if (iterator.swigCMemOwn) {
                    long j = iterator.swigCPtr;
                    iterator.swigCMemOwn = false;
                    iterator.delete();
                    return j;
                }
                throw new RuntimeException("Cannot release ownership as memory is not owned");
            }
            return 0L;
        }

        public Iterator(long j, boolean z) {
            this.swigCMemOwn = z;
            this.swigCPtr = j;
        }
    }

    public void finalize() {
        delete();
    }

    private int sizeImpl() {
        return ILAMaterialSDKJNI.ShortSet_sizeImpl(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        ILAMaterialSDKJNI.ShortSet_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.ShortSet_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return sizeImpl();
    }

    public ShortSet() {
        this(ILAMaterialSDKJNI.new_ShortSet__SWIG_0(), true);
    }

    public Iterator begin() {
        return new Iterator(ILAMaterialSDKJNI.ShortSet_begin(this.swigCPtr, this), true);
    }

    public Iterator end() {
        return new Iterator(ILAMaterialSDKJNI.ShortSet_end(this.swigCPtr, this), true);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.ilasdk.jni.ShortSet$1, java.util.Iterator<java.lang.Short>] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public java.util.Iterator<Short> iterator() {
        ?? r0 = new java.util.Iterator<Short>() { // from class: com.bytedance.ilasdk.jni.ShortSet.1
            public Iterator curr;
            public Iterator end;

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.curr.isNot(this.end);
            }

            public java.util.Iterator<Short> init() {
                this.curr = ShortSet.this.begin();
                this.end = ShortSet.this.end();
                return this;
            }

            @Override // java.util.Iterator
            public Short next() {
                if (hasNext()) {
                    Short shValueOf = Short.valueOf(this.curr.derefUnchecked());
                    this.curr.incrementUnchecked();
                    return shValueOf;
                }
                throw new NoSuchElementException();
            }
        };
        r0.init();
        return r0;
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_ShortSet(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public ShortSet(Collection<? extends Short> collection) {
        this();
        addAll(collection);
    }

    private boolean containsImpl(short s) {
        return ILAMaterialSDKJNI.ShortSet_containsImpl(this.swigCPtr, this, s);
    }

    public static long getCPtr(ShortSet shortSet) {
        if (shortSet == null) {
            return 0L;
        }
        return shortSet.swigCPtr;
    }

    private boolean removeImpl(short s) {
        return ILAMaterialSDKJNI.ShortSet_removeImpl(this.swigCPtr, this, s);
    }

    public boolean addImpl(short s) {
        return ILAMaterialSDKJNI.ShortSet_addImpl(this.swigCPtr, this, s);
    }

    private boolean hasNextImpl(Iterator iterator) {
        return ILAMaterialSDKJNI.ShortSet_hasNextImpl(this.swigCPtr, this, Iterator.getCPtr(iterator), iterator);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Short sh) {
        return addImpl(sh.shortValue());
    }

    public ShortSet(ShortSet shortSet) {
        this(ILAMaterialSDKJNI.new_ShortSet__SWIG_1(getCPtr(shortSet), shortSet), true);
    }

    public static long swigRelease(ShortSet shortSet) {
        if (shortSet != null) {
            if (shortSet.swigCMemOwn) {
                long j = shortSet.swigCPtr;
                shortSet.swigCMemOwn = false;
                shortSet.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends Short> collection) {
        java.util.Iterator<? extends Short> it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (!(obj instanceof Short)) {
            return false;
        }
        return containsImpl(((Short) obj).shortValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        java.util.Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        if (!(obj instanceof Short)) {
            return false;
        }
        return removeImpl(((Short) obj).shortValue());
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        java.util.Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    public ShortSet(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
