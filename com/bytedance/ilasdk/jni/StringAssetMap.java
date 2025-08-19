package com.bytedance.ilasdk.jni;

import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes32.dex */
public class StringAssetMap extends AbstractMap<String, Asset> {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public static class Iterator {
        public transient boolean swigCMemOwn;
        public transient long swigCPtr;

        public void finalize() {
            delete();
        }

        public String getKey() {
            return ILAMaterialSDKJNI.StringAssetMap_Iterator_getKey(this.swigCPtr, this);
        }

        public Iterator getNextUnchecked() {
            return new Iterator(ILAMaterialSDKJNI.StringAssetMap_Iterator_getNextUnchecked(this.swigCPtr, this), true);
        }

        public synchronized void delete() {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    ILAMaterialSDKJNI.delete_StringAssetMap_Iterator(j);
                }
                this.swigCPtr = 0L;
            }
        }

        public Asset getValue() {
            long jStringAssetMap_Iterator_getValue = ILAMaterialSDKJNI.StringAssetMap_Iterator_getValue(this.swigCPtr, this);
            if (jStringAssetMap_Iterator_getValue == 0) {
                return null;
            }
            return new Asset(jStringAssetMap_Iterator_getValue, true);
        }

        public static long getCPtr(Iterator iterator) {
            if (iterator == null) {
                return 0L;
            }
            return iterator.swigCPtr;
        }

        public boolean isNot(Iterator iterator) {
            return ILAMaterialSDKJNI.StringAssetMap_Iterator_isNot(this.swigCPtr, this, getCPtr(iterator), iterator);
        }

        public void setValue(Asset asset) {
            ILAMaterialSDKJNI.StringAssetMap_Iterator_setValue(this.swigCPtr, this, Asset.getCPtr(asset), asset);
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
        return ILAMaterialSDKJNI.StringAssetMap_sizeImpl(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        ILAMaterialSDKJNI.StringAssetMap_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.StringAssetMap_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return sizeImpl();
    }

    public StringAssetMap() {
        this(ILAMaterialSDKJNI.new_StringAssetMap__SWIG_0(), true);
    }

    private Iterator begin() {
        return new Iterator(ILAMaterialSDKJNI.StringAssetMap_begin(this.swigCPtr, this), true);
    }

    private Iterator end() {
        return new Iterator(ILAMaterialSDKJNI.StringAssetMap_end(this.swigCPtr, this), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_StringAssetMap(j);
            }
            this.swigCPtr = 0L;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.ilasdk.jni.StringAssetMap$1, java.lang.Object] */
    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<String, Asset>> entrySet() {
        HashSet hashSet = new HashSet();
        Iterator iteratorEnd = end();
        for (Iterator iteratorBegin = begin(); iteratorBegin.isNot(iteratorEnd); iteratorBegin = iteratorBegin.getNextUnchecked()) {
            ?? r0 = new Map.Entry<String, Asset>() { // from class: com.bytedance.ilasdk.jni.StringAssetMap.1
                public Iterator iterator;

                @Override // java.util.Map.Entry
                public String getKey() {
                    return this.iterator.getKey();
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.Map.Entry
                public Asset getValue() {
                    return this.iterator.getValue();
                }

                public Map.Entry<String, Asset> init(Iterator iterator) {
                    this.iterator = iterator;
                    return this;
                }

                @Override // java.util.Map.Entry
                public Asset setValue(Asset asset) {
                    Asset value = this.iterator.getValue();
                    this.iterator.setValue(asset);
                    return value;
                }
            };
            r0.init(iteratorBegin);
            hashSet.add(r0);
        }
        return hashSet;
    }

    private boolean containsImpl(String str) {
        return ILAMaterialSDKJNI.StringAssetMap_containsImpl(this.swigCPtr, this, str);
    }

    public static long getCPtr(StringAssetMap stringAssetMap) {
        if (stringAssetMap == null) {
            return 0L;
        }
        return stringAssetMap.swigCPtr;
    }

    private Iterator find(String str) {
        return new Iterator(ILAMaterialSDKJNI.StringAssetMap_find(this.swigCPtr, this, str), true);
    }

    private void removeUnchecked(Iterator iterator) {
        ILAMaterialSDKJNI.StringAssetMap_removeUnchecked(this.swigCPtr, this, Iterator.getCPtr(iterator), iterator);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsImpl((String) obj);
    }

    public StringAssetMap(StringAssetMap stringAssetMap) {
        this(ILAMaterialSDKJNI.new_StringAssetMap__SWIG_1(getCPtr(stringAssetMap), stringAssetMap), true);
    }

    public static long swigRelease(StringAssetMap stringAssetMap) {
        if (stringAssetMap != null) {
            if (stringAssetMap.swigCMemOwn) {
                long j = stringAssetMap.swigCPtr;
                stringAssetMap.swigCMemOwn = false;
                stringAssetMap.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Asset get(Object obj) {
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
    public Asset remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        Iterator iteratorFind = find((String) obj);
        if (!iteratorFind.isNot(end())) {
            return null;
        }
        Asset value = iteratorFind.getValue();
        removeUnchecked(iteratorFind);
        return value;
    }

    public StringAssetMap(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void putUnchecked(String str, Asset asset) {
        ILAMaterialSDKJNI.StringAssetMap_putUnchecked(this.swigCPtr, this, str, Asset.getCPtr(asset), asset);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Asset put(String str, Asset asset) {
        Iterator iteratorFind = find(str);
        if (iteratorFind.isNot(end())) {
            Asset value = iteratorFind.getValue();
            iteratorFind.setValue(asset);
            return value;
        }
        putUnchecked(str, asset);
        return null;
    }
}
