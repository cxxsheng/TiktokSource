package com.bytedance.ies.nleimage.jni;

import java.util.AbstractList;
import java.util.RandomAccess;

/* loaded from: classes49.dex */
public final class EditComponentVector extends AbstractList<FilterEditComponent> implements RandomAccess {
    public transient long a;
    public transient boolean b;

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        NLEImageSwigJNI.EditComponentVector_clear(this.a, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return NLEImageSwigJNI.EditComponentVector_isEmpty(this.a, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return NLEImageSwigJNI.EditComponentVector_doSize(this.a, this);
    }

    public EditComponentVector() {
        long jNew_EditComponentVector__SWIG_0 = NLEImageSwigJNI.new_EditComponentVector__SWIG_0();
        this.b = true;
        this.a = jNew_EditComponentVector__SWIG_0;
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.a;
            if (j != 0) {
                if (this.b) {
                    this.b = false;
                    NLEImageSwigJNI.delete_EditComponentVector(j);
                }
                this.a = 0L;
            }
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return new FilterEditComponent(NLEImageSwigJNI.EditComponentVector_doGet(this.a, this, i), false);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        ((AbstractList) this).modCount++;
        return new FilterEditComponent(NLEImageSwigJNI.EditComponentVector_doRemove(this.a, this, i), true);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        long j;
        FilterEditComponent filterEditComponent = (FilterEditComponent) obj;
        ((AbstractList) this).modCount++;
        long j2 = this.a;
        if (filterEditComponent == null) {
            j = 0;
        } else {
            j = filterEditComponent.LIZ;
        }
        NLEImageSwigJNI.EditComponentVector_doAdd__SWIG_0(j2, this, j, filterEditComponent);
        return true;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        NLEImageSwigJNI.EditComponentVector_doRemoveRange(this.a, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        long j;
        FilterEditComponent filterEditComponent = (FilterEditComponent) obj;
        ((AbstractList) this).modCount++;
        long j2 = this.a;
        if (filterEditComponent == null) {
            j = 0;
        } else {
            j = filterEditComponent.LIZ;
        }
        NLEImageSwigJNI.EditComponentVector_doAdd__SWIG_1(j2, this, i, j, filterEditComponent);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        long j;
        FilterEditComponent filterEditComponent = (FilterEditComponent) obj;
        long j2 = this.a;
        if (filterEditComponent == null) {
            j = 0;
        } else {
            j = filterEditComponent.LIZ;
        }
        return new FilterEditComponent(NLEImageSwigJNI.EditComponentVector_doSet(j2, this, i, j, filterEditComponent), true);
    }
}
