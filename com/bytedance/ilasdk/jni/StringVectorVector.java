package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class StringVectorVector extends AbstractList<StringVector> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILAMaterialSDKJNI.StringVectorVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILAMaterialSDKJNI.StringVectorVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILAMaterialSDKJNI.StringVectorVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.StringVectorVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public StringVectorVector() {
        this(ILAMaterialSDKJNI.new_StringVectorVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_StringVectorVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(StringVectorVector stringVectorVector) {
        if (stringVectorVector == null) {
            return 0L;
        }
        return stringVectorVector.swigCPtr;
    }

    public void reserve(long j) {
        ILAMaterialSDKJNI.StringVectorVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(StringVector stringVector) {
        ILAMaterialSDKJNI.StringVectorVector_doAdd__SWIG_0(this.swigCPtr, this, StringVector.getCPtr(stringVector), stringVector);
    }

    private StringVector doGet(int i) {
        return new StringVector(ILAMaterialSDKJNI.StringVectorVector_doGet(this.swigCPtr, this, i), false);
    }

    private StringVector doRemove(int i) {
        return new StringVector(ILAMaterialSDKJNI.StringVectorVector_doRemove(this.swigCPtr, this, i), true);
    }

    @Override // java.util.AbstractList, java.util.List
    public StringVector get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public StringVector remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public StringVectorVector(StringVectorVector stringVectorVector) {
        this(ILAMaterialSDKJNI.new_StringVectorVector__SWIG_1(getCPtr(stringVectorVector), stringVectorVector), true);
    }

    public static long swigRelease(StringVectorVector stringVectorVector) {
        if (stringVectorVector != null) {
            if (stringVectorVector.swigCMemOwn) {
                long j = stringVectorVector.swigCPtr;
                stringVectorVector.swigCMemOwn = false;
                stringVectorVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(StringVector stringVector) {
        ((AbstractList) this).modCount++;
        doAdd(stringVector);
        return true;
    }

    public StringVectorVector(Iterable<StringVector> iterable) {
        this();
        Iterator<StringVector> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public StringVectorVector(StringVector[] stringVectorArr) {
        this();
        reserve(stringVectorArr.length);
        for (StringVector stringVector : stringVectorArr) {
            add(stringVector);
        }
    }

    public StringVectorVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILAMaterialSDKJNI.StringVectorVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public StringVector set(int i, StringVector stringVector) {
        return doSet(i, stringVector);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, StringVector stringVector) {
        ((AbstractList) this).modCount++;
        doAdd(i, stringVector);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, StringVector stringVector) {
        ILAMaterialSDKJNI.StringVectorVector_doAdd__SWIG_1(this.swigCPtr, this, i, StringVector.getCPtr(stringVector), stringVector);
    }

    private StringVector doSet(int i, StringVector stringVector) {
        return new StringVector(ILAMaterialSDKJNI.StringVectorVector_doSet(this.swigCPtr, this, i, StringVector.getCPtr(stringVector), stringVector), true);
    }

    public StringVectorVector(int i, StringVector stringVector) {
        this(ILAMaterialSDKJNI.new_StringVectorVector__SWIG_2(i, StringVector.getCPtr(stringVector), stringVector), true);
    }
}
