package com.ss.ugc.android.davinciresource.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes47.dex */
public class VecPairStringString extends AbstractList<PairStringString> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return CKResourceJniJNI.VecPairStringString_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return CKResourceJniJNI.VecPairStringString_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        CKResourceJniJNI.VecPairStringString_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return CKResourceJniJNI.VecPairStringString_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public VecPairStringString() {
        this(CKResourceJniJNI.new_VecPairStringString__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                CKResourceJniJNI.delete_VecPairStringString(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(VecPairStringString vecPairStringString) {
        if (vecPairStringString == null) {
            return 0L;
        }
        return vecPairStringString.swigCPtr;
    }

    public void reserve(long j) {
        CKResourceJniJNI.VecPairStringString_reserve(this.swigCPtr, this, j);
    }

    private PairStringString doGet(int i) {
        return new PairStringString(CKResourceJniJNI.VecPairStringString_doGet(this.swigCPtr, this, i), false);
    }

    private PairStringString doRemove(int i) {
        return new PairStringString(CKResourceJniJNI.VecPairStringString_doRemove(this.swigCPtr, this, i), true);
    }

    @Override // java.util.AbstractList, java.util.List
    public PairStringString get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public PairStringString remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public VecPairStringString(PairStringString[] pairStringStringArr) {
        this();
        reserve(pairStringStringArr.length);
        for (PairStringString pairStringString : pairStringStringArr) {
            add(pairStringString);
        }
    }

    private void doAdd(PairStringString pairStringString) {
        CKResourceJniJNI.VecPairStringString_doAdd__SWIG_0(this.swigCPtr, this, PairStringString.getCPtr(pairStringString), pairStringString);
    }

    public static long swigRelease(VecPairStringString vecPairStringString) {
        if (vecPairStringString != null) {
            if (vecPairStringString.swigCMemOwn) {
                long j = vecPairStringString.swigCPtr;
                vecPairStringString.swigCMemOwn = false;
                vecPairStringString.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(PairStringString pairStringString) {
        ((AbstractList) this).modCount++;
        doAdd(pairStringString);
        return true;
    }

    public VecPairStringString(VecPairStringString vecPairStringString) {
        this(CKResourceJniJNI.new_VecPairStringString__SWIG_1(getCPtr(vecPairStringString), vecPairStringString), true);
    }

    public VecPairStringString(Iterable<PairStringString> iterable) {
        this();
        Iterator<PairStringString> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public VecPairStringString(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        CKResourceJniJNI.VecPairStringString_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public PairStringString set(int i, PairStringString pairStringString) {
        return doSet(i, pairStringString);
    }

    private void doAdd(int i, PairStringString pairStringString) {
        CKResourceJniJNI.VecPairStringString_doAdd__SWIG_1(this.swigCPtr, this, i, PairStringString.getCPtr(pairStringString), pairStringString);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, PairStringString pairStringString) {
        ((AbstractList) this).modCount++;
        doAdd(i, pairStringString);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private PairStringString doSet(int i, PairStringString pairStringString) {
        return new PairStringString(CKResourceJniJNI.VecPairStringString_doSet(this.swigCPtr, this, i, PairStringString.getCPtr(pairStringString), pairStringString), true);
    }

    public VecPairStringString(int i, PairStringString pairStringString) {
        this(CKResourceJniJNI.new_VecPairStringString__SWIG_2(i, PairStringString.getCPtr(pairStringString), pairStringString), true);
    }
}
