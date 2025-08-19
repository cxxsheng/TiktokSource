package com.bytedance.ies.effecteditor.swig;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes47.dex */
public class EEStdStringToStringUnorderedMapList extends AbstractList<EEStdStringToStringUnorderedMap> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return EffectEditorJniJNI.EEStdStringToStringUnorderedMapList_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return EffectEditorJniJNI.EEStdStringToStringUnorderedMapList_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        EffectEditorJniJNI.EEStdStringToStringUnorderedMapList_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return EffectEditorJniJNI.EEStdStringToStringUnorderedMapList_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public EEStdStringToStringUnorderedMapList() {
        this(EffectEditorJniJNI.new_EEStdStringToStringUnorderedMapList__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                EffectEditorJniJNI.delete_EEStdStringToStringUnorderedMapList(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(EEStdStringToStringUnorderedMapList eEStdStringToStringUnorderedMapList) {
        if (eEStdStringToStringUnorderedMapList == null) {
            return 0L;
        }
        return eEStdStringToStringUnorderedMapList.swigCPtr;
    }

    public void reserve(long j) {
        EffectEditorJniJNI.EEStdStringToStringUnorderedMapList_reserve(this.swigCPtr, this, j);
    }

    private EEStdStringToStringUnorderedMap doGet(int i) {
        return new EEStdStringToStringUnorderedMap(EffectEditorJniJNI.EEStdStringToStringUnorderedMapList_doGet(this.swigCPtr, this, i), false);
    }

    private EEStdStringToStringUnorderedMap doRemove(int i) {
        return new EEStdStringToStringUnorderedMap(EffectEditorJniJNI.EEStdStringToStringUnorderedMapList_doRemove(this.swigCPtr, this, i), true);
    }

    @Override // java.util.AbstractList, java.util.List
    public EEStdStringToStringUnorderedMap get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public EEStdStringToStringUnorderedMap remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public EEStdStringToStringUnorderedMapList(EEStdStringToStringUnorderedMap[] eEStdStringToStringUnorderedMapArr) {
        this();
        reserve(eEStdStringToStringUnorderedMapArr.length);
        for (EEStdStringToStringUnorderedMap eEStdStringToStringUnorderedMap : eEStdStringToStringUnorderedMapArr) {
            add(eEStdStringToStringUnorderedMap);
        }
    }

    private void doAdd(EEStdStringToStringUnorderedMap eEStdStringToStringUnorderedMap) {
        EffectEditorJniJNI.EEStdStringToStringUnorderedMapList_doAdd__SWIG_0(this.swigCPtr, this, EEStdStringToStringUnorderedMap.getCPtr(eEStdStringToStringUnorderedMap), eEStdStringToStringUnorderedMap);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(EEStdStringToStringUnorderedMap eEStdStringToStringUnorderedMap) {
        ((AbstractList) this).modCount++;
        doAdd(eEStdStringToStringUnorderedMap);
        return true;
    }

    public EEStdStringToStringUnorderedMapList(EEStdStringToStringUnorderedMapList eEStdStringToStringUnorderedMapList) {
        this(EffectEditorJniJNI.new_EEStdStringToStringUnorderedMapList__SWIG_1(getCPtr(eEStdStringToStringUnorderedMapList), eEStdStringToStringUnorderedMapList), true);
    }

    public EEStdStringToStringUnorderedMapList(Iterable<EEStdStringToStringUnorderedMap> iterable) {
        this();
        Iterator<EEStdStringToStringUnorderedMap> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public EEStdStringToStringUnorderedMapList(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        EffectEditorJniJNI.EEStdStringToStringUnorderedMapList_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public EEStdStringToStringUnorderedMap set(int i, EEStdStringToStringUnorderedMap eEStdStringToStringUnorderedMap) {
        return doSet(i, eEStdStringToStringUnorderedMap);
    }

    private void doAdd(int i, EEStdStringToStringUnorderedMap eEStdStringToStringUnorderedMap) {
        EffectEditorJniJNI.EEStdStringToStringUnorderedMapList_doAdd__SWIG_1(this.swigCPtr, this, i, EEStdStringToStringUnorderedMap.getCPtr(eEStdStringToStringUnorderedMap), eEStdStringToStringUnorderedMap);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, EEStdStringToStringUnorderedMap eEStdStringToStringUnorderedMap) {
        ((AbstractList) this).modCount++;
        doAdd(i, eEStdStringToStringUnorderedMap);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private EEStdStringToStringUnorderedMap doSet(int i, EEStdStringToStringUnorderedMap eEStdStringToStringUnorderedMap) {
        return new EEStdStringToStringUnorderedMap(EffectEditorJniJNI.EEStdStringToStringUnorderedMapList_doSet(this.swigCPtr, this, i, EEStdStringToStringUnorderedMap.getCPtr(eEStdStringToStringUnorderedMap), eEStdStringToStringUnorderedMap), true);
    }

    public EEStdStringToStringUnorderedMapList(int i, EEStdStringToStringUnorderedMap eEStdStringToStringUnorderedMap) {
        this(EffectEditorJniJNI.new_EEStdStringToStringUnorderedMapList__SWIG_2(i, EEStdStringToStringUnorderedMap.getCPtr(eEStdStringToStringUnorderedMap), eEStdStringToStringUnorderedMap), true);
    }
}
