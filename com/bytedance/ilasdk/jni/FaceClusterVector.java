package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class FaceClusterVector extends AbstractList<FaceCluster> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILAMaterialSDKJNI.FaceClusterVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILAMaterialSDKJNI.FaceClusterVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILAMaterialSDKJNI.FaceClusterVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.FaceClusterVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public FaceClusterVector() {
        this(ILAMaterialSDKJNI.new_FaceClusterVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_FaceClusterVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(FaceClusterVector faceClusterVector) {
        if (faceClusterVector == null) {
            return 0L;
        }
        return faceClusterVector.swigCPtr;
    }

    public void reserve(long j) {
        ILAMaterialSDKJNI.FaceClusterVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(FaceCluster faceCluster) {
        ILAMaterialSDKJNI.FaceClusterVector_doAdd__SWIG_0(this.swigCPtr, this, FaceCluster.getCPtr(faceCluster), faceCluster);
    }

    @Override // java.util.AbstractList, java.util.List
    public FaceCluster get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public FaceCluster remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public FaceClusterVector(FaceClusterVector faceClusterVector) {
        this(ILAMaterialSDKJNI.new_FaceClusterVector__SWIG_1(getCPtr(faceClusterVector), faceClusterVector), true);
    }

    private FaceCluster doGet(int i) {
        long jFaceClusterVector_doGet = ILAMaterialSDKJNI.FaceClusterVector_doGet(this.swigCPtr, this, i);
        if (jFaceClusterVector_doGet == 0) {
            return null;
        }
        return new FaceCluster(jFaceClusterVector_doGet, true);
    }

    private FaceCluster doRemove(int i) {
        long jFaceClusterVector_doRemove = ILAMaterialSDKJNI.FaceClusterVector_doRemove(this.swigCPtr, this, i);
        if (jFaceClusterVector_doRemove == 0) {
            return null;
        }
        return new FaceCluster(jFaceClusterVector_doRemove, true);
    }

    public static long swigRelease(FaceClusterVector faceClusterVector) {
        if (faceClusterVector != null) {
            if (faceClusterVector.swigCMemOwn) {
                long j = faceClusterVector.swigCPtr;
                faceClusterVector.swigCMemOwn = false;
                faceClusterVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(FaceCluster faceCluster) {
        ((AbstractList) this).modCount++;
        doAdd(faceCluster);
        return true;
    }

    public FaceClusterVector(Iterable<FaceCluster> iterable) {
        this();
        Iterator<FaceCluster> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public FaceClusterVector(FaceCluster[] faceClusterArr) {
        this();
        reserve(faceClusterArr.length);
        for (FaceCluster faceCluster : faceClusterArr) {
            add(faceCluster);
        }
    }

    public FaceClusterVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILAMaterialSDKJNI.FaceClusterVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public FaceCluster set(int i, FaceCluster faceCluster) {
        return doSet(i, faceCluster);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, FaceCluster faceCluster) {
        ((AbstractList) this).modCount++;
        doAdd(i, faceCluster);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, FaceCluster faceCluster) {
        ILAMaterialSDKJNI.FaceClusterVector_doAdd__SWIG_1(this.swigCPtr, this, i, FaceCluster.getCPtr(faceCluster), faceCluster);
    }

    private FaceCluster doSet(int i, FaceCluster faceCluster) {
        long jFaceClusterVector_doSet = ILAMaterialSDKJNI.FaceClusterVector_doSet(this.swigCPtr, this, i, FaceCluster.getCPtr(faceCluster), faceCluster);
        if (jFaceClusterVector_doSet == 0) {
            return null;
        }
        return new FaceCluster(jFaceClusterVector_doSet, true);
    }

    public FaceClusterVector(int i, FaceCluster faceCluster) {
        this(ILAMaterialSDKJNI.new_FaceClusterVector__SWIG_2(i, FaceCluster.getCPtr(faceCluster), faceCluster), true);
    }
}
