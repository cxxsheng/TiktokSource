package com.bytedance.ilasdk.jni;

import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes32.dex */
public class StringAssetLocationMap extends AbstractMap<String, AssetLocation> {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public static class Iterator {
        public transient boolean swigCMemOwn;
        public transient long swigCPtr;

        public void finalize() {
            delete();
        }

        public String getKey() {
            return ILAMaterialSDKJNI.StringAssetLocationMap_Iterator_getKey(this.swigCPtr, this);
        }

        public Iterator getNextUnchecked() {
            return new Iterator(ILAMaterialSDKJNI.StringAssetLocationMap_Iterator_getNextUnchecked(this.swigCPtr, this), true);
        }

        public synchronized void delete() {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    ILAMaterialSDKJNI.delete_StringAssetLocationMap_Iterator(j);
                }
                this.swigCPtr = 0L;
            }
        }

        public AssetLocation getValue() {
            long jStringAssetLocationMap_Iterator_getValue = ILAMaterialSDKJNI.StringAssetLocationMap_Iterator_getValue(this.swigCPtr, this);
            if (jStringAssetLocationMap_Iterator_getValue == 0) {
                return null;
            }
            return new AssetLocation(jStringAssetLocationMap_Iterator_getValue, true);
        }

        public static long getCPtr(Iterator iterator) {
            if (iterator == null) {
                return 0L;
            }
            return iterator.swigCPtr;
        }

        public boolean isNot(Iterator iterator) {
            return ILAMaterialSDKJNI.StringAssetLocationMap_Iterator_isNot(this.swigCPtr, this, getCPtr(iterator), iterator);
        }

        public void setValue(AssetLocation assetLocation) {
            ILAMaterialSDKJNI.StringAssetLocationMap_Iterator_setValue(this.swigCPtr, this, AssetLocation.getCPtr(assetLocation), assetLocation);
        }

        public static long swigRelease(Iterator iterator) {
            if (iterator != null) {
                if (iterator.swigCMemOwn) {
                    long j = iterator.swigCPtr;
                    iterator.swigCMemOwn = false;
                    iterator.delete();
                    return j;
                }
                throw new RuntimeException("Cannot release ownership as memory is not owned");
            }
            return 0L;
        }

        public Iterator(long j, boolean z) {
            this.swigCMemOwn = z;
            this.swigCPtr = j;
        }
    }

    public void finalize() {
        delete();
    }

    private int sizeImpl() {
        return ILAMaterialSDKJNI.StringAssetLocationMap_sizeImpl(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        ILAMaterialSDKJNI.StringAssetLocationMap_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.StringAssetLocationMap_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return sizeImpl();
    }

    public StringAssetLocationMap() {
        this(ILAMaterialSDKJNI.new_StringAssetLocationMap__SWIG_0(), true);
    }

    private Iterator begin() {
        return new Iterator(ILAMaterialSDKJNI.StringAssetLocationMap_begin(this.swigCPtr, this), true);
    }

    private Iterator end() {
        return new Iterator(ILAMaterialSDKJNI.StringAssetLocationMap_end(this.swigCPtr, this), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_StringAssetLocationMap(j);
            }
            this.swigCPtr = 0L;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.ilasdk.jni.StringAssetLocationMap$1, java.lang.Object] */
    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<String, AssetLocation>> entrySet() {
        HashSet hashSet = new HashSet();
        Iterator iteratorEnd = end();
        for (Iterator iteratorBegin = begin(); iteratorBegin.isNot(iteratorEnd); iteratorBegin = iteratorBegin.getNextUnchecked()) {
            ?? r0 = new Map.Entry<String, AssetLocation>() { // from class: com.bytedance.ilasdk.jni.StringAssetLocationMap.1
                public Iterator iterator;

                @Override // java.util.Map.Entry
                public String getKey() {
                    return this.iterator.getKey();
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.Map.Entry
                public AssetLocation getValue() {
                    return this.iterator.getValue();
                }

                public Map.Entry<String, AssetLocation> init(Iterator iterator) {
                    this.iterator = iterator;
                    return this;
                }

                @Override // java.util.Map.Entry
                public AssetLocation setValue(AssetLocation assetLocation) {
                    AssetLocation value = this.iterator.getValue();
                    this.iterator.setValue(assetLocation);
                    return value;
                }
            };
            r0.init(iteratorBegin);
            hashSet.add(r0);
        }
        return hashSet;
    }

    private boolean containsImpl(String str) {
        return ILAMaterialSDKJNI.StringAssetLocationMap_containsImpl(this.swigCPtr, this, str);
    }

    public static long getCPtr(StringAssetLocationMap stringAssetLocationMap) {
        if (stringAssetLocationMap == null) {
            return 0L;
        }
        return stringAssetLocationMap.swigCPtr;
    }

    private Iterator find(String str) {
        return new Iterator(ILAMaterialSDKJNI.StringAssetLocationMap_find(this.swigCPtr, this, str), true);
    }

    private void removeUnchecked(Iterator iterator) {
        ILAMaterialSDKJNI.StringAssetLocationMap_removeUnchecked(this.swigCPtr, this, Iterator.getCPtr(iterator), iterator);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsImpl((String) obj);
    }

    public StringAssetLocationMap(StringAssetLocationMap stringAssetLocationMap) {
        this(ILAMaterialSDKJNI.new_StringAssetLocationMap__SWIG_1(getCPtr(stringAssetLocationMap), stringAssetLocationMap), true);
    }

    public static long swigRelease(StringAssetLocationMap stringAssetLocationMap) {
        if (stringAssetLocationMap != null) {
            if (stringAssetLocationMap.swigCMemOwn) {
                long j = stringAssetLocationMap.swigCPtr;
                stringAssetLocationMap.swigCMemOwn = false;
                stringAssetLocationMap.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public AssetLocation get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        Iterator iteratorFind = find((String) obj);
        if (!iteratorFind.isNot(end())) {
            return null;
        }
        return iteratorFind.getValue();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public AssetLocation remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        Iterator iteratorFind = find((String) obj);
        if (!iteratorFind.isNot(end())) {
            return null;
        }
        AssetLocation value = iteratorFind.getValue();
        removeUnchecked(iteratorFind);
        return value;
    }

    public StringAssetLocationMap(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void putUnchecked(String str, AssetLocation assetLocation) {
        ILAMaterialSDKJNI.StringAssetLocationMap_putUnchecked(this.swigCPtr, this, str, AssetLocation.getCPtr(assetLocation), assetLocation);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public AssetLocation put(String str, AssetLocation assetLocation) {
        Iterator iteratorFind = find(str);
        if (iteratorFind.isNot(end())) {
            AssetLocation value = iteratorFind.getValue();
            iteratorFind.setValue(assetLocation);
            return value;
        }
        putUnchecked(str, assetLocation);
        return null;
    }
}
