package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class PastMemoryResultVector extends AbstractList<PastMemoryResult> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILASDKDouyinJNI.PastMemoryResultVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILASDKDouyinJNI.PastMemoryResultVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILASDKDouyinJNI.PastMemoryResultVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILASDKDouyinJNI.PastMemoryResultVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public PastMemoryResultVector() {
        this(ILASDKDouyinJNI.new_PastMemoryResultVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_PastMemoryResultVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(PastMemoryResultVector pastMemoryResultVector) {
        if (pastMemoryResultVector == null) {
            return 0L;
        }
        return pastMemoryResultVector.swigCPtr;
    }

    public void reserve(long j) {
        ILASDKDouyinJNI.PastMemoryResultVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(PastMemoryResult pastMemoryResult) {
        ILASDKDouyinJNI.PastMemoryResultVector_doAdd__SWIG_0(this.swigCPtr, this, PastMemoryResult.getCPtr(pastMemoryResult), pastMemoryResult);
    }

    @Override // java.util.AbstractList, java.util.List
    public PastMemoryResult get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public PastMemoryResult remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public PastMemoryResultVector(PastMemoryResultVector pastMemoryResultVector) {
        this(ILASDKDouyinJNI.new_PastMemoryResultVector__SWIG_1(getCPtr(pastMemoryResultVector), pastMemoryResultVector), true);
    }

    private PastMemoryResult doGet(int i) {
        long jPastMemoryResultVector_doGet = ILASDKDouyinJNI.PastMemoryResultVector_doGet(this.swigCPtr, this, i);
        if (jPastMemoryResultVector_doGet == 0) {
            return null;
        }
        return new PastMemoryResult(jPastMemoryResultVector_doGet, true);
    }

    private PastMemoryResult doRemove(int i) {
        long jPastMemoryResultVector_doRemove = ILASDKDouyinJNI.PastMemoryResultVector_doRemove(this.swigCPtr, this, i);
        if (jPastMemoryResultVector_doRemove == 0) {
            return null;
        }
        return new PastMemoryResult(jPastMemoryResultVector_doRemove, true);
    }

    public static long swigRelease(PastMemoryResultVector pastMemoryResultVector) {
        if (pastMemoryResultVector != null) {
            if (pastMemoryResultVector.swigCMemOwn) {
                long j = pastMemoryResultVector.swigCPtr;
                pastMemoryResultVector.swigCMemOwn = false;
                pastMemoryResultVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(PastMemoryResult pastMemoryResult) {
        ((AbstractList) this).modCount++;
        doAdd(pastMemoryResult);
        return true;
    }

    public PastMemoryResultVector(Iterable<PastMemoryResult> iterable) {
        this();
        Iterator<PastMemoryResult> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public PastMemoryResultVector(PastMemoryResult[] pastMemoryResultArr) {
        this();
        reserve(pastMemoryResultArr.length);
        for (PastMemoryResult pastMemoryResult : pastMemoryResultArr) {
            add(pastMemoryResult);
        }
    }

    public PastMemoryResultVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILASDKDouyinJNI.PastMemoryResultVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public PastMemoryResult set(int i, PastMemoryResult pastMemoryResult) {
        return doSet(i, pastMemoryResult);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, PastMemoryResult pastMemoryResult) {
        ((AbstractList) this).modCount++;
        doAdd(i, pastMemoryResult);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, PastMemoryResult pastMemoryResult) {
        ILASDKDouyinJNI.PastMemoryResultVector_doAdd__SWIG_1(this.swigCPtr, this, i, PastMemoryResult.getCPtr(pastMemoryResult), pastMemoryResult);
    }

    private PastMemoryResult doSet(int i, PastMemoryResult pastMemoryResult) {
        long jPastMemoryResultVector_doSet = ILASDKDouyinJNI.PastMemoryResultVector_doSet(this.swigCPtr, this, i, PastMemoryResult.getCPtr(pastMemoryResult), pastMemoryResult);
        if (jPastMemoryResultVector_doSet == 0) {
            return null;
        }
        return new PastMemoryResult(jPastMemoryResultVector_doSet, true);
    }

    public PastMemoryResultVector(int i, PastMemoryResult pastMemoryResult) {
        this(ILASDKDouyinJNI.new_PastMemoryResultVector__SWIG_2(i, PastMemoryResult.getCPtr(pastMemoryResult), pastMemoryResult), true);
    }
}
