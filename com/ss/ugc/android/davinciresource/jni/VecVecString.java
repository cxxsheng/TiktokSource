package com.ss.ugc.android.davinciresource.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes47.dex */
public class VecVecString extends AbstractList<VecString> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return CKResourceJniJNI.VecVecString_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return CKResourceJniJNI.VecVecString_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        CKResourceJniJNI.VecVecString_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return CKResourceJniJNI.VecVecString_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public VecVecString() {
        this(CKResourceJniJNI.new_VecVecString__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                CKResourceJniJNI.delete_VecVecString(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(VecVecString vecVecString) {
        if (vecVecString == null) {
            return 0L;
        }
        return vecVecString.swigCPtr;
    }

    public void reserve(long j) {
        CKResourceJniJNI.VecVecString_reserve(this.swigCPtr, this, j);
    }

    private VecString doGet(int i) {
        return new VecString(CKResourceJniJNI.VecVecString_doGet(this.swigCPtr, this, i), false);
    }

    private VecString doRemove(int i) {
        return new VecString(CKResourceJniJNI.VecVecString_doRemove(this.swigCPtr, this, i), true);
    }

    @Override // java.util.AbstractList, java.util.List
    public VecString get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public VecString remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public VecVecString(VecString[] vecStringArr) {
        this();
        reserve(vecStringArr.length);
        for (VecString vecString : vecStringArr) {
            add(vecString);
        }
    }

    private void doAdd(VecString vecString) {
        CKResourceJniJNI.VecVecString_doAdd__SWIG_0(this.swigCPtr, this, VecString.getCPtr(vecString), vecString);
    }

    public static long swigRelease(VecVecString vecVecString) {
        if (vecVecString != null) {
            if (vecVecString.swigCMemOwn) {
                long j = vecVecString.swigCPtr;
                vecVecString.swigCMemOwn = false;
                vecVecString.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(VecString vecString) {
        ((AbstractList) this).modCount++;
        doAdd(vecString);
        return true;
    }

    public VecVecString(VecVecString vecVecString) {
        this(CKResourceJniJNI.new_VecVecString__SWIG_1(getCPtr(vecVecString), vecVecString), true);
    }

    public VecVecString(Iterable<VecString> iterable) {
        this();
        Iterator<VecString> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public VecVecString(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        CKResourceJniJNI.VecVecString_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public VecString set(int i, VecString vecString) {
        return doSet(i, vecString);
    }

    private void doAdd(int i, VecString vecString) {
        CKResourceJniJNI.VecVecString_doAdd__SWIG_1(this.swigCPtr, this, i, VecString.getCPtr(vecString), vecString);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, VecString vecString) {
        ((AbstractList) this).modCount++;
        doAdd(i, vecString);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private VecString doSet(int i, VecString vecString) {
        return new VecString(CKResourceJniJNI.VecVecString_doSet(this.swigCPtr, this, i, VecString.getCPtr(vecString), vecString), true);
    }

    public VecVecString(int i, VecString vecString) {
        this(CKResourceJniJNI.new_VecVecString__SWIG_2(i, VecString.getCPtr(vecString), vecString), true);
    }
}
