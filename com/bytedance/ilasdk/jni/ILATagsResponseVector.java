package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class ILATagsResponseVector extends AbstractList<ILATagsResponse> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILASDKDouyinJNI.ILATagsResponseVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILASDKDouyinJNI.ILATagsResponseVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILASDKDouyinJNI.ILATagsResponseVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILASDKDouyinJNI.ILATagsResponseVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public ILATagsResponseVector() {
        this(ILASDKDouyinJNI.new_ILATagsResponseVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_ILATagsResponseVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(ILATagsResponseVector iLATagsResponseVector) {
        if (iLATagsResponseVector == null) {
            return 0L;
        }
        return iLATagsResponseVector.swigCPtr;
    }

    public void reserve(long j) {
        ILASDKDouyinJNI.ILATagsResponseVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(ILATagsResponse iLATagsResponse) {
        ILASDKDouyinJNI.ILATagsResponseVector_doAdd__SWIG_0(this.swigCPtr, this, ILATagsResponse.getCPtr(iLATagsResponse), iLATagsResponse);
    }

    private ILATagsResponse doGet(int i) {
        return new ILATagsResponse(ILASDKDouyinJNI.ILATagsResponseVector_doGet(this.swigCPtr, this, i), false);
    }

    private ILATagsResponse doRemove(int i) {
        return new ILATagsResponse(ILASDKDouyinJNI.ILATagsResponseVector_doRemove(this.swigCPtr, this, i), true);
    }

    @Override // java.util.AbstractList, java.util.List
    public ILATagsResponse get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public ILATagsResponse remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public ILATagsResponseVector(ILATagsResponseVector iLATagsResponseVector) {
        this(ILASDKDouyinJNI.new_ILATagsResponseVector__SWIG_1(getCPtr(iLATagsResponseVector), iLATagsResponseVector), true);
    }

    public static long swigRelease(ILATagsResponseVector iLATagsResponseVector) {
        if (iLATagsResponseVector != null) {
            if (iLATagsResponseVector.swigCMemOwn) {
                long j = iLATagsResponseVector.swigCPtr;
                iLATagsResponseVector.swigCMemOwn = false;
                iLATagsResponseVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(ILATagsResponse iLATagsResponse) {
        ((AbstractList) this).modCount++;
        doAdd(iLATagsResponse);
        return true;
    }

    public ILATagsResponseVector(Iterable<ILATagsResponse> iterable) {
        this();
        Iterator<ILATagsResponse> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public ILATagsResponseVector(ILATagsResponse[] iLATagsResponseArr) {
        this();
        reserve(iLATagsResponseArr.length);
        for (ILATagsResponse iLATagsResponse : iLATagsResponseArr) {
            add(iLATagsResponse);
        }
    }

    public ILATagsResponseVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILASDKDouyinJNI.ILATagsResponseVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public ILATagsResponse set(int i, ILATagsResponse iLATagsResponse) {
        return doSet(i, iLATagsResponse);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, ILATagsResponse iLATagsResponse) {
        ((AbstractList) this).modCount++;
        doAdd(i, iLATagsResponse);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, ILATagsResponse iLATagsResponse) {
        ILASDKDouyinJNI.ILATagsResponseVector_doAdd__SWIG_1(this.swigCPtr, this, i, ILATagsResponse.getCPtr(iLATagsResponse), iLATagsResponse);
    }

    private ILATagsResponse doSet(int i, ILATagsResponse iLATagsResponse) {
        return new ILATagsResponse(ILASDKDouyinJNI.ILATagsResponseVector_doSet(this.swigCPtr, this, i, ILATagsResponse.getCPtr(iLATagsResponse), iLATagsResponse), true);
    }

    public ILATagsResponseVector(int i, ILATagsResponse iLATagsResponse) {
        this(ILASDKDouyinJNI.new_ILATagsResponseVector__SWIG_2(i, ILATagsResponse.getCPtr(iLATagsResponse), iLATagsResponse), true);
    }
}
