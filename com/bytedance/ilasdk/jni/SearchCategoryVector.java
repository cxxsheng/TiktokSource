package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class SearchCategoryVector extends AbstractList<SearchCategory> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILASDKDouyinJNI.SearchCategoryVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILASDKDouyinJNI.SearchCategoryVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILASDKDouyinJNI.SearchCategoryVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILASDKDouyinJNI.SearchCategoryVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public SearchCategoryVector() {
        this(ILASDKDouyinJNI.new_SearchCategoryVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_SearchCategoryVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(SearchCategoryVector searchCategoryVector) {
        if (searchCategoryVector == null) {
            return 0L;
        }
        return searchCategoryVector.swigCPtr;
    }

    public void reserve(long j) {
        ILASDKDouyinJNI.SearchCategoryVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(SearchCategory searchCategory) {
        ILASDKDouyinJNI.SearchCategoryVector_doAdd__SWIG_0(this.swigCPtr, this, SearchCategory.getCPtr(searchCategory), searchCategory);
    }

    @Override // java.util.AbstractList, java.util.List
    public SearchCategory get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public SearchCategory remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public SearchCategoryVector(SearchCategoryVector searchCategoryVector) {
        this(ILASDKDouyinJNI.new_SearchCategoryVector__SWIG_1(getCPtr(searchCategoryVector), searchCategoryVector), true);
    }

    private SearchCategory doGet(int i) {
        long jSearchCategoryVector_doGet = ILASDKDouyinJNI.SearchCategoryVector_doGet(this.swigCPtr, this, i);
        if (jSearchCategoryVector_doGet == 0) {
            return null;
        }
        return new SearchCategory(jSearchCategoryVector_doGet, true);
    }

    private SearchCategory doRemove(int i) {
        long jSearchCategoryVector_doRemove = ILASDKDouyinJNI.SearchCategoryVector_doRemove(this.swigCPtr, this, i);
        if (jSearchCategoryVector_doRemove == 0) {
            return null;
        }
        return new SearchCategory(jSearchCategoryVector_doRemove, true);
    }

    public static long swigRelease(SearchCategoryVector searchCategoryVector) {
        if (searchCategoryVector != null) {
            if (searchCategoryVector.swigCMemOwn) {
                long j = searchCategoryVector.swigCPtr;
                searchCategoryVector.swigCMemOwn = false;
                searchCategoryVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(SearchCategory searchCategory) {
        ((AbstractList) this).modCount++;
        doAdd(searchCategory);
        return true;
    }

    public SearchCategoryVector(Iterable<SearchCategory> iterable) {
        this();
        Iterator<SearchCategory> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public SearchCategoryVector(SearchCategory[] searchCategoryArr) {
        this();
        reserve(searchCategoryArr.length);
        for (SearchCategory searchCategory : searchCategoryArr) {
            add(searchCategory);
        }
    }

    public SearchCategoryVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILASDKDouyinJNI.SearchCategoryVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public SearchCategory set(int i, SearchCategory searchCategory) {
        return doSet(i, searchCategory);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, SearchCategory searchCategory) {
        ((AbstractList) this).modCount++;
        doAdd(i, searchCategory);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, SearchCategory searchCategory) {
        ILASDKDouyinJNI.SearchCategoryVector_doAdd__SWIG_1(this.swigCPtr, this, i, SearchCategory.getCPtr(searchCategory), searchCategory);
    }

    private SearchCategory doSet(int i, SearchCategory searchCategory) {
        long jSearchCategoryVector_doSet = ILASDKDouyinJNI.SearchCategoryVector_doSet(this.swigCPtr, this, i, SearchCategory.getCPtr(searchCategory), searchCategory);
        if (jSearchCategoryVector_doSet == 0) {
            return null;
        }
        return new SearchCategory(jSearchCategoryVector_doSet, true);
    }

    public SearchCategoryVector(int i, SearchCategory searchCategory) {
        this(ILASDKDouyinJNI.new_SearchCategoryVector__SWIG_2(i, SearchCategory.getCPtr(searchCategory), searchCategory), true);
    }
}
