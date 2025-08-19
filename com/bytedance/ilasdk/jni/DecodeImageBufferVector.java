package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class DecodeImageBufferVector extends AbstractList<DecodeImageBuffer> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILAMaterialSDKJNI.DecodeImageBufferVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILAMaterialSDKJNI.DecodeImageBufferVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILAMaterialSDKJNI.DecodeImageBufferVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.DecodeImageBufferVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public DecodeImageBufferVector() {
        this(ILAMaterialSDKJNI.new_DecodeImageBufferVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_DecodeImageBufferVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(DecodeImageBufferVector decodeImageBufferVector) {
        if (decodeImageBufferVector == null) {
            return 0L;
        }
        return decodeImageBufferVector.swigCPtr;
    }

    public void reserve(long j) {
        ILAMaterialSDKJNI.DecodeImageBufferVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(DecodeImageBuffer decodeImageBuffer) {
        ILAMaterialSDKJNI.DecodeImageBufferVector_doAdd__SWIG_0(this.swigCPtr, this, DecodeImageBuffer.getCPtr(decodeImageBuffer), decodeImageBuffer);
    }

    @Override // java.util.AbstractList, java.util.List
    public DecodeImageBuffer get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public DecodeImageBuffer remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public DecodeImageBufferVector(DecodeImageBufferVector decodeImageBufferVector) {
        this(ILAMaterialSDKJNI.new_DecodeImageBufferVector__SWIG_1(getCPtr(decodeImageBufferVector), decodeImageBufferVector), true);
    }

    private DecodeImageBuffer doGet(int i) {
        long jDecodeImageBufferVector_doGet = ILAMaterialSDKJNI.DecodeImageBufferVector_doGet(this.swigCPtr, this, i);
        if (jDecodeImageBufferVector_doGet == 0) {
            return null;
        }
        return new DecodeImageBuffer(jDecodeImageBufferVector_doGet, true);
    }

    private DecodeImageBuffer doRemove(int i) {
        long jDecodeImageBufferVector_doRemove = ILAMaterialSDKJNI.DecodeImageBufferVector_doRemove(this.swigCPtr, this, i);
        if (jDecodeImageBufferVector_doRemove == 0) {
            return null;
        }
        return new DecodeImageBuffer(jDecodeImageBufferVector_doRemove, true);
    }

    public static long swigRelease(DecodeImageBufferVector decodeImageBufferVector) {
        if (decodeImageBufferVector != null) {
            if (decodeImageBufferVector.swigCMemOwn) {
                long j = decodeImageBufferVector.swigCPtr;
                decodeImageBufferVector.swigCMemOwn = false;
                decodeImageBufferVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(DecodeImageBuffer decodeImageBuffer) {
        ((AbstractList) this).modCount++;
        doAdd(decodeImageBuffer);
        return true;
    }

    public DecodeImageBufferVector(Iterable<DecodeImageBuffer> iterable) {
        this();
        Iterator<DecodeImageBuffer> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public DecodeImageBufferVector(DecodeImageBuffer[] decodeImageBufferArr) {
        this();
        reserve(decodeImageBufferArr.length);
        for (DecodeImageBuffer decodeImageBuffer : decodeImageBufferArr) {
            add(decodeImageBuffer);
        }
    }

    public DecodeImageBufferVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILAMaterialSDKJNI.DecodeImageBufferVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public DecodeImageBuffer set(int i, DecodeImageBuffer decodeImageBuffer) {
        return doSet(i, decodeImageBuffer);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, DecodeImageBuffer decodeImageBuffer) {
        ((AbstractList) this).modCount++;
        doAdd(i, decodeImageBuffer);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, DecodeImageBuffer decodeImageBuffer) {
        ILAMaterialSDKJNI.DecodeImageBufferVector_doAdd__SWIG_1(this.swigCPtr, this, i, DecodeImageBuffer.getCPtr(decodeImageBuffer), decodeImageBuffer);
    }

    private DecodeImageBuffer doSet(int i, DecodeImageBuffer decodeImageBuffer) {
        long jDecodeImageBufferVector_doSet = ILAMaterialSDKJNI.DecodeImageBufferVector_doSet(this.swigCPtr, this, i, DecodeImageBuffer.getCPtr(decodeImageBuffer), decodeImageBuffer);
        if (jDecodeImageBufferVector_doSet == 0) {
            return null;
        }
        return new DecodeImageBuffer(jDecodeImageBufferVector_doSet, true);
    }

    public DecodeImageBufferVector(int i, DecodeImageBuffer decodeImageBuffer) {
        this(ILAMaterialSDKJNI.new_DecodeImageBufferVector__SWIG_2(i, DecodeImageBuffer.getCPtr(decodeImageBuffer), decodeImageBuffer), true);
    }
}
