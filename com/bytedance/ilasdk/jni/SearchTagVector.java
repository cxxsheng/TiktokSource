package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class SearchTagVector extends AbstractList<SearchTag> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILASDKDouyinJNI.SearchTagVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILASDKDouyinJNI.SearchTagVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILASDKDouyinJNI.SearchTagVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILASDKDouyinJNI.SearchTagVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public SearchTagVector() {
        this(ILASDKDouyinJNI.new_SearchTagVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_SearchTagVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(SearchTagVector searchTagVector) {
        if (searchTagVector == null) {
            return 0L;
        }
        return searchTagVector.swigCPtr;
    }

    public void reserve(long j) {
        ILASDKDouyinJNI.SearchTagVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(SearchTag searchTag) {
        ILASDKDouyinJNI.SearchTagVector_doAdd__SWIG_0(this.swigCPtr, this, SearchTag.getCPtr(searchTag), searchTag);
    }

    @Override // java.util.AbstractList, java.util.List
    public SearchTag get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public SearchTag remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public SearchTagVector(SearchTagVector searchTagVector) {
        this(ILASDKDouyinJNI.new_SearchTagVector__SWIG_1(getCPtr(searchTagVector), searchTagVector), true);
    }

    private SearchTag doGet(int i) {
        long jSearchTagVector_doGet = ILASDKDouyinJNI.SearchTagVector_doGet(this.swigCPtr, this, i);
        if (jSearchTagVector_doGet == 0) {
            return null;
        }
        return new SearchTag(jSearchTagVector_doGet, true);
    }

    private SearchTag doRemove(int i) {
        long jSearchTagVector_doRemove = ILASDKDouyinJNI.SearchTagVector_doRemove(this.swigCPtr, this, i);
        if (jSearchTagVector_doRemove == 0) {
            return null;
        }
        return new SearchTag(jSearchTagVector_doRemove, true);
    }

    public static long swigRelease(SearchTagVector searchTagVector) {
        if (searchTagVector != null) {
            if (searchTagVector.swigCMemOwn) {
                long j = searchTagVector.swigCPtr;
                searchTagVector.swigCMemOwn = false;
                searchTagVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(SearchTag searchTag) {
        ((AbstractList) this).modCount++;
        doAdd(searchTag);
        return true;
    }

    public SearchTagVector(Iterable<SearchTag> iterable) {
        this();
        Iterator<SearchTag> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public SearchTagVector(SearchTag[] searchTagArr) {
        this();
        reserve(searchTagArr.length);
        for (SearchTag searchTag : searchTagArr) {
            add(searchTag);
        }
    }

    public SearchTagVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILASDKDouyinJNI.SearchTagVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public SearchTag set(int i, SearchTag searchTag) {
        return doSet(i, searchTag);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, SearchTag searchTag) {
        ((AbstractList) this).modCount++;
        doAdd(i, searchTag);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, SearchTag searchTag) {
        ILASDKDouyinJNI.SearchTagVector_doAdd__SWIG_1(this.swigCPtr, this, i, SearchTag.getCPtr(searchTag), searchTag);
    }

    private SearchTag doSet(int i, SearchTag searchTag) {
        long jSearchTagVector_doSet = ILASDKDouyinJNI.SearchTagVector_doSet(this.swigCPtr, this, i, SearchTag.getCPtr(searchTag), searchTag);
        if (jSearchTagVector_doSet == 0) {
            return null;
        }
        return new SearchTag(jSearchTagVector_doSet, true);
    }

    public SearchTagVector(int i, SearchTag searchTag) {
        this(ILASDKDouyinJNI.new_SearchTagVector__SWIG_2(i, SearchTag.getCPtr(searchTag), searchTag), true);
    }
}
