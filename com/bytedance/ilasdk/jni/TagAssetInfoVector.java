package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class TagAssetInfoVector extends AbstractList<TagAssetInfo> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILAMaterialSDKJNI.TagAssetInfoVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILAMaterialSDKJNI.TagAssetInfoVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILAMaterialSDKJNI.TagAssetInfoVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.TagAssetInfoVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public TagAssetInfoVector() {
        this(ILAMaterialSDKJNI.new_TagAssetInfoVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_TagAssetInfoVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(TagAssetInfoVector tagAssetInfoVector) {
        if (tagAssetInfoVector == null) {
            return 0L;
        }
        return tagAssetInfoVector.swigCPtr;
    }

    public void reserve(long j) {
        ILAMaterialSDKJNI.TagAssetInfoVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(TagAssetInfo tagAssetInfo) {
        ILAMaterialSDKJNI.TagAssetInfoVector_doAdd__SWIG_0(this.swigCPtr, this, TagAssetInfo.getCPtr(tagAssetInfo), tagAssetInfo);
    }

    @Override // java.util.AbstractList, java.util.List
    public TagAssetInfo get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public TagAssetInfo remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public TagAssetInfoVector(TagAssetInfoVector tagAssetInfoVector) {
        this(ILAMaterialSDKJNI.new_TagAssetInfoVector__SWIG_1(getCPtr(tagAssetInfoVector), tagAssetInfoVector), true);
    }

    private TagAssetInfo doGet(int i) {
        long jTagAssetInfoVector_doGet = ILAMaterialSDKJNI.TagAssetInfoVector_doGet(this.swigCPtr, this, i);
        if (jTagAssetInfoVector_doGet == 0) {
            return null;
        }
        return new TagAssetInfo(jTagAssetInfoVector_doGet, true);
    }

    private TagAssetInfo doRemove(int i) {
        long jTagAssetInfoVector_doRemove = ILAMaterialSDKJNI.TagAssetInfoVector_doRemove(this.swigCPtr, this, i);
        if (jTagAssetInfoVector_doRemove == 0) {
            return null;
        }
        return new TagAssetInfo(jTagAssetInfoVector_doRemove, true);
    }

    public static long swigRelease(TagAssetInfoVector tagAssetInfoVector) {
        if (tagAssetInfoVector != null) {
            if (tagAssetInfoVector.swigCMemOwn) {
                long j = tagAssetInfoVector.swigCPtr;
                tagAssetInfoVector.swigCMemOwn = false;
                tagAssetInfoVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(TagAssetInfo tagAssetInfo) {
        ((AbstractList) this).modCount++;
        doAdd(tagAssetInfo);
        return true;
    }

    public TagAssetInfoVector(Iterable<TagAssetInfo> iterable) {
        this();
        Iterator<TagAssetInfo> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public TagAssetInfoVector(TagAssetInfo[] tagAssetInfoArr) {
        this();
        reserve(tagAssetInfoArr.length);
        for (TagAssetInfo tagAssetInfo : tagAssetInfoArr) {
            add(tagAssetInfo);
        }
    }

    public TagAssetInfoVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILAMaterialSDKJNI.TagAssetInfoVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public TagAssetInfo set(int i, TagAssetInfo tagAssetInfo) {
        return doSet(i, tagAssetInfo);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, TagAssetInfo tagAssetInfo) {
        ((AbstractList) this).modCount++;
        doAdd(i, tagAssetInfo);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, TagAssetInfo tagAssetInfo) {
        ILAMaterialSDKJNI.TagAssetInfoVector_doAdd__SWIG_1(this.swigCPtr, this, i, TagAssetInfo.getCPtr(tagAssetInfo), tagAssetInfo);
    }

    private TagAssetInfo doSet(int i, TagAssetInfo tagAssetInfo) {
        long jTagAssetInfoVector_doSet = ILAMaterialSDKJNI.TagAssetInfoVector_doSet(this.swigCPtr, this, i, TagAssetInfo.getCPtr(tagAssetInfo), tagAssetInfo);
        if (jTagAssetInfoVector_doSet == 0) {
            return null;
        }
        return new TagAssetInfo(jTagAssetInfoVector_doSet, true);
    }

    public TagAssetInfoVector(int i, TagAssetInfo tagAssetInfo) {
        this(ILAMaterialSDKJNI.new_TagAssetInfoVector__SWIG_2(i, TagAssetInfo.getCPtr(tagAssetInfo), tagAssetInfo), true);
    }
}
