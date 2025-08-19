package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class ModelVector extends AbstractList<Model> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILAMaterialSDKJNI.ModelVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILAMaterialSDKJNI.ModelVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILAMaterialSDKJNI.ModelVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.ModelVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public ModelVector() {
        this(ILAMaterialSDKJNI.new_ModelVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_ModelVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(ModelVector modelVector) {
        if (modelVector == null) {
            return 0L;
        }
        return modelVector.swigCPtr;
    }

    public void reserve(long j) {
        ILAMaterialSDKJNI.ModelVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(Model model) {
        ILAMaterialSDKJNI.ModelVector_doAdd__SWIG_0(this.swigCPtr, this, Model.getCPtr(model), model);
    }

    @Override // java.util.AbstractList, java.util.List
    public Model get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public Model remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public ModelVector(ModelVector modelVector) {
        this(ILAMaterialSDKJNI.new_ModelVector__SWIG_1(getCPtr(modelVector), modelVector), true);
    }

    private Model doGet(int i) {
        long jModelVector_doGet = ILAMaterialSDKJNI.ModelVector_doGet(this.swigCPtr, this, i);
        if (jModelVector_doGet == 0) {
            return null;
        }
        return new Model(jModelVector_doGet, true);
    }

    private Model doRemove(int i) {
        long jModelVector_doRemove = ILAMaterialSDKJNI.ModelVector_doRemove(this.swigCPtr, this, i);
        if (jModelVector_doRemove == 0) {
            return null;
        }
        return new Model(jModelVector_doRemove, true);
    }

    public static long swigRelease(ModelVector modelVector) {
        if (modelVector != null) {
            if (modelVector.swigCMemOwn) {
                long j = modelVector.swigCPtr;
                modelVector.swigCMemOwn = false;
                modelVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Model model) {
        ((AbstractList) this).modCount++;
        doAdd(model);
        return true;
    }

    public ModelVector(Iterable<Model> iterable) {
        this();
        Iterator<Model> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public ModelVector(Model[] modelArr) {
        this();
        reserve(modelArr.length);
        for (Model model : modelArr) {
            add(model);
        }
    }

    public ModelVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILAMaterialSDKJNI.ModelVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public Model set(int i, Model model) {
        return doSet(i, model);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Model model) {
        ((AbstractList) this).modCount++;
        doAdd(i, model);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, Model model) {
        ILAMaterialSDKJNI.ModelVector_doAdd__SWIG_1(this.swigCPtr, this, i, Model.getCPtr(model), model);
    }

    private Model doSet(int i, Model model) {
        long jModelVector_doSet = ILAMaterialSDKJNI.ModelVector_doSet(this.swigCPtr, this, i, Model.getCPtr(model), model);
        if (jModelVector_doSet == 0) {
            return null;
        }
        return new Model(jModelVector_doSet, true);
    }

    public ModelVector(int i, Model model) {
        this(ILAMaterialSDKJNI.new_ModelVector__SWIG_2(i, Model.getCPtr(model), model), true);
    }
}
