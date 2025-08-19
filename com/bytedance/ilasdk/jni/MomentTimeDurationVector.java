package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class MomentTimeDurationVector extends AbstractList<MomentTimeDuration> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILASDKDouyinJNI.MomentTimeDurationVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILASDKDouyinJNI.MomentTimeDurationVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILASDKDouyinJNI.MomentTimeDurationVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILASDKDouyinJNI.MomentTimeDurationVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public MomentTimeDurationVector() {
        this(ILASDKDouyinJNI.new_MomentTimeDurationVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_MomentTimeDurationVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(MomentTimeDurationVector momentTimeDurationVector) {
        if (momentTimeDurationVector == null) {
            return 0L;
        }
        return momentTimeDurationVector.swigCPtr;
    }

    public void reserve(long j) {
        ILASDKDouyinJNI.MomentTimeDurationVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(MomentTimeDuration momentTimeDuration) {
        ILASDKDouyinJNI.MomentTimeDurationVector_doAdd__SWIG_0(this.swigCPtr, this, MomentTimeDuration.getCPtr(momentTimeDuration), momentTimeDuration);
    }

    private MomentTimeDuration doGet(int i) {
        return new MomentTimeDuration(ILASDKDouyinJNI.MomentTimeDurationVector_doGet(this.swigCPtr, this, i), false);
    }

    private MomentTimeDuration doRemove(int i) {
        return new MomentTimeDuration(ILASDKDouyinJNI.MomentTimeDurationVector_doRemove(this.swigCPtr, this, i), true);
    }

    @Override // java.util.AbstractList, java.util.List
    public MomentTimeDuration get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public MomentTimeDuration remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public MomentTimeDurationVector(MomentTimeDurationVector momentTimeDurationVector) {
        this(ILASDKDouyinJNI.new_MomentTimeDurationVector__SWIG_1(getCPtr(momentTimeDurationVector), momentTimeDurationVector), true);
    }

    public static long swigRelease(MomentTimeDurationVector momentTimeDurationVector) {
        if (momentTimeDurationVector != null) {
            if (momentTimeDurationVector.swigCMemOwn) {
                long j = momentTimeDurationVector.swigCPtr;
                momentTimeDurationVector.swigCMemOwn = false;
                momentTimeDurationVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(MomentTimeDuration momentTimeDuration) {
        ((AbstractList) this).modCount++;
        doAdd(momentTimeDuration);
        return true;
    }

    public MomentTimeDurationVector(Iterable<MomentTimeDuration> iterable) {
        this();
        Iterator<MomentTimeDuration> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public MomentTimeDurationVector(MomentTimeDuration[] momentTimeDurationArr) {
        this();
        reserve(momentTimeDurationArr.length);
        for (MomentTimeDuration momentTimeDuration : momentTimeDurationArr) {
            add(momentTimeDuration);
        }
    }

    public MomentTimeDurationVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILASDKDouyinJNI.MomentTimeDurationVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public MomentTimeDuration set(int i, MomentTimeDuration momentTimeDuration) {
        return doSet(i, momentTimeDuration);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, MomentTimeDuration momentTimeDuration) {
        ((AbstractList) this).modCount++;
        doAdd(i, momentTimeDuration);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, MomentTimeDuration momentTimeDuration) {
        ILASDKDouyinJNI.MomentTimeDurationVector_doAdd__SWIG_1(this.swigCPtr, this, i, MomentTimeDuration.getCPtr(momentTimeDuration), momentTimeDuration);
    }

    private MomentTimeDuration doSet(int i, MomentTimeDuration momentTimeDuration) {
        return new MomentTimeDuration(ILASDKDouyinJNI.MomentTimeDurationVector_doSet(this.swigCPtr, this, i, MomentTimeDuration.getCPtr(momentTimeDuration), momentTimeDuration), true);
    }

    public MomentTimeDurationVector(int i, MomentTimeDuration momentTimeDuration) {
        this(ILASDKDouyinJNI.new_MomentTimeDurationVector__SWIG_2(i, MomentTimeDuration.getCPtr(momentTimeDuration), momentTimeDuration), true);
    }
}
