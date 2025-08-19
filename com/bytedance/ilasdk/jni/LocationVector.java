package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class LocationVector extends AbstractList<Location> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILASDKDouyinJNI.LocationVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILASDKDouyinJNI.LocationVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILASDKDouyinJNI.LocationVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILASDKDouyinJNI.LocationVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public LocationVector() {
        this(ILASDKDouyinJNI.new_LocationVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_LocationVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(LocationVector locationVector) {
        if (locationVector == null) {
            return 0L;
        }
        return locationVector.swigCPtr;
    }

    public void reserve(long j) {
        ILASDKDouyinJNI.LocationVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(Location location) {
        ILASDKDouyinJNI.LocationVector_doAdd__SWIG_0(this.swigCPtr, this, Location.getCPtr(location), location);
    }

    @Override // java.util.AbstractList, java.util.List
    public Location get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public Location remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public LocationVector(LocationVector locationVector) {
        this(ILASDKDouyinJNI.new_LocationVector__SWIG_1(getCPtr(locationVector), locationVector), true);
    }

    private Location doGet(int i) {
        long jLocationVector_doGet = ILASDKDouyinJNI.LocationVector_doGet(this.swigCPtr, this, i);
        if (jLocationVector_doGet == 0) {
            return null;
        }
        return new Location(jLocationVector_doGet, true);
    }

    private Location doRemove(int i) {
        long jLocationVector_doRemove = ILASDKDouyinJNI.LocationVector_doRemove(this.swigCPtr, this, i);
        if (jLocationVector_doRemove == 0) {
            return null;
        }
        return new Location(jLocationVector_doRemove, true);
    }

    public static long swigRelease(LocationVector locationVector) {
        if (locationVector != null) {
            if (locationVector.swigCMemOwn) {
                long j = locationVector.swigCPtr;
                locationVector.swigCMemOwn = false;
                locationVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Location location) {
        ((AbstractList) this).modCount++;
        doAdd(location);
        return true;
    }

    public LocationVector(Iterable<Location> iterable) {
        this();
        Iterator<Location> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public LocationVector(Location[] locationArr) {
        this();
        reserve(locationArr.length);
        for (Location location : locationArr) {
            add(location);
        }
    }

    public LocationVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILASDKDouyinJNI.LocationVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public Location set(int i, Location location) {
        return doSet(i, location);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Location location) {
        ((AbstractList) this).modCount++;
        doAdd(i, location);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, Location location) {
        ILASDKDouyinJNI.LocationVector_doAdd__SWIG_1(this.swigCPtr, this, i, Location.getCPtr(location), location);
    }

    private Location doSet(int i, Location location) {
        long jLocationVector_doSet = ILASDKDouyinJNI.LocationVector_doSet(this.swigCPtr, this, i, Location.getCPtr(location), location);
        if (jLocationVector_doSet == 0) {
            return null;
        }
        return new Location(jLocationVector_doSet, true);
    }

    public LocationVector(int i, Location location) {
        this(ILASDKDouyinJNI.new_LocationVector__SWIG_2(i, Location.getCPtr(location), location), true);
    }
}
