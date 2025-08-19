package com.ss.ugc.android.smartscan.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes50.dex */
public class VecAlgorithmType extends AbstractList<ALGORITHM_TYPE> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return SmartScanJNI.VecAlgorithmType_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return SmartScanJNI.VecAlgorithmType_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        SmartScanJNI.VecAlgorithmType_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return SmartScanJNI.VecAlgorithmType_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_VecAlgorithmType(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public VecAlgorithmType() {
        this(SmartScanJNI.new_VecAlgorithmType__SWIG_0(), true);
    }

    public static long getCPtr(VecAlgorithmType vecAlgorithmType) {
        if (vecAlgorithmType == null) {
            return 0L;
        }
        return vecAlgorithmType.swigCPtr;
    }

    public void reserve(long j) {
        SmartScanJNI.VecAlgorithmType_reserve(this.swigCPtr, this, j);
    }

    public VecAlgorithmType(VecAlgorithmType vecAlgorithmType) {
        this(SmartScanJNI.new_VecAlgorithmType__SWIG_1(getCPtr(vecAlgorithmType), vecAlgorithmType), true);
    }

    private void doAdd(ALGORITHM_TYPE algorithm_type) {
        SmartScanJNI.VecAlgorithmType_doAdd__SWIG_0(this.swigCPtr, this, algorithm_type.swigValue());
    }

    private ALGORITHM_TYPE doGet(int i) {
        return ALGORITHM_TYPE.swigToEnum(SmartScanJNI.VecAlgorithmType_doGet(this.swigCPtr, this, i));
    }

    private ALGORITHM_TYPE doRemove(int i) {
        return ALGORITHM_TYPE.swigToEnum(SmartScanJNI.VecAlgorithmType_doRemove(this.swigCPtr, this, i));
    }

    @Override // java.util.AbstractList, java.util.List
    public ALGORITHM_TYPE get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public ALGORITHM_TYPE remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(ALGORITHM_TYPE algorithm_type) {
        ((AbstractList) this).modCount++;
        doAdd(algorithm_type);
        return true;
    }

    public VecAlgorithmType(ALGORITHM_TYPE[] algorithm_typeArr) {
        this();
        reserve(algorithm_typeArr.length);
        for (ALGORITHM_TYPE algorithm_type : algorithm_typeArr) {
            add(algorithm_type);
        }
    }

    public VecAlgorithmType(Iterable<ALGORITHM_TYPE> iterable) {
        this();
        Iterator<ALGORITHM_TYPE> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public VecAlgorithmType(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        SmartScanJNI.VecAlgorithmType_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public ALGORITHM_TYPE set(int i, ALGORITHM_TYPE algorithm_type) {
        return doSet(i, algorithm_type);
    }

    private ALGORITHM_TYPE doSet(int i, ALGORITHM_TYPE algorithm_type) {
        return ALGORITHM_TYPE.swigToEnum(SmartScanJNI.VecAlgorithmType_doSet(this.swigCPtr, this, i, algorithm_type.swigValue()));
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, ALGORITHM_TYPE algorithm_type) {
        ((AbstractList) this).modCount++;
        doAdd(i, algorithm_type);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    public VecAlgorithmType(int i, ALGORITHM_TYPE algorithm_type) {
        this(SmartScanJNI.new_VecAlgorithmType__SWIG_2(i, algorithm_type.swigValue()), true);
    }

    private void doAdd(int i, ALGORITHM_TYPE algorithm_type) {
        SmartScanJNI.VecAlgorithmType_doAdd__SWIG_1(this.swigCPtr, this, i, algorithm_type.swigValue());
    }
}
