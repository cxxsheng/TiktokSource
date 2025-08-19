package com.bytedance.ilasdk.jni;

import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes32.dex */
public class StringScanResultVectorMap extends AbstractMap<String, ScanResultVector> {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public static class Iterator {
        public transient boolean swigCMemOwn;
        public transient long swigCPtr;

        public void finalize() {
            delete();
        }

        public String getKey() {
            return ILAMaterialSDKJNI.StringScanResultVectorMap_Iterator_getKey(this.swigCPtr, this);
        }

        public Iterator getNextUnchecked() {
            return new Iterator(ILAMaterialSDKJNI.StringScanResultVectorMap_Iterator_getNextUnchecked(this.swigCPtr, this), true);
        }

        public ScanResultVector getValue() {
            return new ScanResultVector(ILAMaterialSDKJNI.StringScanResultVectorMap_Iterator_getValue(this.swigCPtr, this), true);
        }

        public synchronized void delete() {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    ILAMaterialSDKJNI.delete_StringScanResultVectorMap_Iterator(j);
                }
                this.swigCPtr = 0L;
            }
        }

        public static long getCPtr(Iterator iterator) {
            if (iterator == null) {
                return 0L;
            }
            return iterator.swigCPtr;
        }

        public boolean isNot(Iterator iterator) {
            return ILAMaterialSDKJNI.StringScanResultVectorMap_Iterator_isNot(this.swigCPtr, this, getCPtr(iterator), iterator);
        }

        public void setValue(ScanResultVector scanResultVector) {
            ILAMaterialSDKJNI.StringScanResultVectorMap_Iterator_setValue(this.swigCPtr, this, ScanResultVector.getCPtr(scanResultVector), scanResultVector);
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
        return ILAMaterialSDKJNI.StringScanResultVectorMap_sizeImpl(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        ILAMaterialSDKJNI.StringScanResultVectorMap_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.StringScanResultVectorMap_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return sizeImpl();
    }

    public StringScanResultVectorMap() {
        this(ILAMaterialSDKJNI.new_StringScanResultVectorMap__SWIG_0(), true);
    }

    private Iterator begin() {
        return new Iterator(ILAMaterialSDKJNI.StringScanResultVectorMap_begin(this.swigCPtr, this), true);
    }

    private Iterator end() {
        return new Iterator(ILAMaterialSDKJNI.StringScanResultVectorMap_end(this.swigCPtr, this), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_StringScanResultVectorMap(j);
            }
            this.swigCPtr = 0L;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.ilasdk.jni.StringScanResultVectorMap$1, java.lang.Object] */
    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<String, ScanResultVector>> entrySet() {
        HashSet hashSet = new HashSet();
        Iterator iteratorEnd = end();
        for (Iterator iteratorBegin = begin(); iteratorBegin.isNot(iteratorEnd); iteratorBegin = iteratorBegin.getNextUnchecked()) {
            ?? r0 = new Map.Entry<String, ScanResultVector>() { // from class: com.bytedance.ilasdk.jni.StringScanResultVectorMap.1
                public Iterator iterator;

                @Override // java.util.Map.Entry
                public String getKey() {
                    return this.iterator.getKey();
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.Map.Entry
                public ScanResultVector getValue() {
                    return this.iterator.getValue();
                }

                public Map.Entry<String, ScanResultVector> init(Iterator iterator) {
                    this.iterator = iterator;
                    return this;
                }

                @Override // java.util.Map.Entry
                public ScanResultVector setValue(ScanResultVector scanResultVector) {
                    ScanResultVector value = this.iterator.getValue();
                    this.iterator.setValue(scanResultVector);
                    return value;
                }
            };
            r0.init(iteratorBegin);
            hashSet.add(r0);
        }
        return hashSet;
    }

    private boolean containsImpl(String str) {
        return ILAMaterialSDKJNI.StringScanResultVectorMap_containsImpl(this.swigCPtr, this, str);
    }

    public static long getCPtr(StringScanResultVectorMap stringScanResultVectorMap) {
        if (stringScanResultVectorMap == null) {
            return 0L;
        }
        return stringScanResultVectorMap.swigCPtr;
    }

    private Iterator find(String str) {
        return new Iterator(ILAMaterialSDKJNI.StringScanResultVectorMap_find(this.swigCPtr, this, str), true);
    }

    private void removeUnchecked(Iterator iterator) {
        ILAMaterialSDKJNI.StringScanResultVectorMap_removeUnchecked(this.swigCPtr, this, Iterator.getCPtr(iterator), iterator);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsImpl((String) obj);
    }

    public StringScanResultVectorMap(StringScanResultVectorMap stringScanResultVectorMap) {
        this(ILAMaterialSDKJNI.new_StringScanResultVectorMap__SWIG_1(getCPtr(stringScanResultVectorMap), stringScanResultVectorMap), true);
    }

    public static long swigRelease(StringScanResultVectorMap stringScanResultVectorMap) {
        if (stringScanResultVectorMap != null) {
            if (stringScanResultVectorMap.swigCMemOwn) {
                long j = stringScanResultVectorMap.swigCPtr;
                stringScanResultVectorMap.swigCMemOwn = false;
                stringScanResultVectorMap.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public ScanResultVector get(Object obj) {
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
    public ScanResultVector remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        Iterator iteratorFind = find((String) obj);
        if (!iteratorFind.isNot(end())) {
            return null;
        }
        ScanResultVector value = iteratorFind.getValue();
        removeUnchecked(iteratorFind);
        return value;
    }

    public StringScanResultVectorMap(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void putUnchecked(String str, ScanResultVector scanResultVector) {
        ILAMaterialSDKJNI.StringScanResultVectorMap_putUnchecked(this.swigCPtr, this, str, ScanResultVector.getCPtr(scanResultVector), scanResultVector);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public ScanResultVector put(String str, ScanResultVector scanResultVector) {
        Iterator iteratorFind = find(str);
        if (iteratorFind.isNot(end())) {
            ScanResultVector value = iteratorFind.getValue();
            iteratorFind.setValue(scanResultVector);
            return value;
        }
        putUnchecked(str, scanResultVector);
        return null;
    }
}
