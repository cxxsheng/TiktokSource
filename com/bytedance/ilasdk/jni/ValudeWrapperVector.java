package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class ValudeWrapperVector extends AbstractList<ValueWrapper> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILAMaterialSDKJNI.ValudeWrapperVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILAMaterialSDKJNI.ValudeWrapperVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILAMaterialSDKJNI.ValudeWrapperVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.ValudeWrapperVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public ValudeWrapperVector() {
        this(ILAMaterialSDKJNI.new_ValudeWrapperVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_ValudeWrapperVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(ValudeWrapperVector valudeWrapperVector) {
        if (valudeWrapperVector == null) {
            return 0L;
        }
        return valudeWrapperVector.swigCPtr;
    }

    @Override // java.util.AbstractList, java.util.List
    public ValueWrapper get(int i) {
        return doGet(i);
    }

    public void reserve(long j) {
        ILAMaterialSDKJNI.ValudeWrapperVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(ValueWrapper valueWrapper) {
        ILAMaterialSDKJNI.ValudeWrapperVector_doAdd__SWIG_0(this.swigCPtr, this, ValueWrapper.getCPtr(valueWrapper), valueWrapper);
    }

    private ValueWrapper doGet(int i) {
        return new ValueWrapper(ILAMaterialSDKJNI.ValudeWrapperVector_doGet(this.swigCPtr, this, i), true);
    }

    private ValueWrapper doRemove(int i) {
        return new ValueWrapper(ILAMaterialSDKJNI.ValudeWrapperVector_doRemove(this.swigCPtr, this, i), true);
    }

    @Override // java.util.AbstractList, java.util.List
    public ValueWrapper remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public ValudeWrapperVector(ValudeWrapperVector valudeWrapperVector) {
        this(ILAMaterialSDKJNI.new_ValudeWrapperVector__SWIG_1(getCPtr(valudeWrapperVector), valudeWrapperVector), true);
    }

    public static long swigRelease(ValudeWrapperVector valudeWrapperVector) {
        if (valudeWrapperVector != null) {
            if (valudeWrapperVector.swigCMemOwn) {
                long j = valudeWrapperVector.swigCPtr;
                valudeWrapperVector.swigCMemOwn = false;
                valudeWrapperVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(ValueWrapper valueWrapper) {
        ((AbstractList) this).modCount++;
        doAdd(valueWrapper);
        return true;
    }

    public ValudeWrapperVector(Iterable<ValueWrapper> iterable) {
        this();
        Iterator<ValueWrapper> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public ValudeWrapperVector(ValueWrapper[] valueWrapperArr) {
        this();
        reserve(valueWrapperArr.length);
        for (ValueWrapper valueWrapper : valueWrapperArr) {
            add(valueWrapper);
        }
    }

    public ValudeWrapperVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILAMaterialSDKJNI.ValudeWrapperVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public ValueWrapper set(int i, ValueWrapper valueWrapper) {
        return doSet(i, valueWrapper);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, ValueWrapper valueWrapper) {
        ((AbstractList) this).modCount++;
        doAdd(i, valueWrapper);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, ValueWrapper valueWrapper) {
        ILAMaterialSDKJNI.ValudeWrapperVector_doAdd__SWIG_1(this.swigCPtr, this, i, ValueWrapper.getCPtr(valueWrapper), valueWrapper);
    }

    private ValueWrapper doSet(int i, ValueWrapper valueWrapper) {
        return new ValueWrapper(ILAMaterialSDKJNI.ValudeWrapperVector_doSet(this.swigCPtr, this, i, ValueWrapper.getCPtr(valueWrapper), valueWrapper), true);
    }

    public ValudeWrapperVector(int i, ValueWrapper valueWrapper) {
        this(ILAMaterialSDKJNI.new_ValudeWrapperVector__SWIG_2(i, ValueWrapper.getCPtr(valueWrapper), valueWrapper), true);
    }
}
