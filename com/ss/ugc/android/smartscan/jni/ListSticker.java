package com.ss.ugc.android.smartscan.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes50.dex */
public class ListSticker extends AbstractList<RecommendSticker> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return SmartScanJNI.ListSticker_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return SmartScanJNI.ListSticker_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        SmartScanJNI.ListSticker_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return SmartScanJNI.ListSticker_isEmpty(this.swigCPtr, this);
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
                SmartScanJNI.delete_ListSticker(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public ListSticker() {
        this(SmartScanJNI.new_ListSticker__SWIG_0(), true);
    }

    public static long getCPtr(ListSticker listSticker) {
        if (listSticker == null) {
            return 0L;
        }
        return listSticker.swigCPtr;
    }

    public void reserve(long j) {
        SmartScanJNI.ListSticker_reserve(this.swigCPtr, this, j);
    }

    public ListSticker(ListSticker listSticker) {
        this(SmartScanJNI.new_ListSticker__SWIG_1(getCPtr(listSticker), listSticker), true);
    }

    @Override // java.util.AbstractList, java.util.List
    public RecommendSticker get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public RecommendSticker remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    private void doAdd(RecommendSticker recommendSticker) {
        SmartScanJNI.ListSticker_doAdd__SWIG_0(this.swigCPtr, this, RecommendSticker.getCPtr(recommendSticker), recommendSticker);
    }

    private RecommendSticker doGet(int i) {
        long jListSticker_doGet = SmartScanJNI.ListSticker_doGet(this.swigCPtr, this, i);
        if (jListSticker_doGet == 0) {
            return null;
        }
        return new RecommendSticker(jListSticker_doGet, true);
    }

    private RecommendSticker doRemove(int i) {
        long jListSticker_doRemove = SmartScanJNI.ListSticker_doRemove(this.swigCPtr, this, i);
        if (jListSticker_doRemove == 0) {
            return null;
        }
        return new RecommendSticker(jListSticker_doRemove, true);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(RecommendSticker recommendSticker) {
        ((AbstractList) this).modCount++;
        doAdd(recommendSticker);
        return true;
    }

    public ListSticker(RecommendSticker[] recommendStickerArr) {
        this();
        reserve(recommendStickerArr.length);
        for (RecommendSticker recommendSticker : recommendStickerArr) {
            add(recommendSticker);
        }
    }

    public ListSticker(Iterable<RecommendSticker> iterable) {
        this();
        Iterator<RecommendSticker> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public ListSticker(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        SmartScanJNI.ListSticker_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public RecommendSticker set(int i, RecommendSticker recommendSticker) {
        return doSet(i, recommendSticker);
    }

    private void doAdd(int i, RecommendSticker recommendSticker) {
        SmartScanJNI.ListSticker_doAdd__SWIG_1(this.swigCPtr, this, i, RecommendSticker.getCPtr(recommendSticker), recommendSticker);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, RecommendSticker recommendSticker) {
        ((AbstractList) this).modCount++;
        doAdd(i, recommendSticker);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    public ListSticker(int i, RecommendSticker recommendSticker) {
        this(SmartScanJNI.new_ListSticker__SWIG_2(i, RecommendSticker.getCPtr(recommendSticker), recommendSticker), true);
    }

    private RecommendSticker doSet(int i, RecommendSticker recommendSticker) {
        long jListSticker_doSet = SmartScanJNI.ListSticker_doSet(this.swigCPtr, this, i, RecommendSticker.getCPtr(recommendSticker), recommendSticker);
        if (jListSticker_doSet == 0) {
            return null;
        }
        return new RecommendSticker(jListSticker_doSet, true);
    }
}
