package com.ss.ugc.android.smartscan.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes50.dex */
public class ListString extends AbstractList<String> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return SmartScanJNI.ListString_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return SmartScanJNI.ListString_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        SmartScanJNI.ListString_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return SmartScanJNI.ListString_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public ListString() {
        this(SmartScanJNI.new_ListString__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_ListString(j);
            }
            this.swigCPtr = 0L;
        }
    }

    private void doAdd(String str) {
        SmartScanJNI.ListString_doAdd__SWIG_0(this.swigCPtr, this, str);
    }

    private String doGet(int i) {
        return SmartScanJNI.ListString_doGet(this.swigCPtr, this, i);
    }

    private String doRemove(int i) {
        return SmartScanJNI.ListString_doRemove(this.swigCPtr, this, i);
    }

    public static long getCPtr(ListString listString) {
        if (listString == null) {
            return 0L;
        }
        return listString.swigCPtr;
    }

    public void reserve(long j) {
        SmartScanJNI.ListString_reserve(this.swigCPtr, this, j);
    }

    public ListString(ListString listString) {
        this(SmartScanJNI.new_ListString__SWIG_1(getCPtr(listString), listString), true);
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

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(String str) {
        ((AbstractList) this).modCount++;
        doAdd(str);
        return true;
    }

    public ListString(String[] strArr) {
        this();
        reserve(strArr.length);
        for (String str : strArr) {
            add(str);
        }
    }

    public ListString(Iterable<String> iterable) {
        this();
        Iterator<String> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public ListString(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        SmartScanJNI.ListString_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    private String doSet(int i, String str) {
        return SmartScanJNI.ListString_doSet(this.swigCPtr, this, i, str);
    }

    @Override // java.util.AbstractList, java.util.List
    public String set(int i, String str) {
        return doSet(i, str);
    }

    private void doAdd(int i, String str) {
        SmartScanJNI.ListString_doAdd__SWIG_1(this.swigCPtr, this, i, str);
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

    public ListString(int i, String str) {
        this(SmartScanJNI.new_ListString__SWIG_2(i, str), true);
    }
}
