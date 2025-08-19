package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class SearchMatchInfoVector extends AbstractList<SearchMatchInfo> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILASDKDouyinJNI.SearchMatchInfoVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILASDKDouyinJNI.SearchMatchInfoVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILASDKDouyinJNI.SearchMatchInfoVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILASDKDouyinJNI.SearchMatchInfoVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public SearchMatchInfoVector() {
        this(ILASDKDouyinJNI.new_SearchMatchInfoVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_SearchMatchInfoVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(SearchMatchInfoVector searchMatchInfoVector) {
        if (searchMatchInfoVector == null) {
            return 0L;
        }
        return searchMatchInfoVector.swigCPtr;
    }

    public void reserve(long j) {
        ILASDKDouyinJNI.SearchMatchInfoVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(SearchMatchInfo searchMatchInfo) {
        ILASDKDouyinJNI.SearchMatchInfoVector_doAdd__SWIG_0(this.swigCPtr, this, SearchMatchInfo.getCPtr(searchMatchInfo), searchMatchInfo);
    }

    @Override // java.util.AbstractList, java.util.List
    public SearchMatchInfo get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public SearchMatchInfo remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public SearchMatchInfoVector(SearchMatchInfoVector searchMatchInfoVector) {
        this(ILASDKDouyinJNI.new_SearchMatchInfoVector__SWIG_1(getCPtr(searchMatchInfoVector), searchMatchInfoVector), true);
    }

    private SearchMatchInfo doGet(int i) {
        long jSearchMatchInfoVector_doGet = ILASDKDouyinJNI.SearchMatchInfoVector_doGet(this.swigCPtr, this, i);
        if (jSearchMatchInfoVector_doGet == 0) {
            return null;
        }
        return new SearchMatchInfo(jSearchMatchInfoVector_doGet, true);
    }

    private SearchMatchInfo doRemove(int i) {
        long jSearchMatchInfoVector_doRemove = ILASDKDouyinJNI.SearchMatchInfoVector_doRemove(this.swigCPtr, this, i);
        if (jSearchMatchInfoVector_doRemove == 0) {
            return null;
        }
        return new SearchMatchInfo(jSearchMatchInfoVector_doRemove, true);
    }

    public static long swigRelease(SearchMatchInfoVector searchMatchInfoVector) {
        if (searchMatchInfoVector != null) {
            if (searchMatchInfoVector.swigCMemOwn) {
                long j = searchMatchInfoVector.swigCPtr;
                searchMatchInfoVector.swigCMemOwn = false;
                searchMatchInfoVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(SearchMatchInfo searchMatchInfo) {
        ((AbstractList) this).modCount++;
        doAdd(searchMatchInfo);
        return true;
    }

    public SearchMatchInfoVector(Iterable<SearchMatchInfo> iterable) {
        this();
        Iterator<SearchMatchInfo> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public SearchMatchInfoVector(SearchMatchInfo[] searchMatchInfoArr) {
        this();
        reserve(searchMatchInfoArr.length);
        for (SearchMatchInfo searchMatchInfo : searchMatchInfoArr) {
            add(searchMatchInfo);
        }
    }

    public SearchMatchInfoVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILASDKDouyinJNI.SearchMatchInfoVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public SearchMatchInfo set(int i, SearchMatchInfo searchMatchInfo) {
        return doSet(i, searchMatchInfo);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, SearchMatchInfo searchMatchInfo) {
        ((AbstractList) this).modCount++;
        doAdd(i, searchMatchInfo);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, SearchMatchInfo searchMatchInfo) {
        ILASDKDouyinJNI.SearchMatchInfoVector_doAdd__SWIG_1(this.swigCPtr, this, i, SearchMatchInfo.getCPtr(searchMatchInfo), searchMatchInfo);
    }

    private SearchMatchInfo doSet(int i, SearchMatchInfo searchMatchInfo) {
        long jSearchMatchInfoVector_doSet = ILASDKDouyinJNI.SearchMatchInfoVector_doSet(this.swigCPtr, this, i, SearchMatchInfo.getCPtr(searchMatchInfo), searchMatchInfo);
        if (jSearchMatchInfoVector_doSet == 0) {
            return null;
        }
        return new SearchMatchInfo(jSearchMatchInfoVector_doSet, true);
    }

    public SearchMatchInfoVector(int i, SearchMatchInfo searchMatchInfo) {
        this(ILASDKDouyinJNI.new_SearchMatchInfoVector__SWIG_2(i, SearchMatchInfo.getCPtr(searchMatchInfo), searchMatchInfo), true);
    }
}
