package com.bytedance.ilasdk.jni;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.NoSuchElementException;

/* loaded from: classes32.dex */
public class AssetMediaTypeSet extends AbstractSet<AssetMediaType> {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public static class Iterator {
        public transient boolean swigCMemOwn;
        public transient long swigCPtr;

        public void finalize() {
            delete();
        }

        public void incrementUnchecked() {
            ILAMaterialSDKJNI.AssetMediaTypeSet_Iterator_incrementUnchecked(this.swigCPtr, this);
        }

        public AssetMediaType derefUnchecked() {
            return AssetMediaType.swigToEnum(ILAMaterialSDKJNI.AssetMediaTypeSet_Iterator_derefUnchecked(this.swigCPtr, this));
        }

        public synchronized void delete() {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    ILAMaterialSDKJNI.delete_AssetMediaTypeSet_Iterator(j);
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
            return ILAMaterialSDKJNI.AssetMediaTypeSet_Iterator_isNot(this.swigCPtr, this, getCPtr(iterator), iterator);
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
        return ILAMaterialSDKJNI.AssetMediaTypeSet_sizeImpl(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        ILAMaterialSDKJNI.AssetMediaTypeSet_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.AssetMediaTypeSet_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return sizeImpl();
    }

    public AssetMediaTypeSet() {
        this(ILAMaterialSDKJNI.new_AssetMediaTypeSet__SWIG_0(), true);
    }

    public Iterator begin() {
        return new Iterator(ILAMaterialSDKJNI.AssetMediaTypeSet_begin(this.swigCPtr, this), true);
    }

    public Iterator end() {
        return new Iterator(ILAMaterialSDKJNI.AssetMediaTypeSet_end(this.swigCPtr, this), true);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.ilasdk.jni.AssetMediaTypeSet$1, java.util.Iterator<com.bytedance.ilasdk.jni.AssetMediaType>] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public java.util.Iterator<AssetMediaType> iterator() {
        ?? r0 = new java.util.Iterator<AssetMediaType>() { // from class: com.bytedance.ilasdk.jni.AssetMediaTypeSet.1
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

            public java.util.Iterator<AssetMediaType> init() {
                this.curr = AssetMediaTypeSet.this.begin();
                this.end = AssetMediaTypeSet.this.end();
                return this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.Iterator
            public AssetMediaType next() {
                if (hasNext()) {
                    AssetMediaType assetMediaTypeDerefUnchecked = this.curr.derefUnchecked();
                    this.curr.incrementUnchecked();
                    return assetMediaTypeDerefUnchecked;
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
                ILAMaterialSDKJNI.delete_AssetMediaTypeSet(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public AssetMediaTypeSet(Collection<? extends AssetMediaType> collection) {
        this();
        addAll(collection);
    }

    public static long getCPtr(AssetMediaTypeSet assetMediaTypeSet) {
        if (assetMediaTypeSet == null) {
            return 0L;
        }
        return assetMediaTypeSet.swigCPtr;
    }

    private boolean containsImpl(AssetMediaType assetMediaType) {
        return ILAMaterialSDKJNI.AssetMediaTypeSet_containsImpl(this.swigCPtr, this, assetMediaType.swigValue());
    }

    private boolean hasNextImpl(Iterator iterator) {
        return ILAMaterialSDKJNI.AssetMediaTypeSet_hasNextImpl(this.swigCPtr, this, Iterator.getCPtr(iterator), iterator);
    }

    private boolean removeImpl(AssetMediaType assetMediaType) {
        return ILAMaterialSDKJNI.AssetMediaTypeSet_removeImpl(this.swigCPtr, this, assetMediaType.swigValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(AssetMediaType assetMediaType) {
        return addImpl(assetMediaType);
    }

    public boolean addImpl(AssetMediaType assetMediaType) {
        return ILAMaterialSDKJNI.AssetMediaTypeSet_addImpl(this.swigCPtr, this, assetMediaType.swigValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (!(obj instanceof AssetMediaType)) {
            return false;
        }
        return containsImpl((AssetMediaType) obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        if (!(obj instanceof AssetMediaType)) {
            return false;
        }
        return removeImpl((AssetMediaType) obj);
    }

    public AssetMediaTypeSet(AssetMediaTypeSet assetMediaTypeSet) {
        this(ILAMaterialSDKJNI.new_AssetMediaTypeSet__SWIG_1(getCPtr(assetMediaTypeSet), assetMediaTypeSet), true);
    }

    public static long swigRelease(AssetMediaTypeSet assetMediaTypeSet) {
        if (assetMediaTypeSet != null) {
            if (assetMediaTypeSet.swigCMemOwn) {
                long j = assetMediaTypeSet.swigCPtr;
                assetMediaTypeSet.swigCMemOwn = false;
                assetMediaTypeSet.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends AssetMediaType> collection) {
        java.util.Iterator<? extends AssetMediaType> it = collection.iterator();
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

    public AssetMediaTypeSet(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
