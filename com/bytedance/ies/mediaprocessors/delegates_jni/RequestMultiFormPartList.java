package com.bytedance.ies.mediaprocessors.delegates_jni;

import java.util.AbstractList;
import java.util.RandomAccess;

/* loaded from: classes50.dex */
public final class RequestMultiFormPartList extends AbstractList<RequestMultiFormPart> implements RandomAccess {
    public transient long a;
    public transient boolean b;

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        MediaDelegatesJNI.RequestMultiFormPartList_clear(this.a, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return MediaDelegatesJNI.RequestMultiFormPartList_isEmpty(this.a, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return MediaDelegatesJNI.RequestMultiFormPartList_doSize(this.a, this);
    }

    public RequestMultiFormPartList() {
        long jNew_RequestMultiFormPartList__SWIG_0 = MediaDelegatesJNI.new_RequestMultiFormPartList__SWIG_0();
        this.b = true;
        this.a = jNew_RequestMultiFormPartList__SWIG_0;
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.a;
            if (j != 0) {
                if (this.b) {
                    this.b = false;
                    MediaDelegatesJNI.delete_RequestMultiFormPartList(j);
                }
                this.a = 0L;
            }
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return new RequestMultiFormPart(MediaDelegatesJNI.RequestMultiFormPartList_doGet(this.a, this, i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        ((AbstractList) this).modCount++;
        return new RequestMultiFormPart(MediaDelegatesJNI.RequestMultiFormPartList_doRemove(this.a, this, i));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        long j;
        RequestMultiFormPart requestMultiFormPart = (RequestMultiFormPart) obj;
        ((AbstractList) this).modCount++;
        long j2 = this.a;
        if (requestMultiFormPart == null) {
            j = 0;
        } else {
            j = requestMultiFormPart.LIZ;
        }
        MediaDelegatesJNI.RequestMultiFormPartList_doAdd__SWIG_0(j2, this, j, requestMultiFormPart);
        return true;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        MediaDelegatesJNI.RequestMultiFormPartList_doRemoveRange(this.a, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        long j;
        RequestMultiFormPart requestMultiFormPart = (RequestMultiFormPart) obj;
        ((AbstractList) this).modCount++;
        long j2 = this.a;
        if (requestMultiFormPart == null) {
            j = 0;
        } else {
            j = requestMultiFormPart.LIZ;
        }
        MediaDelegatesJNI.RequestMultiFormPartList_doAdd__SWIG_1(j2, this, i, j, requestMultiFormPart);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        long j;
        RequestMultiFormPart requestMultiFormPart = (RequestMultiFormPart) obj;
        long j2 = this.a;
        if (requestMultiFormPart == null) {
            j = 0;
        } else {
            j = requestMultiFormPart.LIZ;
        }
        return new RequestMultiFormPart(MediaDelegatesJNI.RequestMultiFormPartList_doSet(j2, this, i, j, requestMultiFormPart));
    }
}
