package com.bytedance.ilasdk.jni;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes32.dex */
public class AssetVector extends AbstractList<Asset> implements RandomAccess {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    private int doSize() {
        return ILAMaterialSDKJNI.AssetVector_doSize(this.swigCPtr, this);
    }

    public long capacity() {
        return ILAMaterialSDKJNI.AssetVector_capacity(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ILAMaterialSDKJNI.AssetVector_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.AssetVector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }

    public AssetVector() {
        this(ILAMaterialSDKJNI.new_AssetVector__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_AssetVector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(AssetVector assetVector) {
        if (assetVector == null) {
            return 0L;
        }
        return assetVector.swigCPtr;
    }

    public void reserve(long j) {
        ILAMaterialSDKJNI.AssetVector_reserve(this.swigCPtr, this, j);
    }

    private void doAdd(Asset asset) {
        ILAMaterialSDKJNI.AssetVector_doAdd__SWIG_0(this.swigCPtr, this, Asset.getCPtr(asset), asset);
    }

    @Override // java.util.AbstractList, java.util.List
    public Asset get(int i) {
        return doGet(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public Asset remove(int i) {
        ((AbstractList) this).modCount++;
        return doRemove(i);
    }

    public AssetVector(AssetVector assetVector) {
        this(ILAMaterialSDKJNI.new_AssetVector__SWIG_1(getCPtr(assetVector), assetVector), true);
    }

    private Asset doGet(int i) {
        long jAssetVector_doGet = ILAMaterialSDKJNI.AssetVector_doGet(this.swigCPtr, this, i);
        if (jAssetVector_doGet == 0) {
            return null;
        }
        return new Asset(jAssetVector_doGet, true);
    }

    private Asset doRemove(int i) {
        long jAssetVector_doRemove = ILAMaterialSDKJNI.AssetVector_doRemove(this.swigCPtr, this, i);
        if (jAssetVector_doRemove == 0) {
            return null;
        }
        return new Asset(jAssetVector_doRemove, true);
    }

    public static long swigRelease(AssetVector assetVector) {
        if (assetVector != null) {
            if (assetVector.swigCMemOwn) {
                long j = assetVector.swigCPtr;
                assetVector.swigCMemOwn = false;
                assetVector.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Asset asset) {
        ((AbstractList) this).modCount++;
        doAdd(asset);
        return true;
    }

    public AssetVector(Iterable<Asset> iterable) {
        this();
        Iterator<Asset> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public AssetVector(Asset[] assetArr) {
        this();
        reserve(assetArr.length);
        for (Asset asset : assetArr) {
            add(asset);
        }
    }

    public AssetVector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void doRemoveRange(int i, int i2) {
        ILAMaterialSDKJNI.AssetVector_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public Asset set(int i, Asset asset) {
        return doSet(i, asset);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Asset asset) {
        ((AbstractList) this).modCount++;
        doAdd(i, asset);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i, i2);
    }

    private void doAdd(int i, Asset asset) {
        ILAMaterialSDKJNI.AssetVector_doAdd__SWIG_1(this.swigCPtr, this, i, Asset.getCPtr(asset), asset);
    }

    private Asset doSet(int i, Asset asset) {
        long jAssetVector_doSet = ILAMaterialSDKJNI.AssetVector_doSet(this.swigCPtr, this, i, Asset.getCPtr(asset), asset);
        if (jAssetVector_doSet == 0) {
            return null;
        }
        return new Asset(jAssetVector_doSet, true);
    }

    public AssetVector(int i, Asset asset) {
        this(ILAMaterialSDKJNI.new_AssetVector__SWIG_2(i, Asset.getCPtr(asset), asset), true);
    }
}
