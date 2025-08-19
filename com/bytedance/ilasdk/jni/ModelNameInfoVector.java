package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class ModelNameInfoVector extends AbstractList<ModelNameInfo> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILAMaterialSDKJNI.ModelNameInfoVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILAMaterialSDKJNI.ModelNameInfoVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILAMaterialSDKJNI.ModelNameInfoVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.ModelNameInfoVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public ModelNameInfoVector() {
        this(ILAMaterialSDKJNI.new_ModelNameInfoVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_ModelNameInfoVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(ModelNameInfoVector modelNameInfoVector) {
        if (modelNameInfoVector == null) {
            return 0L;
        }
        return modelNameInfoVector.swigCPtr;
    }

    public void reserve(long j) {
        ILAMaterialSDKJNI.ModelNameInfoVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(ModelNameInfo modelNameInfo) {
        ILAMaterialSDKJNI.ModelNameInfoVector_doAdd__SWIG_0(this.swigCPtr, this, ModelNameInfo.getCPtr(modelNameInfo), modelNameInfo);
    }

    @Override // java.util.AbstractList, java.util.List
    public ModelNameInfo get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public ModelNameInfo remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public ModelNameInfoVector(ModelNameInfoVector modelNameInfoVector) {
        this(ILAMaterialSDKJNI.new_ModelNameInfoVector__SWIG_1(getCPtr(modelNameInfoVector), modelNameInfoVector), true);
    }

    private ModelNameInfo doGet(int i) {
        long jModelNameInfoVector_doGet = ILAMaterialSDKJNI.ModelNameInfoVector_doGet(this.swigCPtr, this, i);
        if (jModelNameInfoVector_doGet == 0) {
            return null;
        }
        return new ModelNameInfo(jModelNameInfoVector_doGet, true);
    }

    private ModelNameInfo doRemove(int i) {
        long jModelNameInfoVector_doRemove = ILAMaterialSDKJNI.ModelNameInfoVector_doRemove(this.swigCPtr, this, i);
        if (jModelNameInfoVector_doRemove == 0) {
            return null;
        }
        return new ModelNameInfo(jModelNameInfoVector_doRemove, true);
    }

    public static long swigRelease(ModelNameInfoVector modelNameInfoVector) {
        if (modelNameInfoVector != null) {
            if (modelNameInfoVector.swigCMemOwn) {
                long j = modelNameInfoVector.swigCPtr;
                modelNameInfoVector.swigCMemOwn = false;
                modelNameInfoVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(ModelNameInfo modelNameInfo) {
        ((AbstractList) this).modCount++;
        doAdd(modelNameInfo);
        return true;
    }

    public ModelNameInfoVector(Iterable<ModelNameInfo> iterable) {
        this();
        Iterator<ModelNameInfo> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public ModelNameInfoVector(ModelNameInfo[] modelNameInfoArr) {
        this();
        reserve(modelNameInfoArr.length);
        for (ModelNameInfo modelNameInfo : modelNameInfoArr) {
            add(modelNameInfo);
        }
    }

    public ModelNameInfoVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILAMaterialSDKJNI.ModelNameInfoVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public ModelNameInfo set(int i, ModelNameInfo modelNameInfo) {
        return doSet(i, modelNameInfo);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, ModelNameInfo modelNameInfo) {
        ((AbstractList) this).modCount++;
        doAdd(i, modelNameInfo);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, ModelNameInfo modelNameInfo) {
        ILAMaterialSDKJNI.ModelNameInfoVector_doAdd__SWIG_1(this.swigCPtr, this, i, ModelNameInfo.getCPtr(modelNameInfo), modelNameInfo);
    }

    private ModelNameInfo doSet(int i, ModelNameInfo modelNameInfo) {
        long jModelNameInfoVector_doSet = ILAMaterialSDKJNI.ModelNameInfoVector_doSet(this.swigCPtr, this, i, ModelNameInfo.getCPtr(modelNameInfo), modelNameInfo);
        if (jModelNameInfoVector_doSet == 0) {
            return null;
        }
        return new ModelNameInfo(jModelNameInfoVector_doSet, true);
    }

    public ModelNameInfoVector(int i, ModelNameInfo modelNameInfo) {
        this(ILAMaterialSDKJNI.new_ModelNameInfoVector__SWIG_2(i, ModelNameInfo.getCPtr(modelNameInfo), modelNameInfo), true);
    }
}
