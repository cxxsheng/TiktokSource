package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class SkeletonCoordinateVector extends AbstractList<SkeletonCoordinate> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILAMaterialSDKJNI.SkeletonCoordinateVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILAMaterialSDKJNI.SkeletonCoordinateVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILAMaterialSDKJNI.SkeletonCoordinateVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.SkeletonCoordinateVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public SkeletonCoordinateVector() {
        this(ILAMaterialSDKJNI.new_SkeletonCoordinateVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_SkeletonCoordinateVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(SkeletonCoordinateVector skeletonCoordinateVector) {
        if (skeletonCoordinateVector == null) {
            return 0L;
        }
        return skeletonCoordinateVector.swigCPtr;
    }

    public void reserve(long j) {
        ILAMaterialSDKJNI.SkeletonCoordinateVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(SkeletonCoordinate skeletonCoordinate) {
        ILAMaterialSDKJNI.SkeletonCoordinateVector_doAdd__SWIG_0(this.swigCPtr, this, SkeletonCoordinate.getCPtr(skeletonCoordinate), skeletonCoordinate);
    }

    private SkeletonCoordinate doGet(int i) {
        return new SkeletonCoordinate(ILAMaterialSDKJNI.SkeletonCoordinateVector_doGet(this.swigCPtr, this, i), false);
    }

    private SkeletonCoordinate doRemove(int i) {
        return new SkeletonCoordinate(ILAMaterialSDKJNI.SkeletonCoordinateVector_doRemove(this.swigCPtr, this, i), true);
    }

    @Override // java.util.AbstractList, java.util.List
    public SkeletonCoordinate get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public SkeletonCoordinate remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public SkeletonCoordinateVector(SkeletonCoordinateVector skeletonCoordinateVector) {
        this(ILAMaterialSDKJNI.new_SkeletonCoordinateVector__SWIG_1(getCPtr(skeletonCoordinateVector), skeletonCoordinateVector), true);
    }

    public static long swigRelease(SkeletonCoordinateVector skeletonCoordinateVector) {
        if (skeletonCoordinateVector != null) {
            if (skeletonCoordinateVector.swigCMemOwn) {
                long j = skeletonCoordinateVector.swigCPtr;
                skeletonCoordinateVector.swigCMemOwn = false;
                skeletonCoordinateVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(SkeletonCoordinate skeletonCoordinate) {
        ((AbstractList) this).modCount++;
        doAdd(skeletonCoordinate);
        return true;
    }

    public SkeletonCoordinateVector(Iterable<SkeletonCoordinate> iterable) {
        this();
        Iterator<SkeletonCoordinate> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public SkeletonCoordinateVector(SkeletonCoordinate[] skeletonCoordinateArr) {
        this();
        reserve(skeletonCoordinateArr.length);
        for (SkeletonCoordinate skeletonCoordinate : skeletonCoordinateArr) {
            add(skeletonCoordinate);
        }
    }

    public SkeletonCoordinateVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILAMaterialSDKJNI.SkeletonCoordinateVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public SkeletonCoordinate set(int i, SkeletonCoordinate skeletonCoordinate) {
        return doSet(i, skeletonCoordinate);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, SkeletonCoordinate skeletonCoordinate) {
        ((AbstractList) this).modCount++;
        doAdd(i, skeletonCoordinate);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, SkeletonCoordinate skeletonCoordinate) {
        ILAMaterialSDKJNI.SkeletonCoordinateVector_doAdd__SWIG_1(this.swigCPtr, this, i, SkeletonCoordinate.getCPtr(skeletonCoordinate), skeletonCoordinate);
    }

    private SkeletonCoordinate doSet(int i, SkeletonCoordinate skeletonCoordinate) {
        return new SkeletonCoordinate(ILAMaterialSDKJNI.SkeletonCoordinateVector_doSet(this.swigCPtr, this, i, SkeletonCoordinate.getCPtr(skeletonCoordinate), skeletonCoordinate), true);
    }

    public SkeletonCoordinateVector(int i, SkeletonCoordinate skeletonCoordinate) {
        this(ILAMaterialSDKJNI.new_SkeletonCoordinateVector__SWIG_2(i, SkeletonCoordinate.getCPtr(skeletonCoordinate), skeletonCoordinate), true);
    }
}
