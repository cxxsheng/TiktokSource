package com.bytedance.ies.mediaprocessors.delegates_jni;

import java.util.AbstractList;
import java.util.RandomAccess;

/* loaded from: classes50.dex */
public final class GroupTaskList extends AbstractList<IGroupTaskFunc> implements RandomAccess {
    public static final /* synthetic */ int c = 0;
    public transient long a;
    public transient boolean b;

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        MediaDelegatesJNI.GroupTaskList_clear(this.a, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return MediaDelegatesJNI.GroupTaskList_isEmpty(this.a, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return MediaDelegatesJNI.GroupTaskList_doSize(this.a, this);
    }

    public GroupTaskList() {
        this(MediaDelegatesJNI.new_GroupTaskList__SWIG_0(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.a;
            if (j != 0) {
                if (this.b) {
                    this.b = false;
                    MediaDelegatesJNI.delete_GroupTaskList(j);
                }
                this.a = 0L;
            }
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        long jGroupTaskList_doGet = MediaDelegatesJNI.GroupTaskList_doGet(this.a, this, i);
        if (jGroupTaskList_doGet == 0) {
            return null;
        }
        return new IGroupTaskFunc(jGroupTaskList_doGet, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        ((AbstractList) this).modCount++;
        long jGroupTaskList_doRemove = MediaDelegatesJNI.GroupTaskList_doRemove(this.a, this, i);
        if (jGroupTaskList_doRemove == 0) {
            return null;
        }
        return new IGroupTaskFunc(jGroupTaskList_doRemove, true);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        IGroupTaskFunc iGroupTaskFunc = (IGroupTaskFunc) obj;
        ((AbstractList) this).modCount++;
        MediaDelegatesJNI.GroupTaskList_doAdd__SWIG_0(this.a, this, IGroupTaskFunc.getCPtr(iGroupTaskFunc), iGroupTaskFunc);
        return true;
    }

    public GroupTaskList(long j, boolean z) {
        this.b = z;
        this.a = j;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        MediaDelegatesJNI.GroupTaskList_doRemoveRange(this.a, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        IGroupTaskFunc iGroupTaskFunc = (IGroupTaskFunc) obj;
        ((AbstractList) this).modCount++;
        MediaDelegatesJNI.GroupTaskList_doAdd__SWIG_1(this.a, this, i, IGroupTaskFunc.getCPtr(iGroupTaskFunc), iGroupTaskFunc);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        IGroupTaskFunc iGroupTaskFunc = (IGroupTaskFunc) obj;
        long jGroupTaskList_doSet = MediaDelegatesJNI.GroupTaskList_doSet(this.a, this, i, IGroupTaskFunc.getCPtr(iGroupTaskFunc), iGroupTaskFunc);
        if (jGroupTaskList_doSet == 0) {
            return null;
        }
        return new IGroupTaskFunc(jGroupTaskList_doSet, true);
    }
}
