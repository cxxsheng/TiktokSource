package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class SkeletonVector extends AbstractList<Skeleton> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILAMaterialSDKJNI.SkeletonVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILAMaterialSDKJNI.SkeletonVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILAMaterialSDKJNI.SkeletonVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.SkeletonVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public SkeletonVector() {
        this(ILAMaterialSDKJNI.new_SkeletonVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_SkeletonVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(SkeletonVector skeletonVector) {
        if (skeletonVector == null) {
            return 0L;
        }
        return skeletonVector.swigCPtr;
    }

    public void reserve(long j) {
        ILAMaterialSDKJNI.SkeletonVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(Skeleton skeleton) {
        ILAMaterialSDKJNI.SkeletonVector_doAdd__SWIG_0(this.swigCPtr, this, Skeleton.getCPtr(skeleton), skeleton);
    }

    @Override // java.util.AbstractList, java.util.List
    public Skeleton get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public Skeleton remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public SkeletonVector(SkeletonVector skeletonVector) {
        this(ILAMaterialSDKJNI.new_SkeletonVector__SWIG_1(getCPtr(skeletonVector), skeletonVector), true);
    }

    private Skeleton doGet(int i) {
        long jSkeletonVector_doGet = ILAMaterialSDKJNI.SkeletonVector_doGet(this.swigCPtr, this, i);
        if (jSkeletonVector_doGet == 0) {
            return null;
        }
        return new Skeleton(jSkeletonVector_doGet, true);
    }

    private Skeleton doRemove(int i) {
        long jSkeletonVector_doRemove = ILAMaterialSDKJNI.SkeletonVector_doRemove(this.swigCPtr, this, i);
        if (jSkeletonVector_doRemove == 0) {
            return null;
        }
        return new Skeleton(jSkeletonVector_doRemove, true);
    }

    public static long swigRelease(SkeletonVector skeletonVector) {
        if (skeletonVector != null) {
            if (skeletonVector.swigCMemOwn) {
                long j = skeletonVector.swigCPtr;
                skeletonVector.swigCMemOwn = false;
                skeletonVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Skeleton skeleton) {
        ((AbstractList) this).modCount++;
        doAdd(skeleton);
        return true;
    }

    public SkeletonVector(Iterable<Skeleton> iterable) {
        this();
        Iterator<Skeleton> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public SkeletonVector(Skeleton[] skeletonArr) {
        this();
        reserve(skeletonArr.length);
        for (Skeleton skeleton : skeletonArr) {
            add(skeleton);
        }
    }

    public SkeletonVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILAMaterialSDKJNI.SkeletonVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public Skeleton set(int i, Skeleton skeleton) {
        return doSet(i, skeleton);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Skeleton skeleton) {
        ((AbstractList) this).modCount++;
        doAdd(i, skeleton);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, Skeleton skeleton) {
        ILAMaterialSDKJNI.SkeletonVector_doAdd__SWIG_1(this.swigCPtr, this, i, Skeleton.getCPtr(skeleton), skeleton);
    }

    private Skeleton doSet(int i, Skeleton skeleton) {
        long jSkeletonVector_doSet = ILAMaterialSDKJNI.SkeletonVector_doSet(this.swigCPtr, this, i, Skeleton.getCPtr(skeleton), skeleton);
        if (jSkeletonVector_doSet == 0) {
            return null;
        }
        return new Skeleton(jSkeletonVector_doSet, true);
    }

    public SkeletonVector(int i, Skeleton skeleton) {
        this(ILAMaterialSDKJNI.new_SkeletonVector__SWIG_2(i, Skeleton.getCPtr(skeleton), skeleton), true);
    }
}
