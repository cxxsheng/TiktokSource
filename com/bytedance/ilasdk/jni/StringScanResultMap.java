package com.bytedance.ilasdk.jni;

import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes32.dex */
public class StringScanResultMap extends AbstractMap<String, ScanResult> {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public static class Iterator {
        public transient boolean swigCMemOwn;
        public transient long swigCPtr;

        public void finalize() {
            delete();
        }

        public String getKey() {
            return ILAMaterialSDKJNI.StringScanResultMap_Iterator_getKey(this.swigCPtr, this);
        }

        public Iterator getNextUnchecked() {
            return new Iterator(ILAMaterialSDKJNI.StringScanResultMap_Iterator_getNextUnchecked(this.swigCPtr, this), true);
        }

        public synchronized void delete() {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    ILAMaterialSDKJNI.delete_StringScanResultMap_Iterator(j);
                }
                this.swigCPtr = 0L;
            }
        }

        public ScanResult getValue() {
            long jStringScanResultMap_Iterator_getValue = ILAMaterialSDKJNI.StringScanResultMap_Iterator_getValue(this.swigCPtr, this);
            if (jStringScanResultMap_Iterator_getValue == 0) {
                return null;
            }
            return new ScanResult(jStringScanResultMap_Iterator_getValue, true);
        }

        public static long getCPtr(Iterator iterator) {
            if (iterator == null) {
                return 0L;
            }
            return iterator.swigCPtr;
        }

        public boolean isNot(Iterator iterator) {
            return ILAMaterialSDKJNI.StringScanResultMap_Iterator_isNot(this.swigCPtr, this, getCPtr(iterator), iterator);
        }

        public void setValue(ScanResult scanResult) {
            ILAMaterialSDKJNI.StringScanResultMap_Iterator_setValue(this.swigCPtr, this, ScanResult.getCPtr(scanResult), scanResult);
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
        return ILAMaterialSDKJNI.StringScanResultMap_sizeImpl(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        ILAMaterialSDKJNI.StringScanResultMap_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.StringScanResultMap_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return sizeImpl();
    }

    public StringScanResultMap() {
        this(ILAMaterialSDKJNI.new_StringScanResultMap__SWIG_0(), true);
    }

    private Iterator begin() {
        return new Iterator(ILAMaterialSDKJNI.StringScanResultMap_begin(this.swigCPtr, this), true);
    }

    private Iterator end() {
        return new Iterator(ILAMaterialSDKJNI.StringScanResultMap_end(this.swigCPtr, this), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_StringScanResultMap(j);
            }
            this.swigCPtr = 0L;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.ilasdk.jni.StringScanResultMap$1, java.lang.Object] */
    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<String, ScanResult>> entrySet() {
        HashSet hashSet = new HashSet();
        Iterator iteratorEnd = end();
        for (Iterator iteratorBegin = begin(); iteratorBegin.isNot(iteratorEnd); iteratorBegin = iteratorBegin.getNextUnchecked()) {
            ?? r0 = new Map.Entry<String, ScanResult>() { // from class: com.bytedance.ilasdk.jni.StringScanResultMap.1
                public Iterator iterator;

                @Override // java.util.Map.Entry
                public String getKey() {
                    return this.iterator.getKey();
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.Map.Entry
                public ScanResult getValue() {
                    return this.iterator.getValue();
                }

                public Map.Entry<String, ScanResult> init(Iterator iterator) {
                    this.iterator = iterator;
                    return this;
                }

                @Override // java.util.Map.Entry
                public ScanResult setValue(ScanResult scanResult) {
                    ScanResult value = this.iterator.getValue();
                    this.iterator.setValue(scanResult);
                    return value;
                }
            };
            r0.init(iteratorBegin);
            hashSet.add(r0);
        }
        return hashSet;
    }

    private boolean containsImpl(String str) {
        return ILAMaterialSDKJNI.StringScanResultMap_containsImpl(this.swigCPtr, this, str);
    }

    public static long getCPtr(StringScanResultMap stringScanResultMap) {
        if (stringScanResultMap == null) {
            return 0L;
        }
        return stringScanResultMap.swigCPtr;
    }

    private Iterator find(String str) {
        return new Iterator(ILAMaterialSDKJNI.StringScanResultMap_find(this.swigCPtr, this, str), true);
    }

    private void removeUnchecked(Iterator iterator) {
        ILAMaterialSDKJNI.StringScanResultMap_removeUnchecked(this.swigCPtr, this, Iterator.getCPtr(iterator), iterator);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsImpl((String) obj);
    }

    public StringScanResultMap(StringScanResultMap stringScanResultMap) {
        this(ILAMaterialSDKJNI.new_StringScanResultMap__SWIG_1(getCPtr(stringScanResultMap), stringScanResultMap), true);
    }

    public static long swigRelease(StringScanResultMap stringScanResultMap) {
        if (stringScanResultMap != null) {
            if (stringScanResultMap.swigCMemOwn) {
                long j = stringScanResultMap.swigCPtr;
                stringScanResultMap.swigCMemOwn = false;
                stringScanResultMap.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public ScanResult get(Object obj) {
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
    public ScanResult remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        Iterator iteratorFind = find((String) obj);
        if (!iteratorFind.isNot(end())) {
            return null;
        }
        ScanResult value = iteratorFind.getValue();
        removeUnchecked(iteratorFind);
        return value;
    }

    public StringScanResultMap(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void putUnchecked(String str, ScanResult scanResult) {
        ILAMaterialSDKJNI.StringScanResultMap_putUnchecked(this.swigCPtr, this, str, ScanResult.getCPtr(scanResult), scanResult);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public ScanResult put(String str, ScanResult scanResult) {
        Iterator iteratorFind = find(str);
        if (iteratorFind.isNot(end())) {
            ScanResult value = iteratorFind.getValue();
            iteratorFind.setValue(scanResult);
            return value;
        }
        putUnchecked(str, scanResult);
        return null;
    }
}
