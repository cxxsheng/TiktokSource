package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class IntVector extends AbstractList<Integer> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILAMaterialSDKJNI.IntVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILAMaterialSDKJNI.IntVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILAMaterialSDKJNI.IntVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.IntVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public IntVector() {
        this(ILAMaterialSDKJNI.new_IntVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_IntVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    private void doAdd(int i) {
        ILAMaterialSDKJNI.IntVector_doAdd__SWIG_0(this.swigCPtr, this, i);
    }

    private int doGet(int i) {
        return ILAMaterialSDKJNI.IntVector_doGet(this.swigCPtr, this, i);
    }

    private int doRemove(int i) {
        return ILAMaterialSDKJNI.IntVector_doRemove(this.swigCPtr, this, i);
    }

    public static long getCPtr(IntVector intVector) {
        if (intVector == null) {
            return 0L;
        }
        return intVector.swigCPtr;
    }

    public void reserve(long j) {
        ILAMaterialSDKJNI.IntVector_reserve(this.swigCPtr, this, j);
    }

    @Override // java.util.AbstractList, java.util.List
    public Integer get(int i) {
        return Integer.valueOf(doGet(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public Integer remove(int i) {
        ((AbstractList) this).modCount++;
        return Integer.valueOf(doRemove(i));
    }

    public IntVector(IntVector intVector) {
        this(ILAMaterialSDKJNI.new_IntVector__SWIG_1(getCPtr(intVector), intVector), true);
    }

    public static long swigRelease(IntVector intVector) {
        if (intVector != null) {
            if (intVector.swigCMemOwn) {
                long j = intVector.swigCPtr;
                intVector.swigCMemOwn = false;
                intVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Integer num) {
        ((AbstractList) this).modCount++;
        doAdd(num.intValue());
        return true;
    }

    public IntVector(Iterable<Integer> iterable) {
        this();
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            add(Integer.valueOf(it.next().intValue()));
        }
    }

    public IntVector(int[] iArr) {
        this();
        reserve(iArr.length);
        for (int i : iArr) {
            add(Integer.valueOf(i));
        }
    }

    public IntVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILAMaterialSDKJNI.IntVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    private int doSet(int i, int i2) {
        return ILAMaterialSDKJNI.IntVector_doSet(this.swigCPtr, this, i, i2);
    }

    private void doAdd(int i, int i2) {
        ILAMaterialSDKJNI.IntVector_doAdd__SWIG_1(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Integer num) {
        ((AbstractList) this).modCount++;
        doAdd(i, num.intValue());
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public Integer set(int i, Integer num) {
        return Integer.valueOf(doSet(i, num.intValue()));
    }

    public IntVector(int i, int i2) {
        this(ILAMaterialSDKJNI.new_IntVector__SWIG_2(i, i2), true);
    }
}
