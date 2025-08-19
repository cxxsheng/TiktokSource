package com.bytedance.ies.nleimage.jni;

import java.util.AbstractList;
import java.util.RandomAccess;

/* loaded from: classes49.dex */
public final class ResourceVector extends AbstractList<Resource> implements RandomAccess {
    public transient long a;
    public transient boolean b;

    public ResourceVector() {
        this(NLEImageSwigJNI.new_ResourceVector__SWIG_0());
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        NLEImageSwigJNI.ResourceVector_clear(this.a, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return NLEImageSwigJNI.ResourceVector_isEmpty(this.a, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return NLEImageSwigJNI.ResourceVector_doSize(this.a, this);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.a;
            if (j != 0) {
                if (this.b) {
                    this.b = false;
                    NLEImageSwigJNI.delete_ResourceVector(j);
                }
                this.a = 0L;
            }
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        LIZ((Resource) obj);
        return true;
    }

    public ResourceVector(long j) {
        this.b = true;
        this.a = j;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return new Resource(NLEImageSwigJNI.ResourceVector_doGet(this.a, this, i), false);
    }

    public final void LIZ(Resource resource) {
        ((AbstractList) this).modCount++;
        NLEImageSwigJNI.ResourceVector_doAdd__SWIG_0(this.a, this, Resource.LIZ(resource), resource);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        ((AbstractList) this).modCount++;
        return new Resource(NLEImageSwigJNI.ResourceVector_doRemove(this.a, this, i), true);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        NLEImageSwigJNI.ResourceVector_doRemoveRange(this.a, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        Resource resource = (Resource) obj;
        ((AbstractList) this).modCount++;
        NLEImageSwigJNI.ResourceVector_doAdd__SWIG_1(this.a, this, i, Resource.LIZ(resource), resource);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        Resource resource = (Resource) obj;
        return new Resource(NLEImageSwigJNI.ResourceVector_doSet(this.a, this, i, Resource.LIZ(resource), resource), true);
    }
}
