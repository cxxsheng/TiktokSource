package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class FaceVector extends AbstractList<Face> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILAMaterialSDKJNI.FaceVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILAMaterialSDKJNI.FaceVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILAMaterialSDKJNI.FaceVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.FaceVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public FaceVector() {
        this(ILAMaterialSDKJNI.new_FaceVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_FaceVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(FaceVector faceVector) {
        if (faceVector == null) {
            return 0L;
        }
        return faceVector.swigCPtr;
    }

    public void reserve(long j) {
        ILAMaterialSDKJNI.FaceVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(Face face) {
        ILAMaterialSDKJNI.FaceVector_doAdd__SWIG_0(this.swigCPtr, this, Face.getCPtr(face), face);
    }

    @Override // java.util.AbstractList, java.util.List
    public Face get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public Face remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public FaceVector(FaceVector faceVector) {
        this(ILAMaterialSDKJNI.new_FaceVector__SWIG_1(getCPtr(faceVector), faceVector), true);
    }

    private Face doGet(int i) {
        long jFaceVector_doGet = ILAMaterialSDKJNI.FaceVector_doGet(this.swigCPtr, this, i);
        if (jFaceVector_doGet == 0) {
            return null;
        }
        return new Face(jFaceVector_doGet, true);
    }

    private Face doRemove(int i) {
        long jFaceVector_doRemove = ILAMaterialSDKJNI.FaceVector_doRemove(this.swigCPtr, this, i);
        if (jFaceVector_doRemove == 0) {
            return null;
        }
        return new Face(jFaceVector_doRemove, true);
    }

    public static long swigRelease(FaceVector faceVector) {
        if (faceVector != null) {
            if (faceVector.swigCMemOwn) {
                long j = faceVector.swigCPtr;
                faceVector.swigCMemOwn = false;
                faceVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Face face) {
        ((AbstractList) this).modCount++;
        doAdd(face);
        return true;
    }

    public FaceVector(Iterable<Face> iterable) {
        this();
        Iterator<Face> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public FaceVector(Face[] faceArr) {
        this();
        reserve(faceArr.length);
        for (Face face : faceArr) {
            add(face);
        }
    }

    public FaceVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILAMaterialSDKJNI.FaceVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public Face set(int i, Face face) {
        return doSet(i, face);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Face face) {
        ((AbstractList) this).modCount++;
        doAdd(i, face);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, Face face) {
        ILAMaterialSDKJNI.FaceVector_doAdd__SWIG_1(this.swigCPtr, this, i, Face.getCPtr(face), face);
    }

    private Face doSet(int i, Face face) {
        long jFaceVector_doSet = ILAMaterialSDKJNI.FaceVector_doSet(this.swigCPtr, this, i, Face.getCPtr(face), face);
        if (jFaceVector_doSet == 0) {
            return null;
        }
        return new Face(jFaceVector_doSet, true);
    }

    public FaceVector(int i, Face face) {
        this(ILAMaterialSDKJNI.new_FaceVector__SWIG_2(i, Face.getCPtr(face), face), true);
    }
}
