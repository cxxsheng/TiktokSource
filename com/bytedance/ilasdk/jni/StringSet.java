package com.bytedance.ilasdk.jni;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.NoSuchElementException;

/* loaded from: classes32.dex */
public class StringSet extends AbstractSet<String> {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public static class Iterator {
        public transient boolean swigCMemOwn;
        public transient long swigCPtr;

        public void finalize() {
            delete();
        }

        public String derefUnchecked() {
            return ILAMaterialSDKJNI.StringSet_Iterator_derefUnchecked(this.swigCPtr, this);
        }

        public void incrementUnchecked() {
            ILAMaterialSDKJNI.StringSet_Iterator_incrementUnchecked(this.swigCPtr, this);
        }

        public synchronized void delete() {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    ILAMaterialSDKJNI.delete_StringSet_Iterator(j);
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
            return ILAMaterialSDKJNI.StringSet_Iterator_isNot(this.swigCPtr, this, getCPtr(iterator), iterator);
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
        return ILAMaterialSDKJNI.StringSet_sizeImpl(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        ILAMaterialSDKJNI.StringSet_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.StringSet_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return sizeImpl();
    }

    public StringSet() {
        this(ILAMaterialSDKJNI.new_StringSet__SWIG_0(), true);
    }

    public Iterator begin() {
        return new Iterator(ILAMaterialSDKJNI.StringSet_begin(this.swigCPtr, this), true);
    }

    public Iterator end() {
        return new Iterator(ILAMaterialSDKJNI.StringSet_end(this.swigCPtr, this), true);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.ilasdk.jni.StringSet$1, java.util.Iterator<java.lang.String>] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public java.util.Iterator<String> iterator() {
        ?? r0 = new java.util.Iterator<String>() { // from class: com.bytedance.ilasdk.jni.StringSet.1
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

            public java.util.Iterator<String> init() {
                this.curr = StringSet.this.begin();
                this.end = StringSet.this.end();
                return this;
            }

            @Override // java.util.Iterator
            public String next() {
                if (hasNext()) {
                    String strDerefUnchecked = this.curr.derefUnchecked();
                    this.curr.incrementUnchecked();
                    return strDerefUnchecked;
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
                ILAMaterialSDKJNI.delete_StringSet(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public StringSet(Collection<? extends String> collection) {
        this();
        addAll(collection);
    }

    private boolean containsImpl(String str) {
        return ILAMaterialSDKJNI.StringSet_containsImpl(this.swigCPtr, this, str);
    }

    public static long getCPtr(StringSet stringSet) {
        if (stringSet == null) {
            return 0L;
        }
        return stringSet.swigCPtr;
    }

    private boolean removeImpl(String str) {
        return ILAMaterialSDKJNI.StringSet_removeImpl(this.swigCPtr, this, str);
    }

    public boolean addImpl(String str) {
        return ILAMaterialSDKJNI.StringSet_addImpl(this.swigCPtr, this, str);
    }

    private boolean hasNextImpl(Iterator iterator) {
        return ILAMaterialSDKJNI.StringSet_hasNextImpl(this.swigCPtr, this, Iterator.getCPtr(iterator), iterator);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(String str) {
        return addImpl(str);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsImpl((String) obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return removeImpl((String) obj);
    }

    public StringSet(StringSet stringSet) {
        this(ILAMaterialSDKJNI.new_StringSet__SWIG_1(getCPtr(stringSet), stringSet), true);
    }

    public static long swigRelease(StringSet stringSet) {
        if (stringSet != null) {
            if (stringSet.swigCMemOwn) {
                long j = stringSet.swigCPtr;
                stringSet.swigCMemOwn = false;
                stringSet.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends String> collection) {
        java.util.Iterator<? extends String> it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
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

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        java.util.Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    public StringSet(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
