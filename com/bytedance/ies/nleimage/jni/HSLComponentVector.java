package com.bytedance.ies.nleimage.jni;

import java.util.AbstractList;
import java.util.RandomAccess;

/* loaded from: classes49.dex */
public final class HSLComponentVector extends AbstractList<FilterHSLComponent> implements RandomAccess {
    public transient long a;
    public transient boolean b;

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        NLEImageSwigJNI.HSLComponentVector_clear(this.a, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return NLEImageSwigJNI.HSLComponentVector_isEmpty(this.a, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return NLEImageSwigJNI.HSLComponentVector_doSize(this.a, this);
    }

    public HSLComponentVector() {
        long jNew_HSLComponentVector__SWIG_0 = NLEImageSwigJNI.new_HSLComponentVector__SWIG_0();
        this.b = true;
        this.a = jNew_HSLComponentVector__SWIG_0;
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.a;
            if (j != 0) {
                if (this.b) {
                    this.b = false;
                    NLEImageSwigJNI.delete_HSLComponentVector(j);
                }
                this.a = 0L;
            }
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return new FilterHSLComponent(NLEImageSwigJNI.HSLComponentVector_doGet(this.a, this, i), false);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        ((AbstractList) this).modCount++;
        return new FilterHSLComponent(NLEImageSwigJNI.HSLComponentVector_doRemove(this.a, this, i), true);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        long j;
        FilterHSLComponent filterHSLComponent = (FilterHSLComponent) obj;
        ((AbstractList) this).modCount++;
        long j2 = this.a;
        if (filterHSLComponent == null) {
            j = 0;
        } else {
            j = filterHSLComponent.LIZ;
        }
        NLEImageSwigJNI.HSLComponentVector_doAdd__SWIG_0(j2, this, j, filterHSLComponent);
        return true;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        NLEImageSwigJNI.HSLComponentVector_doRemoveRange(this.a, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        long j;
        FilterHSLComponent filterHSLComponent = (FilterHSLComponent) obj;
        ((AbstractList) this).modCount++;
        long j2 = this.a;
        if (filterHSLComponent == null) {
            j = 0;
        } else {
            j = filterHSLComponent.LIZ;
        }
        NLEImageSwigJNI.HSLComponentVector_doAdd__SWIG_1(j2, this, i, j, filterHSLComponent);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        long j;
        FilterHSLComponent filterHSLComponent = (FilterHSLComponent) obj;
        long j2 = this.a;
        if (filterHSLComponent == null) {
            j = 0;
        } else {
            j = filterHSLComponent.LIZ;
        }
        return new FilterHSLComponent(NLEImageSwigJNI.HSLComponentVector_doSet(j2, this, i, j, filterHSLComponent), true);
    }
}
