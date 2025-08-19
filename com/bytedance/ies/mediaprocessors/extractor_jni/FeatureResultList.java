package com.bytedance.ies.mediaprocessors.extractor_jni;

import java.util.AbstractList;
import java.util.RandomAccess;

/* loaded from: classes50.dex */
public final class FeatureResultList extends AbstractList<Result> implements RandomAccess {
    public static final /* synthetic */ int c = 0;
    public transient long a;
    public transient boolean b;

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        MPFeatureExtractorJNI.FeatureResultList_clear(this.a, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return MPFeatureExtractorJNI.FeatureResultList_isEmpty(this.a, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return MPFeatureExtractorJNI.FeatureResultList_doSize(this.a, this);
    }

    public FeatureResultList() {
        this(MPFeatureExtractorJNI.new_FeatureResultList__SWIG_0(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.a;
            if (j != 0) {
                if (this.b) {
                    this.b = false;
                    MPFeatureExtractorJNI.delete_FeatureResultList(j);
                }
                this.a = 0L;
            }
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        long jFeatureResultList_doGet = MPFeatureExtractorJNI.FeatureResultList_doGet(this.a, this, i);
        if (jFeatureResultList_doGet == 0) {
            return null;
        }
        return new Result(jFeatureResultList_doGet, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        ((AbstractList) this).modCount++;
        long jFeatureResultList_doRemove = MPFeatureExtractorJNI.FeatureResultList_doRemove(this.a, this, i);
        if (jFeatureResultList_doRemove == 0) {
            return null;
        }
        return new Result(jFeatureResultList_doRemove, true);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        Result result = (Result) obj;
        ((AbstractList) this).modCount++;
        MPFeatureExtractorJNI.FeatureResultList_doAdd__SWIG_0(this.a, this, Result.getCPtr(result), result);
        return true;
    }

    public FeatureResultList(long j, boolean z) {
        this.b = z;
        this.a = j;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        MPFeatureExtractorJNI.FeatureResultList_doRemoveRange(this.a, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        Result result = (Result) obj;
        ((AbstractList) this).modCount++;
        MPFeatureExtractorJNI.FeatureResultList_doAdd__SWIG_1(this.a, this, i, Result.getCPtr(result), result);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        Result result = (Result) obj;
        long jFeatureResultList_doSet = MPFeatureExtractorJNI.FeatureResultList_doSet(this.a, this, i, Result.getCPtr(result), result);
        if (jFeatureResultList_doSet == 0) {
            return null;
        }
        return new Result(jFeatureResultList_doSet, true);
    }
}
