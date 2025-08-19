package com.ss.ugc.android.davinciresource.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes47.dex */
public class VecString extends AbstractList<String> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return CKResourceJniJNI.VecString_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return CKResourceJniJNI.VecString_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        CKResourceJniJNI.VecString_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return CKResourceJniJNI.VecString_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public VecString() {
        this(CKResourceJniJNI.new_VecString__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                CKResourceJniJNI.delete_VecString(j);
            }
            this.swigCPtr = 0L;
        }
    }

    private String doGet(int i) {
        return CKResourceJniJNI.VecString_doGet(this.swigCPtr, this, i);
    }

    private String doRemove(int i) {
        return CKResourceJniJNI.VecString_doRemove(this.swigCPtr, this, i);
    }

    public static long getCPtr(VecString vecString) {
        if (vecString == null) {
            return 0L;
        }
        return vecString.swigCPtr;
    }

    public void reserve(long j) {
        CKResourceJniJNI.VecString_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(String str) {
        CKResourceJniJNI.VecString_doAdd__SWIG_0(this.swigCPtr, this, str);
    }

    @Override // java.util.AbstractList, java.util.List
    public String get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public String remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public VecString(String[] strArr) {
        this();
        reserve(strArr.length);
        for (String str : strArr) {
            add(str);
        }
    }

    public static long swigRelease(VecString vecString) {
        if (vecString != null) {
            if (vecString.swigCMemOwn) {
                long j = vecString.swigCPtr;
                vecString.swigCMemOwn = false;
                vecString.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(String str) {
        ((AbstractList) this).modCount++;
        doAdd(str);
        return true;
    }

    public VecString(VecString vecString) {
        this(CKResourceJniJNI.new_VecString__SWIG_1(getCPtr(vecString), vecString), true);
    }

    public VecString(Iterable<String> iterable) {
        this();
        Iterator<String> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public VecString(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doAdd(int i, String str) {
        CKResourceJniJNI.VecString_doAdd__SWIG_1(this.swigCPtr, this, i, str);
    }

    private void doRemoveRange(int i, int i2) {
        CKResourceJniJNI.VecString_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    private String doSet(int i, String str) {
        return CKResourceJniJNI.VecString_doSet(this.swigCPtr, this, i, str);
    }

    @Override // java.util.AbstractList, java.util.List
    public String set(int i, String str) {
        return doSet(i, str);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, String str) {
        ((AbstractList) this).modCount++;
        doAdd(i, str);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    public VecString(int i, String str) {
        this(CKResourceJniJNI.new_VecString__SWIG_2(i, str), true);
    }
}
