package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class TagWeightVector extends AbstractList<TagWeight> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILASDKDouyinJNI.TagWeightVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILASDKDouyinJNI.TagWeightVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILASDKDouyinJNI.TagWeightVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILASDKDouyinJNI.TagWeightVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public TagWeightVector() {
        this(ILASDKDouyinJNI.new_TagWeightVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_TagWeightVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(TagWeightVector tagWeightVector) {
        if (tagWeightVector == null) {
            return 0L;
        }
        return tagWeightVector.swigCPtr;
    }

    @Override // java.util.AbstractList, java.util.List
    public TagWeight get(int i) {
        return doGet(i);
    }

    public void reserve(long j) {
        ILASDKDouyinJNI.TagWeightVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(TagWeight tagWeight) {
        ILASDKDouyinJNI.TagWeightVector_doAdd__SWIG_0(this.swigCPtr, this, TagWeight.getCPtr(tagWeight), tagWeight);
    }

    @Override // java.util.AbstractList, java.util.List
    public TagWeight remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public TagWeightVector(TagWeightVector tagWeightVector) {
        this(ILASDKDouyinJNI.new_TagWeightVector__SWIG_1(getCPtr(tagWeightVector), tagWeightVector), true);
    }

    private TagWeight doGet(int i) {
        long jTagWeightVector_doGet = ILASDKDouyinJNI.TagWeightVector_doGet(this.swigCPtr, this, i);
        if (jTagWeightVector_doGet == 0) {
            return null;
        }
        return new TagWeight(jTagWeightVector_doGet, true);
    }

    private TagWeight doRemove(int i) {
        long jTagWeightVector_doRemove = ILASDKDouyinJNI.TagWeightVector_doRemove(this.swigCPtr, this, i);
        if (jTagWeightVector_doRemove == 0) {
            return null;
        }
        return new TagWeight(jTagWeightVector_doRemove, true);
    }

    public static long swigRelease(TagWeightVector tagWeightVector) {
        if (tagWeightVector != null) {
            if (tagWeightVector.swigCMemOwn) {
                long j = tagWeightVector.swigCPtr;
                tagWeightVector.swigCMemOwn = false;
                tagWeightVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(TagWeight tagWeight) {
        ((AbstractList) this).modCount++;
        doAdd(tagWeight);
        return true;
    }

    public TagWeightVector(Iterable<TagWeight> iterable) {
        this();
        Iterator<TagWeight> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public TagWeightVector(TagWeight[] tagWeightArr) {
        this();
        reserve(tagWeightArr.length);
        for (TagWeight tagWeight : tagWeightArr) {
            add(tagWeight);
        }
    }

    public TagWeightVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILASDKDouyinJNI.TagWeightVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public TagWeight set(int i, TagWeight tagWeight) {
        return doSet(i, tagWeight);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, TagWeight tagWeight) {
        ((AbstractList) this).modCount++;
        doAdd(i, tagWeight);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, TagWeight tagWeight) {
        ILASDKDouyinJNI.TagWeightVector_doAdd__SWIG_1(this.swigCPtr, this, i, TagWeight.getCPtr(tagWeight), tagWeight);
    }

    private TagWeight doSet(int i, TagWeight tagWeight) {
        long jTagWeightVector_doSet = ILASDKDouyinJNI.TagWeightVector_doSet(this.swigCPtr, this, i, TagWeight.getCPtr(tagWeight), tagWeight);
        if (jTagWeightVector_doSet == 0) {
            return null;
        }
        return new TagWeight(jTagWeightVector_doSet, true);
    }

    public TagWeightVector(int i, TagWeight tagWeight) {
        this(ILASDKDouyinJNI.new_TagWeightVector__SWIG_2(i, TagWeight.getCPtr(tagWeight), tagWeight), true);
    }
}
