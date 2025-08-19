package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class ScanResultVector extends AbstractList<ScanResult> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILAMaterialSDKJNI.ScanResultVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILAMaterialSDKJNI.ScanResultVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILAMaterialSDKJNI.ScanResultVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.ScanResultVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public ScanResultVector() {
        this(ILAMaterialSDKJNI.new_ScanResultVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_ScanResultVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(ScanResultVector scanResultVector) {
        if (scanResultVector == null) {
            return 0L;
        }
        return scanResultVector.swigCPtr;
    }

    public void reserve(long j) {
        ILAMaterialSDKJNI.ScanResultVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(ScanResult scanResult) {
        ILAMaterialSDKJNI.ScanResultVector_doAdd__SWIG_0(this.swigCPtr, this, ScanResult.getCPtr(scanResult), scanResult);
    }

    @Override // java.util.AbstractList, java.util.List
    public ScanResult get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public ScanResult remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public ScanResultVector(ScanResultVector scanResultVector) {
        this(ILAMaterialSDKJNI.new_ScanResultVector__SWIG_1(getCPtr(scanResultVector), scanResultVector), true);
    }

    private ScanResult doGet(int i) {
        long jScanResultVector_doGet = ILAMaterialSDKJNI.ScanResultVector_doGet(this.swigCPtr, this, i);
        if (jScanResultVector_doGet == 0) {
            return null;
        }
        return new ScanResult(jScanResultVector_doGet, true);
    }

    private ScanResult doRemove(int i) {
        long jScanResultVector_doRemove = ILAMaterialSDKJNI.ScanResultVector_doRemove(this.swigCPtr, this, i);
        if (jScanResultVector_doRemove == 0) {
            return null;
        }
        return new ScanResult(jScanResultVector_doRemove, true);
    }

    public static long swigRelease(ScanResultVector scanResultVector) {
        if (scanResultVector != null) {
            if (scanResultVector.swigCMemOwn) {
                long j = scanResultVector.swigCPtr;
                scanResultVector.swigCMemOwn = false;
                scanResultVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(ScanResult scanResult) {
        ((AbstractList) this).modCount++;
        doAdd(scanResult);
        return true;
    }

    public ScanResultVector(Iterable<ScanResult> iterable) {
        this();
        Iterator<ScanResult> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public ScanResultVector(ScanResult[] scanResultArr) {
        this();
        reserve(scanResultArr.length);
        for (ScanResult scanResult : scanResultArr) {
            add(scanResult);
        }
    }

    public ScanResultVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILAMaterialSDKJNI.ScanResultVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public ScanResult set(int i, ScanResult scanResult) {
        return doSet(i, scanResult);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, ScanResult scanResult) {
        ((AbstractList) this).modCount++;
        doAdd(i, scanResult);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, ScanResult scanResult) {
        ILAMaterialSDKJNI.ScanResultVector_doAdd__SWIG_1(this.swigCPtr, this, i, ScanResult.getCPtr(scanResult), scanResult);
    }

    private ScanResult doSet(int i, ScanResult scanResult) {
        long jScanResultVector_doSet = ILAMaterialSDKJNI.ScanResultVector_doSet(this.swigCPtr, this, i, ScanResult.getCPtr(scanResult), scanResult);
        if (jScanResultVector_doSet == 0) {
            return null;
        }
        return new ScanResult(jScanResultVector_doSet, true);
    }

    public ScanResultVector(int i, ScanResult scanResult) {
        this(ILAMaterialSDKJNI.new_ScanResultVector__SWIG_2(i, ScanResult.getCPtr(scanResult), scanResult), true);
    }
}
