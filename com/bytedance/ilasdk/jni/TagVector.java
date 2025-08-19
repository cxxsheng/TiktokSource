package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class TagVector extends AbstractList<Tag> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILAMaterialSDKJNI.TagVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILAMaterialSDKJNI.TagVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILAMaterialSDKJNI.TagVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.TagVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public TagVector() {
        this(ILAMaterialSDKJNI.new_TagVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_TagVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(TagVector tagVector) {
        if (tagVector == null) {
            return 0L;
        }
        return tagVector.swigCPtr;
    }

    @Override // java.util.AbstractList, java.util.List
    public Tag get(int i) {
        return doGet(i);
    }

    public void reserve(long j) {
        ILAMaterialSDKJNI.TagVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(Tag tag) {
        ILAMaterialSDKJNI.TagVector_doAdd__SWIG_0(this.swigCPtr, this, Tag.getCPtr(tag), tag);
    }

    @Override // java.util.AbstractList, java.util.List
    public Tag remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public TagVector(TagVector tagVector) {
        this(ILAMaterialSDKJNI.new_TagVector__SWIG_1(getCPtr(tagVector), tagVector), true);
    }

    private Tag doGet(int i) {
        long jTagVector_doGet = ILAMaterialSDKJNI.TagVector_doGet(this.swigCPtr, this, i);
        if (jTagVector_doGet == 0) {
            return null;
        }
        return new Tag(jTagVector_doGet, true);
    }

    private Tag doRemove(int i) {
        long jTagVector_doRemove = ILAMaterialSDKJNI.TagVector_doRemove(this.swigCPtr, this, i);
        if (jTagVector_doRemove == 0) {
            return null;
        }
        return new Tag(jTagVector_doRemove, true);
    }

    public static long swigRelease(TagVector tagVector) {
        if (tagVector != null) {
            if (tagVector.swigCMemOwn) {
                long j = tagVector.swigCPtr;
                tagVector.swigCMemOwn = false;
                tagVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Tag tag) {
        ((AbstractList) this).modCount++;
        doAdd(tag);
        return true;
    }

    public TagVector(Iterable<Tag> iterable) {
        this();
        Iterator<Tag> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public TagVector(Tag[] tagArr) {
        this();
        reserve(tagArr.length);
        for (Tag tag : tagArr) {
            add(tag);
        }
    }

    public TagVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILAMaterialSDKJNI.TagVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public Tag set(int i, Tag tag) {
        return doSet(i, tag);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Tag tag) {
        ((AbstractList) this).modCount++;
        doAdd(i, tag);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, Tag tag) {
        ILAMaterialSDKJNI.TagVector_doAdd__SWIG_1(this.swigCPtr, this, i, Tag.getCPtr(tag), tag);
    }

    private Tag doSet(int i, Tag tag) {
        long jTagVector_doSet = ILAMaterialSDKJNI.TagVector_doSet(this.swigCPtr, this, i, Tag.getCPtr(tag), tag);
        if (jTagVector_doSet == 0) {
            return null;
        }
        return new Tag(jTagVector_doSet, true);
    }

    public TagVector(int i, Tag tag) {
        this(ILAMaterialSDKJNI.new_TagVector__SWIG_2(i, Tag.getCPtr(tag), tag), true);
    }
}
