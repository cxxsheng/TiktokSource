package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class SearchFilterStrategyVector extends AbstractList<SearchFilterStrategy> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILASDKDouyinJNI.SearchFilterStrategyVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILASDKDouyinJNI.SearchFilterStrategyVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILASDKDouyinJNI.SearchFilterStrategyVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILASDKDouyinJNI.SearchFilterStrategyVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public SearchFilterStrategyVector() {
        this(ILASDKDouyinJNI.new_SearchFilterStrategyVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_SearchFilterStrategyVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(SearchFilterStrategyVector searchFilterStrategyVector) {
        if (searchFilterStrategyVector == null) {
            return 0L;
        }
        return searchFilterStrategyVector.swigCPtr;
    }

    public void reserve(long j) {
        ILASDKDouyinJNI.SearchFilterStrategyVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(SearchFilterStrategy searchFilterStrategy) {
        ILASDKDouyinJNI.SearchFilterStrategyVector_doAdd__SWIG_0(this.swigCPtr, this, SearchFilterStrategy.getCPtr(searchFilterStrategy), searchFilterStrategy);
    }

    @Override // java.util.AbstractList, java.util.List
    public SearchFilterStrategy get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public SearchFilterStrategy remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public SearchFilterStrategyVector(SearchFilterStrategyVector searchFilterStrategyVector) {
        this(ILASDKDouyinJNI.new_SearchFilterStrategyVector__SWIG_1(getCPtr(searchFilterStrategyVector), searchFilterStrategyVector), true);
    }

    private SearchFilterStrategy doGet(int i) {
        long jSearchFilterStrategyVector_doGet = ILASDKDouyinJNI.SearchFilterStrategyVector_doGet(this.swigCPtr, this, i);
        if (jSearchFilterStrategyVector_doGet == 0) {
            return null;
        }
        return new SearchFilterStrategy(jSearchFilterStrategyVector_doGet, true);
    }

    private SearchFilterStrategy doRemove(int i) {
        long jSearchFilterStrategyVector_doRemove = ILASDKDouyinJNI.SearchFilterStrategyVector_doRemove(this.swigCPtr, this, i);
        if (jSearchFilterStrategyVector_doRemove == 0) {
            return null;
        }
        return new SearchFilterStrategy(jSearchFilterStrategyVector_doRemove, true);
    }

    public static long swigRelease(SearchFilterStrategyVector searchFilterStrategyVector) {
        if (searchFilterStrategyVector != null) {
            if (searchFilterStrategyVector.swigCMemOwn) {
                long j = searchFilterStrategyVector.swigCPtr;
                searchFilterStrategyVector.swigCMemOwn = false;
                searchFilterStrategyVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(SearchFilterStrategy searchFilterStrategy) {
        ((AbstractList) this).modCount++;
        doAdd(searchFilterStrategy);
        return true;
    }

    public SearchFilterStrategyVector(Iterable<SearchFilterStrategy> iterable) {
        this();
        Iterator<SearchFilterStrategy> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public SearchFilterStrategyVector(SearchFilterStrategy[] searchFilterStrategyArr) {
        this();
        reserve(searchFilterStrategyArr.length);
        for (SearchFilterStrategy searchFilterStrategy : searchFilterStrategyArr) {
            add(searchFilterStrategy);
        }
    }

    public SearchFilterStrategyVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILASDKDouyinJNI.SearchFilterStrategyVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public SearchFilterStrategy set(int i, SearchFilterStrategy searchFilterStrategy) {
        return doSet(i, searchFilterStrategy);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, SearchFilterStrategy searchFilterStrategy) {
        ((AbstractList) this).modCount++;
        doAdd(i, searchFilterStrategy);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, SearchFilterStrategy searchFilterStrategy) {
        ILASDKDouyinJNI.SearchFilterStrategyVector_doAdd__SWIG_1(this.swigCPtr, this, i, SearchFilterStrategy.getCPtr(searchFilterStrategy), searchFilterStrategy);
    }

    private SearchFilterStrategy doSet(int i, SearchFilterStrategy searchFilterStrategy) {
        long jSearchFilterStrategyVector_doSet = ILASDKDouyinJNI.SearchFilterStrategyVector_doSet(this.swigCPtr, this, i, SearchFilterStrategy.getCPtr(searchFilterStrategy), searchFilterStrategy);
        if (jSearchFilterStrategyVector_doSet == 0) {
            return null;
        }
        return new SearchFilterStrategy(jSearchFilterStrategyVector_doSet, true);
    }

    public SearchFilterStrategyVector(int i, SearchFilterStrategy searchFilterStrategy) {
        this(ILASDKDouyinJNI.new_SearchFilterStrategyVector__SWIG_2(i, SearchFilterStrategy.getCPtr(searchFilterStrategy), searchFilterStrategy), true);
    }
}
