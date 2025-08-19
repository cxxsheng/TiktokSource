package com.bytedance.ilasdk.jni;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.NoSuchElementException;

/* loaded from: classes32.dex */
public class ModelTypeSet extends AbstractSet<ModelType> {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public static class Iterator {
        public transient boolean swigCMemOwn;
        public transient long swigCPtr;

        public void finalize() {
            delete();
        }

        public void incrementUnchecked() {
            ILAMaterialSDKJNI.ModelTypeSet_Iterator_incrementUnchecked(this.swigCPtr, this);
        }

        public ModelType derefUnchecked() {
            return ModelType.swigToEnum(ILAMaterialSDKJNI.ModelTypeSet_Iterator_derefUnchecked(this.swigCPtr, this));
        }

        public synchronized void delete() {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    ILAMaterialSDKJNI.delete_ModelTypeSet_Iterator(j);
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
            return ILAMaterialSDKJNI.ModelTypeSet_Iterator_isNot(this.swigCPtr, this, getCPtr(iterator), iterator);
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
        return ILAMaterialSDKJNI.ModelTypeSet_sizeImpl(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        ILAMaterialSDKJNI.ModelTypeSet_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.ModelTypeSet_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return sizeImpl();
    }

    public ModelTypeSet() {
        this(ILAMaterialSDKJNI.new_ModelTypeSet__SWIG_0(), true);
    }

    public Iterator begin() {
        return new Iterator(ILAMaterialSDKJNI.ModelTypeSet_begin(this.swigCPtr, this), true);
    }

    public Iterator end() {
        return new Iterator(ILAMaterialSDKJNI.ModelTypeSet_end(this.swigCPtr, this), true);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.ilasdk.jni.ModelTypeSet$1, java.util.Iterator<com.bytedance.ilasdk.jni.ModelType>] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public java.util.Iterator<ModelType> iterator() {
        ?? r0 = new java.util.Iterator<ModelType>() { // from class: com.bytedance.ilasdk.jni.ModelTypeSet.1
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

            public java.util.Iterator<ModelType> init() {
                this.curr = ModelTypeSet.this.begin();
                this.end = ModelTypeSet.this.end();
                return this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.Iterator
            public ModelType next() {
                if (hasNext()) {
                    ModelType modelTypeDerefUnchecked = this.curr.derefUnchecked();
                    this.curr.incrementUnchecked();
                    return modelTypeDerefUnchecked;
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
                ILAMaterialSDKJNI.delete_ModelTypeSet(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public ModelTypeSet(Collection<? extends ModelType> collection) {
        this();
        addAll(collection);
    }

    public static long getCPtr(ModelTypeSet modelTypeSet) {
        if (modelTypeSet == null) {
            return 0L;
        }
        return modelTypeSet.swigCPtr;
    }

    private boolean containsImpl(ModelType modelType) {
        return ILAMaterialSDKJNI.ModelTypeSet_containsImpl(this.swigCPtr, this, modelType.swigValue());
    }

    private boolean hasNextImpl(Iterator iterator) {
        return ILAMaterialSDKJNI.ModelTypeSet_hasNextImpl(this.swigCPtr, this, Iterator.getCPtr(iterator), iterator);
    }

    private boolean removeImpl(ModelType modelType) {
        return ILAMaterialSDKJNI.ModelTypeSet_removeImpl(this.swigCPtr, this, modelType.swigValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(ModelType modelType) {
        return addImpl(modelType);
    }

    public boolean addImpl(ModelType modelType) {
        return ILAMaterialSDKJNI.ModelTypeSet_addImpl(this.swigCPtr, this, modelType.swigValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (!(obj instanceof ModelType)) {
            return false;
        }
        return containsImpl((ModelType) obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        if (!(obj instanceof ModelType)) {
            return false;
        }
        return removeImpl((ModelType) obj);
    }

    public ModelTypeSet(ModelTypeSet modelTypeSet) {
        this(ILAMaterialSDKJNI.new_ModelTypeSet__SWIG_1(getCPtr(modelTypeSet), modelTypeSet), true);
    }

    public static long swigRelease(ModelTypeSet modelTypeSet) {
        if (modelTypeSet != null) {
            if (modelTypeSet.swigCMemOwn) {
                long j = modelTypeSet.swigCPtr;
                modelTypeSet.swigCMemOwn = false;
                modelTypeSet.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends ModelType> collection) {
        java.util.Iterator<? extends ModelType> it = collection.iterator();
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

    public ModelTypeSet(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
