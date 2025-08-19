package com.bytedance.ies.nleimage.jni;

import java.util.AbstractList;
import java.util.RandomAccess;

/* loaded from: classes49.dex */
public final class LayerVector extends AbstractList<Layer> implements RandomAccess {
    public transient long a;
    public transient boolean b;

    public LayerVector() {
        this(NLEImageSwigJNI.new_LayerVector__SWIG_0());
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        NLEImageSwigJNI.LayerVector_clear(this.a, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return NLEImageSwigJNI.LayerVector_isEmpty(this.a, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return NLEImageSwigJNI.LayerVector_doSize(this.a, this);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.a;
            if (j != 0) {
                if (this.b) {
                    this.b = false;
                    NLEImageSwigJNI.delete_LayerVector(j);
                }
                this.a = 0L;
            }
        }
    }

    public LayerVector(long j) {
        this.b = true;
        this.a = j;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        long jLayerVector_doGet = NLEImageSwigJNI.LayerVector_doGet(this.a, this, i);
        if (jLayerVector_doGet == 0) {
            return null;
        }
        return new Layer(jLayerVector_doGet);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        ((AbstractList) this).modCount++;
        long jLayerVector_doRemove = NLEImageSwigJNI.LayerVector_doRemove(this.a, this, i);
        if (jLayerVector_doRemove == 0) {
            return null;
        }
        return new Layer(jLayerVector_doRemove);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        Layer layer = (Layer) obj;
        ((AbstractList) this).modCount++;
        NLEImageSwigJNI.LayerVector_doAdd__SWIG_0(this.a, this, Layer.LIZIZ(layer), layer);
        return true;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        NLEImageSwigJNI.LayerVector_doRemoveRange(this.a, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        Layer layer = (Layer) obj;
        ((AbstractList) this).modCount++;
        NLEImageSwigJNI.LayerVector_doAdd__SWIG_1(this.a, this, i, Layer.LIZIZ(layer), layer);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        Layer layer = (Layer) obj;
        long jLayerVector_doSet = NLEImageSwigJNI.LayerVector_doSet(this.a, this, i, Layer.LIZIZ(layer), layer);
        if (jLayerVector_doSet == 0) {
            return null;
        }
        return new Layer(jLayerVector_doSet);
    }
}
