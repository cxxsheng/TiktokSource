package com.bytedance.ies.mediaprocessors.extractor_jni;

import java.util.AbstractList;
import java.util.RandomAccess;

/* loaded from: classes50.dex */
public final class VecMultiResult extends AbstractList<MultiResult> implements RandomAccess {
    public transient long a;
    public transient boolean b;

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        MPFeatureExtractorJNI.VecMultiResult_clear(this.a, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return MPFeatureExtractorJNI.VecMultiResult_isEmpty(this.a, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return MPFeatureExtractorJNI.VecMultiResult_doSize(this.a, this);
    }

    public VecMultiResult() {
        long jNew_VecMultiResult__SWIG_0 = MPFeatureExtractorJNI.new_VecMultiResult__SWIG_0();
        this.b = true;
        this.a = jNew_VecMultiResult__SWIG_0;
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.a;
            if (j != 0) {
                if (this.b) {
                    this.b = false;
                    MPFeatureExtractorJNI.delete_VecMultiResult(j);
                }
                this.a = 0L;
            }
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        long jVecMultiResult_doGet = MPFeatureExtractorJNI.VecMultiResult_doGet(this.a, this, i);
        if (jVecMultiResult_doGet == 0) {
            return null;
        }
        return new MultiResult(jVecMultiResult_doGet);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        ((AbstractList) this).modCount++;
        long jVecMultiResult_doRemove = MPFeatureExtractorJNI.VecMultiResult_doRemove(this.a, this, i);
        if (jVecMultiResult_doRemove == 0) {
            return null;
        }
        return new MultiResult(jVecMultiResult_doRemove);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        long j;
        MultiResult multiResult = (MultiResult) obj;
        ((AbstractList) this).modCount++;
        long j2 = this.a;
        if (multiResult == null) {
            j = 0;
        } else {
            j = multiResult.LIZ;
        }
        MPFeatureExtractorJNI.VecMultiResult_doAdd__SWIG_0(j2, this, j, multiResult);
        return true;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        MPFeatureExtractorJNI.VecMultiResult_doRemoveRange(this.a, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        long j;
        MultiResult multiResult = (MultiResult) obj;
        ((AbstractList) this).modCount++;
        long j2 = this.a;
        if (multiResult == null) {
            j = 0;
        } else {
            j = multiResult.LIZ;
        }
        MPFeatureExtractorJNI.VecMultiResult_doAdd__SWIG_1(j2, this, i, j, multiResult);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        long j;
        MultiResult multiResult = (MultiResult) obj;
        long j2 = this.a;
        if (multiResult == null) {
            j = 0;
        } else {
            j = multiResult.LIZ;
        }
        long jVecMultiResult_doSet = MPFeatureExtractorJNI.VecMultiResult_doSet(j2, this, i, j, multiResult);
        if (jVecMultiResult_doSet == 0) {
            return null;
        }
        return new MultiResult(jVecMultiResult_doSet);
    }
}
