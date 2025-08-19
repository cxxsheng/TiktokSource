package com.bytedance.ies.mediaprocessors.extractor_jni;

import java.util.AbstractList;
import java.util.RandomAccess;

/* loaded from: classes50.dex */
public final class VecString extends AbstractList<String> implements RandomAccess {
    public static final /* synthetic */ int c = 0;
    public transient long a;
    public transient boolean b;

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        MPFeatureExtractorJNI.VecString_clear(this.a, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return MPFeatureExtractorJNI.VecString_isEmpty(this.a, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return MPFeatureExtractorJNI.VecString_doSize(this.a, this);
    }

    public VecString() {
        this(MPFeatureExtractorJNI.new_VecString__SWIG_0(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.a;
            if (j != 0) {
                if (this.b) {
                    this.b = false;
                    MPFeatureExtractorJNI.delete_VecString(j);
                }
                this.a = 0L;
            }
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return MPFeatureExtractorJNI.VecString_doGet(this.a, this, i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        MPFeatureExtractorJNI.VecString_doAdd__SWIG_0(this.a, this, (String) obj);
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        ((AbstractList) this).modCount++;
        return MPFeatureExtractorJNI.VecString_doRemove(this.a, this, i);
    }

    public VecString(long j, boolean z) {
        this.b = z;
        this.a = j;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        MPFeatureExtractorJNI.VecString_doRemoveRange(this.a, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        return MPFeatureExtractorJNI.VecString_doSet(this.a, this, i, (String) obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        ((AbstractList) this).modCount++;
        MPFeatureExtractorJNI.VecString_doAdd__SWIG_1(this.a, this, i, (String) obj);
    }
}
