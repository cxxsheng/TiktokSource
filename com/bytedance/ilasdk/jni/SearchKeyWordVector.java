package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class SearchKeyWordVector extends AbstractList<SearchKeyWord> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILASDKDouyinJNI.SearchKeyWordVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILASDKDouyinJNI.SearchKeyWordVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILASDKDouyinJNI.SearchKeyWordVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILASDKDouyinJNI.SearchKeyWordVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public SearchKeyWordVector() {
        this(ILASDKDouyinJNI.new_SearchKeyWordVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_SearchKeyWordVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(SearchKeyWordVector searchKeyWordVector) {
        if (searchKeyWordVector == null) {
            return 0L;
        }
        return searchKeyWordVector.swigCPtr;
    }

    public void reserve(long j) {
        ILASDKDouyinJNI.SearchKeyWordVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(SearchKeyWord searchKeyWord) {
        ILASDKDouyinJNI.SearchKeyWordVector_doAdd__SWIG_0(this.swigCPtr, this, SearchKeyWord.getCPtr(searchKeyWord), searchKeyWord);
    }

    @Override // java.util.AbstractList, java.util.List
    public SearchKeyWord get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public SearchKeyWord remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public SearchKeyWordVector(SearchKeyWordVector searchKeyWordVector) {
        this(ILASDKDouyinJNI.new_SearchKeyWordVector__SWIG_1(getCPtr(searchKeyWordVector), searchKeyWordVector), true);
    }

    private SearchKeyWord doGet(int i) {
        long jSearchKeyWordVector_doGet = ILASDKDouyinJNI.SearchKeyWordVector_doGet(this.swigCPtr, this, i);
        if (jSearchKeyWordVector_doGet == 0) {
            return null;
        }
        return new SearchKeyWord(jSearchKeyWordVector_doGet, true);
    }

    private SearchKeyWord doRemove(int i) {
        long jSearchKeyWordVector_doRemove = ILASDKDouyinJNI.SearchKeyWordVector_doRemove(this.swigCPtr, this, i);
        if (jSearchKeyWordVector_doRemove == 0) {
            return null;
        }
        return new SearchKeyWord(jSearchKeyWordVector_doRemove, true);
    }

    public static long swigRelease(SearchKeyWordVector searchKeyWordVector) {
        if (searchKeyWordVector != null) {
            if (searchKeyWordVector.swigCMemOwn) {
                long j = searchKeyWordVector.swigCPtr;
                searchKeyWordVector.swigCMemOwn = false;
                searchKeyWordVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(SearchKeyWord searchKeyWord) {
        ((AbstractList) this).modCount++;
        doAdd(searchKeyWord);
        return true;
    }

    public SearchKeyWordVector(Iterable<SearchKeyWord> iterable) {
        this();
        Iterator<SearchKeyWord> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public SearchKeyWordVector(SearchKeyWord[] searchKeyWordArr) {
        this();
        reserve(searchKeyWordArr.length);
        for (SearchKeyWord searchKeyWord : searchKeyWordArr) {
            add(searchKeyWord);
        }
    }

    public SearchKeyWordVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILASDKDouyinJNI.SearchKeyWordVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public SearchKeyWord set(int i, SearchKeyWord searchKeyWord) {
        return doSet(i, searchKeyWord);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, SearchKeyWord searchKeyWord) {
        ((AbstractList) this).modCount++;
        doAdd(i, searchKeyWord);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, SearchKeyWord searchKeyWord) {
        ILASDKDouyinJNI.SearchKeyWordVector_doAdd__SWIG_1(this.swigCPtr, this, i, SearchKeyWord.getCPtr(searchKeyWord), searchKeyWord);
    }

    private SearchKeyWord doSet(int i, SearchKeyWord searchKeyWord) {
        long jSearchKeyWordVector_doSet = ILASDKDouyinJNI.SearchKeyWordVector_doSet(this.swigCPtr, this, i, SearchKeyWord.getCPtr(searchKeyWord), searchKeyWord);
        if (jSearchKeyWordVector_doSet == 0) {
            return null;
        }
        return new SearchKeyWord(jSearchKeyWordVector_doSet, true);
    }

    public SearchKeyWordVector(int i, SearchKeyWord searchKeyWord) {
        this(ILASDKDouyinJNI.new_SearchKeyWordVector__SWIG_2(i, SearchKeyWord.getCPtr(searchKeyWord), searchKeyWord), true);
    }
}
