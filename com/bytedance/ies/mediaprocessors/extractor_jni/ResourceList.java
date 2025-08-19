package com.bytedance.ies.mediaprocessors.extractor_jni;

import java.util.AbstractList;
import java.util.RandomAccess;

/* loaded from: classes50.dex */
public final class ResourceList extends AbstractList<Resource> implements RandomAccess {
    public transient long a;
    public transient boolean b;

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        MPFeatureExtractorJNI.ResourceList_clear(this.a, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return MPFeatureExtractorJNI.ResourceList_isEmpty(this.a, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return MPFeatureExtractorJNI.ResourceList_doSize(this.a, this);
    }

    public ResourceList() {
        long jNew_ResourceList__SWIG_0 = MPFeatureExtractorJNI.new_ResourceList__SWIG_0();
        this.b = true;
        this.a = jNew_ResourceList__SWIG_0;
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.a;
            if (j != 0) {
                if (this.b) {
                    this.b = false;
                    MPFeatureExtractorJNI.delete_ResourceList(j);
                }
                this.a = 0L;
            }
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        long jResourceList_doGet = MPFeatureExtractorJNI.ResourceList_doGet(this.a, this, i);
        if (jResourceList_doGet == 0) {
            return null;
        }
        return new Resource(jResourceList_doGet);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        ((AbstractList) this).modCount++;
        long jResourceList_doRemove = MPFeatureExtractorJNI.ResourceList_doRemove(this.a, this, i);
        if (jResourceList_doRemove == 0) {
            return null;
        }
        return new Resource(jResourceList_doRemove);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        long j;
        Resource resource = (Resource) obj;
        ((AbstractList) this).modCount++;
        long j2 = this.a;
        if (resource == null) {
            j = 0;
        } else {
            j = resource.LIZ;
        }
        MPFeatureExtractorJNI.ResourceList_doAdd__SWIG_0(j2, this, j, resource);
        return true;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        MPFeatureExtractorJNI.ResourceList_doRemoveRange(this.a, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        long j;
        Resource resource = (Resource) obj;
        ((AbstractList) this).modCount++;
        long j2 = this.a;
        if (resource == null) {
            j = 0;
        } else {
            j = resource.LIZ;
        }
        MPFeatureExtractorJNI.ResourceList_doAdd__SWIG_1(j2, this, i, j, resource);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        long j;
        Resource resource = (Resource) obj;
        long j2 = this.a;
        if (resource == null) {
            j = 0;
        } else {
            j = resource.LIZ;
        }
        long jResourceList_doSet = MPFeatureExtractorJNI.ResourceList_doSet(j2, this, i, j, resource);
        if (jResourceList_doSet == 0) {
            return null;
        }
        return new Resource(jResourceList_doSet);
    }
}
