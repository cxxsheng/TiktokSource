package com.ss.ugc.android.smartscan.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes50.dex */
public class ListRecognizeResult extends AbstractList<RecognizeResult> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return SmartScanJNI.ListRecognizeResult_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return SmartScanJNI.ListRecognizeResult_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        SmartScanJNI.ListRecognizeResult_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return SmartScanJNI.ListRecognizeResult_isEmpty(this.swigCPtr, this);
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
                SmartScanJNI.delete_ListRecognizeResult(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public ListRecognizeResult() {
        this(SmartScanJNI.new_ListRecognizeResult__SWIG_0(), true);
    }

    public static long getCPtr(ListRecognizeResult listRecognizeResult) {
        if (listRecognizeResult == null) {
            return 0L;
        }
        return listRecognizeResult.swigCPtr;
    }

    public void reserve(long j) {
        SmartScanJNI.ListRecognizeResult_reserve(this.swigCPtr, this, j);
    }

    public ListRecognizeResult(ListRecognizeResult listRecognizeResult) {
        this(SmartScanJNI.new_ListRecognizeResult__SWIG_1(getCPtr(listRecognizeResult), listRecognizeResult), true);
    }

    @Override // java.util.AbstractList, java.util.List
    public RecognizeResult get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public RecognizeResult remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    private void doAdd(RecognizeResult recognizeResult) {
        SmartScanJNI.ListRecognizeResult_doAdd__SWIG_0(this.swigCPtr, this, RecognizeResult.getCPtr(recognizeResult), recognizeResult);
    }

    private RecognizeResult doGet(int i) {
        long jListRecognizeResult_doGet = SmartScanJNI.ListRecognizeResult_doGet(this.swigCPtr, this, i);
        if (jListRecognizeResult_doGet == 0) {
            return null;
        }
        return new RecognizeResult(jListRecognizeResult_doGet, true);
    }

    private RecognizeResult doRemove(int i) {
        long jListRecognizeResult_doRemove = SmartScanJNI.ListRecognizeResult_doRemove(this.swigCPtr, this, i);
        if (jListRecognizeResult_doRemove == 0) {
            return null;
        }
        return new RecognizeResult(jListRecognizeResult_doRemove, true);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(RecognizeResult recognizeResult) {
        ((AbstractList) this).modCount++;
        doAdd(recognizeResult);
        return true;
    }

    public ListRecognizeResult(RecognizeResult[] recognizeResultArr) {
        this();
        reserve(recognizeResultArr.length);
        for (RecognizeResult recognizeResult : recognizeResultArr) {
            add(recognizeResult);
        }
    }

    public ListRecognizeResult(Iterable<RecognizeResult> iterable) {
        this();
        Iterator<RecognizeResult> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public ListRecognizeResult(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        SmartScanJNI.ListRecognizeResult_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public RecognizeResult set(int i, RecognizeResult recognizeResult) {
        return doSet(i, recognizeResult);
    }

    private void doAdd(int i, RecognizeResult recognizeResult) {
        SmartScanJNI.ListRecognizeResult_doAdd__SWIG_1(this.swigCPtr, this, i, RecognizeResult.getCPtr(recognizeResult), recognizeResult);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, RecognizeResult recognizeResult) {
        ((AbstractList) this).modCount++;
        doAdd(i, recognizeResult);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    public ListRecognizeResult(int i, RecognizeResult recognizeResult) {
        this(SmartScanJNI.new_ListRecognizeResult__SWIG_2(i, RecognizeResult.getCPtr(recognizeResult), recognizeResult), true);
    }

    private RecognizeResult doSet(int i, RecognizeResult recognizeResult) {
        long jListRecognizeResult_doSet = SmartScanJNI.ListRecognizeResult_doSet(this.swigCPtr, this, i, RecognizeResult.getCPtr(recognizeResult), recognizeResult);
        if (jListRecognizeResult_doSet == 0) {
            return null;
        }
        return new RecognizeResult(jListRecognizeResult_doSet, true);
    }
}
