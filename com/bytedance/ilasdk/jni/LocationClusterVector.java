package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class LocationClusterVector extends AbstractList<LocationCluster> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILAMaterialSDKJNI.LocationClusterVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILAMaterialSDKJNI.LocationClusterVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILAMaterialSDKJNI.LocationClusterVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.LocationClusterVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public LocationClusterVector() {
        this(ILAMaterialSDKJNI.new_LocationClusterVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_LocationClusterVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(LocationClusterVector locationClusterVector) {
        if (locationClusterVector == null) {
            return 0L;
        }
        return locationClusterVector.swigCPtr;
    }

    public void reserve(long j) {
        ILAMaterialSDKJNI.LocationClusterVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(LocationCluster locationCluster) {
        ILAMaterialSDKJNI.LocationClusterVector_doAdd__SWIG_0(this.swigCPtr, this, LocationCluster.getCPtr(locationCluster), locationCluster);
    }

    @Override // java.util.AbstractList, java.util.List
    public LocationCluster get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public LocationCluster remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public LocationClusterVector(LocationClusterVector locationClusterVector) {
        this(ILAMaterialSDKJNI.new_LocationClusterVector__SWIG_1(getCPtr(locationClusterVector), locationClusterVector), true);
    }

    private LocationCluster doGet(int i) {
        long jLocationClusterVector_doGet = ILAMaterialSDKJNI.LocationClusterVector_doGet(this.swigCPtr, this, i);
        if (jLocationClusterVector_doGet == 0) {
            return null;
        }
        return new LocationCluster(jLocationClusterVector_doGet, true);
    }

    private LocationCluster doRemove(int i) {
        long jLocationClusterVector_doRemove = ILAMaterialSDKJNI.LocationClusterVector_doRemove(this.swigCPtr, this, i);
        if (jLocationClusterVector_doRemove == 0) {
            return null;
        }
        return new LocationCluster(jLocationClusterVector_doRemove, true);
    }

    public static long swigRelease(LocationClusterVector locationClusterVector) {
        if (locationClusterVector != null) {
            if (locationClusterVector.swigCMemOwn) {
                long j = locationClusterVector.swigCPtr;
                locationClusterVector.swigCMemOwn = false;
                locationClusterVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(LocationCluster locationCluster) {
        ((AbstractList) this).modCount++;
        doAdd(locationCluster);
        return true;
    }

    public LocationClusterVector(Iterable<LocationCluster> iterable) {
        this();
        Iterator<LocationCluster> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public LocationClusterVector(LocationCluster[] locationClusterArr) {
        this();
        reserve(locationClusterArr.length);
        for (LocationCluster locationCluster : locationClusterArr) {
            add(locationCluster);
        }
    }

    public LocationClusterVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILAMaterialSDKJNI.LocationClusterVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public LocationCluster set(int i, LocationCluster locationCluster) {
        return doSet(i, locationCluster);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, LocationCluster locationCluster) {
        ((AbstractList) this).modCount++;
        doAdd(i, locationCluster);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, LocationCluster locationCluster) {
        ILAMaterialSDKJNI.LocationClusterVector_doAdd__SWIG_1(this.swigCPtr, this, i, LocationCluster.getCPtr(locationCluster), locationCluster);
    }

    private LocationCluster doSet(int i, LocationCluster locationCluster) {
        long jLocationClusterVector_doSet = ILAMaterialSDKJNI.LocationClusterVector_doSet(this.swigCPtr, this, i, LocationCluster.getCPtr(locationCluster), locationCluster);
        if (jLocationClusterVector_doSet == 0) {
            return null;
        }
        return new LocationCluster(jLocationClusterVector_doSet, true);
    }

    public LocationClusterVector(int i, LocationCluster locationCluster) {
        this(ILAMaterialSDKJNI.new_LocationClusterVector__SWIG_2(i, LocationCluster.getCPtr(locationCluster), locationCluster), true);
    }
}
