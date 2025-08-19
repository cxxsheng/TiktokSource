package com.bytedance.ies.nleimage.jni;

import java.util.AbstractList;
import java.util.RandomAccess;

/* loaded from: classes49.dex */
public final class StringVector extends AbstractList<String> implements RandomAccess {
    public transient long a;
    public transient boolean b;

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        NLEImageSwigJNI.StringVector_clear(this.a, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return NLEImageSwigJNI.StringVector_isEmpty(this.a, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return NLEImageSwigJNI.StringVector_doSize(this.a, this);
    }

    public StringVector() {
        long jNew_StringVector__SWIG_0 = NLEImageSwigJNI.new_StringVector__SWIG_0();
        this.b = true;
        this.a = jNew_StringVector__SWIG_0;
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.a;
            if (j != 0) {
                if (this.b) {
                    this.b = false;
                    NLEImageSwigJNI.delete_StringVector(j);
                }
                this.a = 0L;
            }
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        LIZ((String) obj);
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return NLEImageSwigJNI.StringVector_doGet(this.a, this, i);
    }

    public final void LIZ(String str) {
        ((AbstractList) this).modCount++;
        NLEImageSwigJNI.StringVector_doAdd__SWIG_0(this.a, this, str);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        ((AbstractList) this).modCount++;
        return NLEImageSwigJNI.StringVector_doRemove(this.a, this, i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        ((AbstractList) this).modCount++;
        NLEImageSwigJNI.StringVector_doAdd__SWIG_1(this.a, this, i, (String) obj);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        NLEImageSwigJNI.StringVector_doRemoveRange(this.a, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        return NLEImageSwigJNI.StringVector_doSet(this.a, this, i, (String) obj);
    }
}
