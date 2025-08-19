package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class ShortVector extends AbstractList<Short> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILAMaterialSDKJNI.ShortVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILAMaterialSDKJNI.ShortVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILAMaterialSDKJNI.ShortVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.ShortVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public ShortVector() {
        this(ILAMaterialSDKJNI.new_ShortVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_ShortVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    private void doAdd(short s) {
        ILAMaterialSDKJNI.ShortVector_doAdd__SWIG_0(this.swigCPtr, this, s);
    }

    private short doGet(int i) {
        return ILAMaterialSDKJNI.ShortVector_doGet(this.swigCPtr, this, i);
    }

    private short doRemove(int i) {
        return ILAMaterialSDKJNI.ShortVector_doRemove(this.swigCPtr, this, i);
    }

    public static long getCPtr(ShortVector shortVector) {
        if (shortVector == null) {
            return 0L;
        }
        return shortVector.swigCPtr;
    }

    public void reserve(long j) {
        ILAMaterialSDKJNI.ShortVector_reserve(this.swigCPtr, this, j);
    }

    @Override // java.util.AbstractList, java.util.List
    public Short get(int i) {
        return Short.valueOf(doGet(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public Short remove(int i) {
        ((AbstractList) this).modCount++;
        return Short.valueOf(doRemove(i));
    }

    public ShortVector(ShortVector shortVector) {
        this(ILAMaterialSDKJNI.new_ShortVector__SWIG_1(getCPtr(shortVector), shortVector), true);
    }

    public static long swigRelease(ShortVector shortVector) {
        if (shortVector != null) {
            if (shortVector.swigCMemOwn) {
                long j = shortVector.swigCPtr;
                shortVector.swigCMemOwn = false;
                shortVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Short sh) {
        ((AbstractList) this).modCount++;
        doAdd(sh.shortValue());
        return true;
    }

    public ShortVector(Iterable<Short> iterable) {
        this();
        Iterator<Short> it = iterable.iterator();
        while (it.hasNext()) {
            add(Short.valueOf(it.next().shortValue()));
        }
    }

    public ShortVector(short[] sArr) {
        this();
        reserve(sArr.length);
        for (short s : sArr) {
            add(Short.valueOf(s));
        }
    }

    public ShortVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILAMaterialSDKJNI.ShortVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    private short doSet(int i, short s) {
        return ILAMaterialSDKJNI.ShortVector_doSet(this.swigCPtr, this, i, s);
    }

    private void doAdd(int i, short s) {
        ILAMaterialSDKJNI.ShortVector_doAdd__SWIG_1(this.swigCPtr, this, i, s);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Short sh) {
        ((AbstractList) this).modCount++;
        doAdd(i, sh.shortValue());
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public Short set(int i, Short sh) {
        return Short.valueOf(doSet(i, sh.shortValue()));
    }

    public ShortVector(int i, short s) {
        this(ILAMaterialSDKJNI.new_ShortVector__SWIG_2(i, s), true);
    }
}
