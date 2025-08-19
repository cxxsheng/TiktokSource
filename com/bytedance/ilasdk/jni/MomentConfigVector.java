package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class MomentConfigVector extends AbstractList<MomentConfig> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILASDKDouyinJNI.MomentConfigVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILASDKDouyinJNI.MomentConfigVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILASDKDouyinJNI.MomentConfigVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILASDKDouyinJNI.MomentConfigVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public MomentConfigVector() {
        this(ILASDKDouyinJNI.new_MomentConfigVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_MomentConfigVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(MomentConfigVector momentConfigVector) {
        if (momentConfigVector == null) {
            return 0L;
        }
        return momentConfigVector.swigCPtr;
    }

    public void reserve(long j) {
        ILASDKDouyinJNI.MomentConfigVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(MomentConfig momentConfig) {
        ILASDKDouyinJNI.MomentConfigVector_doAdd__SWIG_0(this.swigCPtr, this, MomentConfig.getCPtr(momentConfig), momentConfig);
    }

    @Override // java.util.AbstractList, java.util.List
    public MomentConfig get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public MomentConfig remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public MomentConfigVector(MomentConfigVector momentConfigVector) {
        this(ILASDKDouyinJNI.new_MomentConfigVector__SWIG_1(getCPtr(momentConfigVector), momentConfigVector), true);
    }

    private MomentConfig doGet(int i) {
        long jMomentConfigVector_doGet = ILASDKDouyinJNI.MomentConfigVector_doGet(this.swigCPtr, this, i);
        if (jMomentConfigVector_doGet == 0) {
            return null;
        }
        return new MomentConfig(jMomentConfigVector_doGet, true);
    }

    private MomentConfig doRemove(int i) {
        long jMomentConfigVector_doRemove = ILASDKDouyinJNI.MomentConfigVector_doRemove(this.swigCPtr, this, i);
        if (jMomentConfigVector_doRemove == 0) {
            return null;
        }
        return new MomentConfig(jMomentConfigVector_doRemove, true);
    }

    public static long swigRelease(MomentConfigVector momentConfigVector) {
        if (momentConfigVector != null) {
            if (momentConfigVector.swigCMemOwn) {
                long j = momentConfigVector.swigCPtr;
                momentConfigVector.swigCMemOwn = false;
                momentConfigVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(MomentConfig momentConfig) {
        ((AbstractList) this).modCount++;
        doAdd(momentConfig);
        return true;
    }

    public MomentConfigVector(Iterable<MomentConfig> iterable) {
        this();
        Iterator<MomentConfig> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public MomentConfigVector(MomentConfig[] momentConfigArr) {
        this();
        reserve(momentConfigArr.length);
        for (MomentConfig momentConfig : momentConfigArr) {
            add(momentConfig);
        }
    }

    public MomentConfigVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILASDKDouyinJNI.MomentConfigVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public MomentConfig set(int i, MomentConfig momentConfig) {
        return doSet(i, momentConfig);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, MomentConfig momentConfig) {
        ((AbstractList) this).modCount++;
        doAdd(i, momentConfig);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, MomentConfig momentConfig) {
        ILASDKDouyinJNI.MomentConfigVector_doAdd__SWIG_1(this.swigCPtr, this, i, MomentConfig.getCPtr(momentConfig), momentConfig);
    }

    private MomentConfig doSet(int i, MomentConfig momentConfig) {
        long jMomentConfigVector_doSet = ILASDKDouyinJNI.MomentConfigVector_doSet(this.swigCPtr, this, i, MomentConfig.getCPtr(momentConfig), momentConfig);
        if (jMomentConfigVector_doSet == 0) {
            return null;
        }
        return new MomentConfig(jMomentConfigVector_doSet, true);
    }

    public MomentConfigVector(int i, MomentConfig momentConfig) {
        this(ILASDKDouyinJNI.new_MomentConfigVector__SWIG_2(i, MomentConfig.getCPtr(momentConfig), momentConfig), true);
    }
}
