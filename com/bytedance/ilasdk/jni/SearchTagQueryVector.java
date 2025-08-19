package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class SearchTagQueryVector extends AbstractList<SearchTagQuery> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILASDKDouyinJNI.SearchTagQueryVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILASDKDouyinJNI.SearchTagQueryVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILASDKDouyinJNI.SearchTagQueryVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILASDKDouyinJNI.SearchTagQueryVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public SearchTagQueryVector() {
        this(ILASDKDouyinJNI.new_SearchTagQueryVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_SearchTagQueryVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(SearchTagQueryVector searchTagQueryVector) {
        if (searchTagQueryVector == null) {
            return 0L;
        }
        return searchTagQueryVector.swigCPtr;
    }

    public void reserve(long j) {
        ILASDKDouyinJNI.SearchTagQueryVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(SearchTagQuery searchTagQuery) {
        ILASDKDouyinJNI.SearchTagQueryVector_doAdd__SWIG_0(this.swigCPtr, this, SearchTagQuery.getCPtr(searchTagQuery), searchTagQuery);
    }

    @Override // java.util.AbstractList, java.util.List
    public SearchTagQuery get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public SearchTagQuery remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public SearchTagQueryVector(SearchTagQueryVector searchTagQueryVector) {
        this(ILASDKDouyinJNI.new_SearchTagQueryVector__SWIG_1(getCPtr(searchTagQueryVector), searchTagQueryVector), true);
    }

    private SearchTagQuery doGet(int i) {
        long jSearchTagQueryVector_doGet = ILASDKDouyinJNI.SearchTagQueryVector_doGet(this.swigCPtr, this, i);
        if (jSearchTagQueryVector_doGet == 0) {
            return null;
        }
        return new SearchTagQuery(jSearchTagQueryVector_doGet, true);
    }

    private SearchTagQuery doRemove(int i) {
        long jSearchTagQueryVector_doRemove = ILASDKDouyinJNI.SearchTagQueryVector_doRemove(this.swigCPtr, this, i);
        if (jSearchTagQueryVector_doRemove == 0) {
            return null;
        }
        return new SearchTagQuery(jSearchTagQueryVector_doRemove, true);
    }

    public static long swigRelease(SearchTagQueryVector searchTagQueryVector) {
        if (searchTagQueryVector != null) {
            if (searchTagQueryVector.swigCMemOwn) {
                long j = searchTagQueryVector.swigCPtr;
                searchTagQueryVector.swigCMemOwn = false;
                searchTagQueryVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(SearchTagQuery searchTagQuery) {
        ((AbstractList) this).modCount++;
        doAdd(searchTagQuery);
        return true;
    }

    public SearchTagQueryVector(Iterable<SearchTagQuery> iterable) {
        this();
        Iterator<SearchTagQuery> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public SearchTagQueryVector(SearchTagQuery[] searchTagQueryArr) {
        this();
        reserve(searchTagQueryArr.length);
        for (SearchTagQuery searchTagQuery : searchTagQueryArr) {
            add(searchTagQuery);
        }
    }

    public SearchTagQueryVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILASDKDouyinJNI.SearchTagQueryVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public SearchTagQuery set(int i, SearchTagQuery searchTagQuery) {
        return doSet(i, searchTagQuery);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, SearchTagQuery searchTagQuery) {
        ((AbstractList) this).modCount++;
        doAdd(i, searchTagQuery);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, SearchTagQuery searchTagQuery) {
        ILASDKDouyinJNI.SearchTagQueryVector_doAdd__SWIG_1(this.swigCPtr, this, i, SearchTagQuery.getCPtr(searchTagQuery), searchTagQuery);
    }

    private SearchTagQuery doSet(int i, SearchTagQuery searchTagQuery) {
        long jSearchTagQueryVector_doSet = ILASDKDouyinJNI.SearchTagQueryVector_doSet(this.swigCPtr, this, i, SearchTagQuery.getCPtr(searchTagQuery), searchTagQuery);
        if (jSearchTagQueryVector_doSet == 0) {
            return null;
        }
        return new SearchTagQuery(jSearchTagQueryVector_doSet, true);
    }

    public SearchTagQueryVector(int i, SearchTagQuery searchTagQuery) {
        this(ILASDKDouyinJNI.new_SearchTagQueryVector__SWIG_2(i, SearchTagQuery.getCPtr(searchTagQuery), searchTagQuery), true);
    }
}
