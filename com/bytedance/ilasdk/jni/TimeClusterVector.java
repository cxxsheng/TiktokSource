package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class TimeClusterVector extends AbstractList<TimeCluster> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILAMaterialSDKJNI.TimeClusterVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILAMaterialSDKJNI.TimeClusterVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILAMaterialSDKJNI.TimeClusterVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.TimeClusterVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public TimeClusterVector() {
        this(ILAMaterialSDKJNI.new_TimeClusterVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_TimeClusterVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(TimeClusterVector timeClusterVector) {
        if (timeClusterVector == null) {
            return 0L;
        }
        return timeClusterVector.swigCPtr;
    }

    @Override // java.util.AbstractList, java.util.List
    public TimeCluster get(int i) {
        return doGet(i);
    }

    public void reserve(long j) {
        ILAMaterialSDKJNI.TimeClusterVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(TimeCluster timeCluster) {
        ILAMaterialSDKJNI.TimeClusterVector_doAdd__SWIG_0(this.swigCPtr, this, TimeCluster.getCPtr(timeCluster), timeCluster);
    }

    @Override // java.util.AbstractList, java.util.List
    public TimeCluster remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public TimeClusterVector(TimeClusterVector timeClusterVector) {
        this(ILAMaterialSDKJNI.new_TimeClusterVector__SWIG_1(getCPtr(timeClusterVector), timeClusterVector), true);
    }

    private TimeCluster doGet(int i) {
        long jTimeClusterVector_doGet = ILAMaterialSDKJNI.TimeClusterVector_doGet(this.swigCPtr, this, i);
        if (jTimeClusterVector_doGet == 0) {
            return null;
        }
        return new TimeCluster(jTimeClusterVector_doGet, true);
    }

    private TimeCluster doRemove(int i) {
        long jTimeClusterVector_doRemove = ILAMaterialSDKJNI.TimeClusterVector_doRemove(this.swigCPtr, this, i);
        if (jTimeClusterVector_doRemove == 0) {
            return null;
        }
        return new TimeCluster(jTimeClusterVector_doRemove, true);
    }

    public static long swigRelease(TimeClusterVector timeClusterVector) {
        if (timeClusterVector != null) {
            if (timeClusterVector.swigCMemOwn) {
                long j = timeClusterVector.swigCPtr;
                timeClusterVector.swigCMemOwn = false;
                timeClusterVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(TimeCluster timeCluster) {
        ((AbstractList) this).modCount++;
        doAdd(timeCluster);
        return true;
    }

    public TimeClusterVector(Iterable<TimeCluster> iterable) {
        this();
        Iterator<TimeCluster> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public TimeClusterVector(TimeCluster[] timeClusterArr) {
        this();
        reserve(timeClusterArr.length);
        for (TimeCluster timeCluster : timeClusterArr) {
            add(timeCluster);
        }
    }

    public TimeClusterVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILAMaterialSDKJNI.TimeClusterVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public TimeCluster set(int i, TimeCluster timeCluster) {
        return doSet(i, timeCluster);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, TimeCluster timeCluster) {
        ((AbstractList) this).modCount++;
        doAdd(i, timeCluster);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, TimeCluster timeCluster) {
        ILAMaterialSDKJNI.TimeClusterVector_doAdd__SWIG_1(this.swigCPtr, this, i, TimeCluster.getCPtr(timeCluster), timeCluster);
    }

    private TimeCluster doSet(int i, TimeCluster timeCluster) {
        long jTimeClusterVector_doSet = ILAMaterialSDKJNI.TimeClusterVector_doSet(this.swigCPtr, this, i, TimeCluster.getCPtr(timeCluster), timeCluster);
        if (jTimeClusterVector_doSet == 0) {
            return null;
        }
        return new TimeCluster(jTimeClusterVector_doSet, true);
    }

    public TimeClusterVector(int i, TimeCluster timeCluster) {
        this(ILAMaterialSDKJNI.new_TimeClusterVector__SWIG_2(i, TimeCluster.getCPtr(timeCluster), timeCluster), true);
    }
}
