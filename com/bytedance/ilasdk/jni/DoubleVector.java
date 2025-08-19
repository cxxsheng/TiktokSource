package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class DoubleVector extends AbstractList<Double> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILAMaterialSDKJNI.DoubleVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILAMaterialSDKJNI.DoubleVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILAMaterialSDKJNI.DoubleVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.DoubleVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public DoubleVector() {
        this(ILAMaterialSDKJNI.new_DoubleVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_DoubleVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    private double doGet(int i) {
        return ILAMaterialSDKJNI.DoubleVector_doGet(this.swigCPtr, this, i);
    }

    private double doRemove(int i) {
        return ILAMaterialSDKJNI.DoubleVector_doRemove(this.swigCPtr, this, i);
    }

    public static long getCPtr(DoubleVector doubleVector) {
        if (doubleVector == null) {
            return 0L;
        }
        return doubleVector.swigCPtr;
    }

    public void reserve(long j) {
        ILAMaterialSDKJNI.DoubleVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(double d) {
        ILAMaterialSDKJNI.DoubleVector_doAdd__SWIG_0(this.swigCPtr, this, d);
    }

    @Override // java.util.AbstractList, java.util.List
    public Double get(int i) {
        return Double.valueOf(doGet(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public Double remove(int i) {
        ((AbstractList) this).modCount++;
        return Double.valueOf(doRemove(i));
    }

    public static long swigRelease(DoubleVector doubleVector) {
        if (doubleVector != null) {
            if (doubleVector.swigCMemOwn) {
                long j = doubleVector.swigCPtr;
                doubleVector.swigCMemOwn = false;
                doubleVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public DoubleVector(DoubleVector doubleVector) {
        this(ILAMaterialSDKJNI.new_DoubleVector__SWIG_1(getCPtr(doubleVector), doubleVector), true);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Double d) {
        ((AbstractList) this).modCount++;
        doAdd(d.doubleValue());
        return true;
    }

    public DoubleVector(double[] dArr) {
        this();
        reserve(dArr.length);
        for (double d : dArr) {
            add(Double.valueOf(d));
        }
    }

    public DoubleVector(Iterable<Double> iterable) {
        this();
        Iterator<Double> it = iterable.iterator();
        while (it.hasNext()) {
            add(Double.valueOf(it.next().doubleValue()));
        }
    }

    public DoubleVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doAdd(int i, double d) {
        ILAMaterialSDKJNI.DoubleVector_doAdd__SWIG_1(this.swigCPtr, this, i, d);
    }

    private void doRemoveRange(int i, int i2) {
        ILAMaterialSDKJNI.DoubleVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    private double doSet(int i, double d) {
        return ILAMaterialSDKJNI.DoubleVector_doSet(this.swigCPtr, this, i, d);
    }

    public DoubleVector(int i, double d) {
        this(ILAMaterialSDKJNI.new_DoubleVector__SWIG_2(i, d), true);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public Double set(int i, Double d) {
        return Double.valueOf(doSet(i, d.doubleValue()));
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Double d) {
        ((AbstractList) this).modCount++;
        doAdd(i, d.doubleValue());
    }
}
