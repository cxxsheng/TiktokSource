package com.bytedance.ies.mediaprocessors.extractor_jni;

import java.util.AbstractList;
import java.util.RandomAccess;

/* loaded from: classes50.dex */
public final class VecAlgorithmType extends AbstractList<AlgorithmType> implements RandomAccess {
    public static final /* synthetic */ int c = 0;
    public transient long a;
    public transient boolean b;

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        MPFeatureExtractorJNI.VecAlgorithmType_clear(this.a, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return MPFeatureExtractorJNI.VecAlgorithmType_isEmpty(this.a, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return MPFeatureExtractorJNI.VecAlgorithmType_doSize(this.a, this);
    }

    public VecAlgorithmType() {
        this(MPFeatureExtractorJNI.new_VecAlgorithmType__SWIG_0(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.a;
            if (j != 0) {
                if (this.b) {
                    this.b = false;
                    MPFeatureExtractorJNI.delete_VecAlgorithmType(j);
                }
                this.a = 0L;
            }
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return AlgorithmType.swigToEnum(MPFeatureExtractorJNI.VecAlgorithmType_doGet(this.a, this, i));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        MPFeatureExtractorJNI.VecAlgorithmType_doAdd__SWIG_0(this.a, this, ((AlgorithmType) obj).swigValue());
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        ((AbstractList) this).modCount++;
        return AlgorithmType.swigToEnum(MPFeatureExtractorJNI.VecAlgorithmType_doRemove(this.a, this, i));
    }

    public VecAlgorithmType(long j, boolean z) {
        this.b = z;
        this.a = j;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        MPFeatureExtractorJNI.VecAlgorithmType_doRemoveRange(this.a, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        return AlgorithmType.swigToEnum(MPFeatureExtractorJNI.VecAlgorithmType_doSet(this.a, this, i, ((AlgorithmType) obj).swigValue()));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        ((AbstractList) this).modCount++;
        MPFeatureExtractorJNI.VecAlgorithmType_doAdd__SWIG_1(this.a, this, i, ((AlgorithmType) obj).swigValue());
    }
}
