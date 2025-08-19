package com.ss.ugc.android.davinciresource.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes47.dex */
public class VecCKCacheInfo extends AbstractList<CKCacheInfo> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return CKResourceJniJNI.VecCKCacheInfo_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return CKResourceJniJNI.VecCKCacheInfo_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        CKResourceJniJNI.VecCKCacheInfo_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return CKResourceJniJNI.VecCKCacheInfo_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public VecCKCacheInfo() {
        this(CKResourceJniJNI.new_VecCKCacheInfo__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                CKResourceJniJNI.delete_VecCKCacheInfo(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(VecCKCacheInfo vecCKCacheInfo) {
        if (vecCKCacheInfo == null) {
            return 0L;
        }
        return vecCKCacheInfo.swigCPtr;
    }

    public void reserve(long j) {
        CKResourceJniJNI.VecCKCacheInfo_reserve(this.swigCPtr, this, j);
    }

    @Override // java.util.AbstractList, java.util.List
    public CKCacheInfo get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public CKCacheInfo remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public VecCKCacheInfo(CKCacheInfo[] cKCacheInfoArr) {
        this();
        reserve(cKCacheInfoArr.length);
        for (CKCacheInfo cKCacheInfo : cKCacheInfoArr) {
            add(cKCacheInfo);
        }
    }

    private void doAdd(CKCacheInfo cKCacheInfo) {
        CKResourceJniJNI.VecCKCacheInfo_doAdd__SWIG_0(this.swigCPtr, this, CKCacheInfo.getCPtr(cKCacheInfo), cKCacheInfo);
    }

    private CKCacheInfo doGet(int i) {
        long jVecCKCacheInfo_doGet = CKResourceJniJNI.VecCKCacheInfo_doGet(this.swigCPtr, this, i);
        if (jVecCKCacheInfo_doGet == 0) {
            return null;
        }
        return new CKCacheInfo(jVecCKCacheInfo_doGet, true);
    }

    private CKCacheInfo doRemove(int i) {
        long jVecCKCacheInfo_doRemove = CKResourceJniJNI.VecCKCacheInfo_doRemove(this.swigCPtr, this, i);
        if (jVecCKCacheInfo_doRemove == 0) {
            return null;
        }
        return new CKCacheInfo(jVecCKCacheInfo_doRemove, true);
    }

    public static long swigRelease(VecCKCacheInfo vecCKCacheInfo) {
        if (vecCKCacheInfo != null) {
            if (vecCKCacheInfo.swigCMemOwn) {
                long j = vecCKCacheInfo.swigCPtr;
                vecCKCacheInfo.swigCMemOwn = false;
                vecCKCacheInfo.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(CKCacheInfo cKCacheInfo) {
        ((AbstractList) this).modCount++;
        doAdd(cKCacheInfo);
        return true;
    }

    public VecCKCacheInfo(VecCKCacheInfo vecCKCacheInfo) {
        this(CKResourceJniJNI.new_VecCKCacheInfo__SWIG_1(getCPtr(vecCKCacheInfo), vecCKCacheInfo), true);
    }

    public VecCKCacheInfo(Iterable<CKCacheInfo> iterable) {
        this();
        Iterator<CKCacheInfo> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public VecCKCacheInfo(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        CKResourceJniJNI.VecCKCacheInfo_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public CKCacheInfo set(int i, CKCacheInfo cKCacheInfo) {
        return doSet(i, cKCacheInfo);
    }

    private void doAdd(int i, CKCacheInfo cKCacheInfo) {
        CKResourceJniJNI.VecCKCacheInfo_doAdd__SWIG_1(this.swigCPtr, this, i, CKCacheInfo.getCPtr(cKCacheInfo), cKCacheInfo);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, CKCacheInfo cKCacheInfo) {
        ((AbstractList) this).modCount++;
        doAdd(i, cKCacheInfo);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private CKCacheInfo doSet(int i, CKCacheInfo cKCacheInfo) {
        long jVecCKCacheInfo_doSet = CKResourceJniJNI.VecCKCacheInfo_doSet(this.swigCPtr, this, i, CKCacheInfo.getCPtr(cKCacheInfo), cKCacheInfo);
        if (jVecCKCacheInfo_doSet == 0) {
            return null;
        }
        return new CKCacheInfo(jVecCKCacheInfo_doSet, true);
    }

    public VecCKCacheInfo(int i, CKCacheInfo cKCacheInfo) {
        this(CKResourceJniJNI.new_VecCKCacheInfo__SWIG_2(i, CKCacheInfo.getCPtr(cKCacheInfo), cKCacheInfo), true);
    }
}
