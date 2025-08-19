package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class LongVector extends AbstractList<Long> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILAMaterialSDKJNI.LongVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILAMaterialSDKJNI.LongVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILAMaterialSDKJNI.LongVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.LongVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public LongVector() {
        this(ILAMaterialSDKJNI.new_LongVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_LongVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    private void doAdd(long j) {
        ILAMaterialSDKJNI.LongVector_doAdd__SWIG_0(this.swigCPtr, this, j);
    }

    private long doGet(int i) {
        return ILAMaterialSDKJNI.LongVector_doGet(this.swigCPtr, this, i);
    }

    private long doRemove(int i) {
        return ILAMaterialSDKJNI.LongVector_doRemove(this.swigCPtr, this, i);
    }

    public static long getCPtr(LongVector longVector) {
        if (longVector == null) {
            return 0L;
        }
        return longVector.swigCPtr;
    }

    public void reserve(long j) {
        ILAMaterialSDKJNI.LongVector_reserve(this.swigCPtr, this, j);
    }

    @Override // java.util.AbstractList, java.util.List
    public Long get(int i) {
        return Long.valueOf(doGet(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public Long remove(int i) {
        ((AbstractList) this).modCount++;
        return Long.valueOf(doRemove(i));
    }

    public static long swigRelease(LongVector longVector) {
        if (longVector != null) {
            if (longVector.swigCMemOwn) {
                long j = longVector.swigCPtr;
                longVector.swigCMemOwn = false;
                longVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public LongVector(LongVector longVector) {
        this(ILAMaterialSDKJNI.new_LongVector__SWIG_1(getCPtr(longVector), longVector), true);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Long l) {
        ((AbstractList) this).modCount++;
        doAdd(l.longValue());
        return true;
    }

    public LongVector(long[] jArr) {
        this();
        reserve(jArr.length);
        for (long j : jArr) {
            add(Long.valueOf(j));
        }
    }

    public LongVector(Iterable<Long> iterable) {
        this();
        Iterator<Long> it = iterable.iterator();
        while (it.hasNext()) {
            add(Long.valueOf(it.next().longValue()));
        }
    }

    public LongVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILAMaterialSDKJNI.LongVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    private long doSet(int i, long j) {
        return ILAMaterialSDKJNI.LongVector_doSet(this.swigCPtr, this, i, j);
    }

    public LongVector(int i, long j) {
        this(ILAMaterialSDKJNI.new_LongVector__SWIG_2(i, j), true);
    }

    private void doAdd(int i, long j) {
        ILAMaterialSDKJNI.LongVector_doAdd__SWIG_1(this.swigCPtr, this, i, j);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public Long set(int i, Long l) {
        return Long.valueOf(doSet(i, l.longValue()));
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Long l) {
        ((AbstractList) this).modCount++;
        doAdd(i, l.longValue());
    }
}
