package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class FloatVector extends AbstractList<Float> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILAMaterialSDKJNI.FloatVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILAMaterialSDKJNI.FloatVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILAMaterialSDKJNI.FloatVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.FloatVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public FloatVector() {
        this(ILAMaterialSDKJNI.new_FloatVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_FloatVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    private void doAdd(float f) {
        ILAMaterialSDKJNI.FloatVector_doAdd__SWIG_0(this.swigCPtr, this, f);
    }

    private float doGet(int i) {
        return ILAMaterialSDKJNI.FloatVector_doGet(this.swigCPtr, this, i);
    }

    private float doRemove(int i) {
        return ILAMaterialSDKJNI.FloatVector_doRemove(this.swigCPtr, this, i);
    }

    public static long getCPtr(FloatVector floatVector) {
        if (floatVector == null) {
            return 0L;
        }
        return floatVector.swigCPtr;
    }

    public void reserve(long j) {
        ILAMaterialSDKJNI.FloatVector_reserve(this.swigCPtr, this, j);
    }

    @Override // java.util.AbstractList, java.util.List
    public Float get(int i) {
        return Float.valueOf(doGet(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public Float remove(int i) {
        ((AbstractList) this).modCount++;
        return Float.valueOf(doRemove(i));
    }

    public FloatVector(FloatVector floatVector) {
        this(ILAMaterialSDKJNI.new_FloatVector__SWIG_1(getCPtr(floatVector), floatVector), true);
    }

    public static long swigRelease(FloatVector floatVector) {
        if (floatVector != null) {
            if (floatVector.swigCMemOwn) {
                long j = floatVector.swigCPtr;
                floatVector.swigCMemOwn = false;
                floatVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Float f) {
        ((AbstractList) this).modCount++;
        doAdd(f.floatValue());
        return true;
    }

    public FloatVector(Iterable<Float> iterable) {
        this();
        Iterator<Float> it = iterable.iterator();
        while (it.hasNext()) {
            add(Float.valueOf(it.next().floatValue()));
        }
    }

    public FloatVector(float[] fArr) {
        this();
        reserve(fArr.length);
        for (float f : fArr) {
            add(Float.valueOf(f));
        }
    }

    public FloatVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILAMaterialSDKJNI.FloatVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    private float doSet(int i, float f) {
        return ILAMaterialSDKJNI.FloatVector_doSet(this.swigCPtr, this, i, f);
    }

    private void doAdd(int i, float f) {
        ILAMaterialSDKJNI.FloatVector_doAdd__SWIG_1(this.swigCPtr, this, i, f);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Float f) {
        ((AbstractList) this).modCount++;
        doAdd(i, f.floatValue());
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public Float set(int i, Float f) {
        return Float.valueOf(doSet(i, f.floatValue()));
    }

    public FloatVector(int i, float f) {
        this(ILAMaterialSDKJNI.new_FloatVector__SWIG_2(i, f), true);
    }
}
