package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class SplitTextItemVector extends AbstractList<SplitTextItem> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILASDKDouyinJNI.SplitTextItemVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILASDKDouyinJNI.SplitTextItemVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILASDKDouyinJNI.SplitTextItemVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILASDKDouyinJNI.SplitTextItemVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public SplitTextItemVector() {
        this(ILASDKDouyinJNI.new_SplitTextItemVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_SplitTextItemVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(SplitTextItemVector splitTextItemVector) {
        if (splitTextItemVector == null) {
            return 0L;
        }
        return splitTextItemVector.swigCPtr;
    }

    public void reserve(long j) {
        ILASDKDouyinJNI.SplitTextItemVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(SplitTextItem splitTextItem) {
        ILASDKDouyinJNI.SplitTextItemVector_doAdd__SWIG_0(this.swigCPtr, this, SplitTextItem.getCPtr(splitTextItem), splitTextItem);
    }

    @Override // java.util.AbstractList, java.util.List
    public SplitTextItem get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public SplitTextItem remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public SplitTextItemVector(SplitTextItemVector splitTextItemVector) {
        this(ILASDKDouyinJNI.new_SplitTextItemVector__SWIG_1(getCPtr(splitTextItemVector), splitTextItemVector), true);
    }

    private SplitTextItem doGet(int i) {
        long jSplitTextItemVector_doGet = ILASDKDouyinJNI.SplitTextItemVector_doGet(this.swigCPtr, this, i);
        if (jSplitTextItemVector_doGet == 0) {
            return null;
        }
        return new SplitTextItem(jSplitTextItemVector_doGet, true);
    }

    private SplitTextItem doRemove(int i) {
        long jSplitTextItemVector_doRemove = ILASDKDouyinJNI.SplitTextItemVector_doRemove(this.swigCPtr, this, i);
        if (jSplitTextItemVector_doRemove == 0) {
            return null;
        }
        return new SplitTextItem(jSplitTextItemVector_doRemove, true);
    }

    public static long swigRelease(SplitTextItemVector splitTextItemVector) {
        if (splitTextItemVector != null) {
            if (splitTextItemVector.swigCMemOwn) {
                long j = splitTextItemVector.swigCPtr;
                splitTextItemVector.swigCMemOwn = false;
                splitTextItemVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(SplitTextItem splitTextItem) {
        ((AbstractList) this).modCount++;
        doAdd(splitTextItem);
        return true;
    }

    public SplitTextItemVector(Iterable<SplitTextItem> iterable) {
        this();
        Iterator<SplitTextItem> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public SplitTextItemVector(SplitTextItem[] splitTextItemArr) {
        this();
        reserve(splitTextItemArr.length);
        for (SplitTextItem splitTextItem : splitTextItemArr) {
            add(splitTextItem);
        }
    }

    public SplitTextItemVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILASDKDouyinJNI.SplitTextItemVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public SplitTextItem set(int i, SplitTextItem splitTextItem) {
        return doSet(i, splitTextItem);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, SplitTextItem splitTextItem) {
        ((AbstractList) this).modCount++;
        doAdd(i, splitTextItem);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, SplitTextItem splitTextItem) {
        ILASDKDouyinJNI.SplitTextItemVector_doAdd__SWIG_1(this.swigCPtr, this, i, SplitTextItem.getCPtr(splitTextItem), splitTextItem);
    }

    private SplitTextItem doSet(int i, SplitTextItem splitTextItem) {
        long jSplitTextItemVector_doSet = ILASDKDouyinJNI.SplitTextItemVector_doSet(this.swigCPtr, this, i, SplitTextItem.getCPtr(splitTextItem), splitTextItem);
        if (jSplitTextItemVector_doSet == 0) {
            return null;
        }
        return new SplitTextItem(jSplitTextItemVector_doSet, true);
    }

    public SplitTextItemVector(int i, SplitTextItem splitTextItem) {
        this(ILASDKDouyinJNI.new_SplitTextItemVector__SWIG_2(i, SplitTextItem.getCPtr(splitTextItem), splitTextItem), true);
    }
}
