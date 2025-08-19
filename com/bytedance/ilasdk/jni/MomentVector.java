package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class MomentVector extends AbstractList<Moment> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILASDKDouyinJNI.MomentVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILASDKDouyinJNI.MomentVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILASDKDouyinJNI.MomentVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILASDKDouyinJNI.MomentVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public MomentVector() {
        this(ILASDKDouyinJNI.new_MomentVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_MomentVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(MomentVector momentVector) {
        if (momentVector == null) {
            return 0L;
        }
        return momentVector.swigCPtr;
    }

    public void reserve(long j) {
        ILASDKDouyinJNI.MomentVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(Moment moment) {
        ILASDKDouyinJNI.MomentVector_doAdd__SWIG_0(this.swigCPtr, this, Moment.getCPtr(moment), moment);
    }

    @Override // java.util.AbstractList, java.util.List
    public Moment get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public Moment remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public MomentVector(MomentVector momentVector) {
        this(ILASDKDouyinJNI.new_MomentVector__SWIG_1(getCPtr(momentVector), momentVector), true);
    }

    private Moment doGet(int i) {
        long jMomentVector_doGet = ILASDKDouyinJNI.MomentVector_doGet(this.swigCPtr, this, i);
        if (jMomentVector_doGet == 0) {
            return null;
        }
        return new Moment(jMomentVector_doGet, true);
    }

    private Moment doRemove(int i) {
        long jMomentVector_doRemove = ILASDKDouyinJNI.MomentVector_doRemove(this.swigCPtr, this, i);
        if (jMomentVector_doRemove == 0) {
            return null;
        }
        return new Moment(jMomentVector_doRemove, true);
    }

    public static long swigRelease(MomentVector momentVector) {
        if (momentVector != null) {
            if (momentVector.swigCMemOwn) {
                long j = momentVector.swigCPtr;
                momentVector.swigCMemOwn = false;
                momentVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Moment moment) {
        ((AbstractList) this).modCount++;
        doAdd(moment);
        return true;
    }

    public MomentVector(Iterable<Moment> iterable) {
        this();
        Iterator<Moment> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public MomentVector(Moment[] momentArr) {
        this();
        reserve(momentArr.length);
        for (Moment moment : momentArr) {
            add(moment);
        }
    }

    public MomentVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILASDKDouyinJNI.MomentVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public Moment set(int i, Moment moment) {
        return doSet(i, moment);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Moment moment) {
        ((AbstractList) this).modCount++;
        doAdd(i, moment);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, Moment moment) {
        ILASDKDouyinJNI.MomentVector_doAdd__SWIG_1(this.swigCPtr, this, i, Moment.getCPtr(moment), moment);
    }

    private Moment doSet(int i, Moment moment) {
        long jMomentVector_doSet = ILASDKDouyinJNI.MomentVector_doSet(this.swigCPtr, this, i, Moment.getCPtr(moment), moment);
        if (jMomentVector_doSet == 0) {
            return null;
        }
        return new Moment(jMomentVector_doSet, true);
    }

    public MomentVector(int i, Moment moment) {
        this(ILASDKDouyinJNI.new_MomentVector__SWIG_2(i, Moment.getCPtr(moment), moment), true);
    }
}
