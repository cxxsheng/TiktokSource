package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class BoolVector extends AbstractList<Boolean> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILAMaterialSDKJNI.BoolVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILAMaterialSDKJNI.BoolVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILAMaterialSDKJNI.BoolVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.BoolVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public BoolVector() {
        this(ILAMaterialSDKJNI.new_BoolVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_BoolVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    private void doAdd(boolean z) {
        ILAMaterialSDKJNI.BoolVector_doAdd__SWIG_0(this.swigCPtr, this, z);
    }

    private boolean doGet(int i) {
        return ILAMaterialSDKJNI.BoolVector_doGet(this.swigCPtr, this, i);
    }

    private boolean doRemove(int i) {
        return ILAMaterialSDKJNI.BoolVector_doRemove(this.swigCPtr, this, i);
    }

    public static long getCPtr(BoolVector boolVector) {
        if (boolVector == null) {
            return 0L;
        }
        return boolVector.swigCPtr;
    }

    public void reserve(long j) {
        ILAMaterialSDKJNI.BoolVector_reserve(this.swigCPtr, this, j);
    }

    @Override // java.util.AbstractList, java.util.List
    public Boolean get(int i) {
        return Boolean.valueOf(doGet(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public Boolean remove(int i) {
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(doRemove(i));
    }

    public BoolVector(BoolVector boolVector) {
        this(ILAMaterialSDKJNI.new_BoolVector__SWIG_1(getCPtr(boolVector), boolVector), true);
    }

    public static long swigRelease(BoolVector boolVector) {
        if (boolVector != null) {
            if (boolVector.swigCMemOwn) {
                long j = boolVector.swigCPtr;
                boolVector.swigCMemOwn = false;
                boolVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Boolean bool) {
        ((AbstractList) this).modCount++;
        doAdd(bool.booleanValue());
        return true;
    }

    public BoolVector(Iterable<Boolean> iterable) {
        this();
        Iterator<Boolean> it = iterable.iterator();
        while (it.hasNext()) {
            add(Boolean.valueOf(it.next().booleanValue()));
        }
    }

    public BoolVector(boolean[] zArr) {
        this();
        reserve(zArr.length);
        for (boolean z : zArr) {
            add(Boolean.valueOf(z));
        }
    }

    public BoolVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILAMaterialSDKJNI.BoolVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    private boolean doSet(int i, boolean z) {
        return ILAMaterialSDKJNI.BoolVector_doSet(this.swigCPtr, this, i, z);
    }

    private void doAdd(int i, boolean z) {
        ILAMaterialSDKJNI.BoolVector_doAdd__SWIG_1(this.swigCPtr, this, i, z);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Boolean bool) {
        ((AbstractList) this).modCount++;
        doAdd(i, bool.booleanValue());
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public Boolean set(int i, Boolean bool) {
        return Boolean.valueOf(doSet(i, bool.booleanValue()));
    }

    public BoolVector(int i, boolean z) {
        this(ILAMaterialSDKJNI.new_BoolVector__SWIG_2(i, z), true);
    }
}
