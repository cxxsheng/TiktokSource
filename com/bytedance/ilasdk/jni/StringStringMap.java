package com.bytedance.ilasdk.jni;

import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes32.dex */
public class StringStringMap extends AbstractMap<String, String> {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public static class Iterator {
        public transient boolean swigCMemOwn;
        public transient long swigCPtr;

        public void finalize() {
            delete();
        }

        public String getKey() {
            return ILAMaterialSDKJNI.StringStringMap_Iterator_getKey(this.swigCPtr, this);
        }

        public String getValue() {
            return ILAMaterialSDKJNI.StringStringMap_Iterator_getValue(this.swigCPtr, this);
        }

        public Iterator getNextUnchecked() {
            return new Iterator(ILAMaterialSDKJNI.StringStringMap_Iterator_getNextUnchecked(this.swigCPtr, this), true);
        }

        public synchronized void delete() {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    ILAMaterialSDKJNI.delete_StringStringMap_Iterator(j);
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

        public void setValue(String str) {
            ILAMaterialSDKJNI.StringStringMap_Iterator_setValue(this.swigCPtr, this, str);
        }

        public boolean isNot(Iterator iterator) {
            return ILAMaterialSDKJNI.StringStringMap_Iterator_isNot(this.swigCPtr, this, getCPtr(iterator), iterator);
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
        return ILAMaterialSDKJNI.StringStringMap_sizeImpl(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        ILAMaterialSDKJNI.StringStringMap_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.StringStringMap_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return sizeImpl();
    }

    public StringStringMap() {
        this(ILAMaterialSDKJNI.new_StringStringMap__SWIG_0(), true);
    }

    private Iterator begin() {
        return new Iterator(ILAMaterialSDKJNI.StringStringMap_begin(this.swigCPtr, this), true);
    }

    private Iterator end() {
        return new Iterator(ILAMaterialSDKJNI.StringStringMap_end(this.swigCPtr, this), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_StringStringMap(j);
            }
            this.swigCPtr = 0L;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.ilasdk.jni.StringStringMap$1, java.lang.Object] */
    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<String, String>> entrySet() {
        HashSet hashSet = new HashSet();
        Iterator iteratorEnd = end();
        for (Iterator iteratorBegin = begin(); iteratorBegin.isNot(iteratorEnd); iteratorBegin = iteratorBegin.getNextUnchecked()) {
            ?? r0 = new Map.Entry<String, String>() { // from class: com.bytedance.ilasdk.jni.StringStringMap.1
                public Iterator iterator;

                @Override // java.util.Map.Entry
                public String getKey() {
                    return this.iterator.getKey();
                }

                @Override // java.util.Map.Entry
                public String getValue() {
                    return this.iterator.getValue();
                }

                public Map.Entry<String, String> init(Iterator iterator) {
                    this.iterator = iterator;
                    return this;
                }

                @Override // java.util.Map.Entry
                public String setValue(String str) {
                    String value = this.iterator.getValue();
                    this.iterator.setValue(str);
                    return value;
                }
            };
            r0.init(iteratorBegin);
            hashSet.add(r0);
        }
        return hashSet;
    }

    private boolean containsImpl(String str) {
        return ILAMaterialSDKJNI.StringStringMap_containsImpl(this.swigCPtr, this, str);
    }

    public static long getCPtr(StringStringMap stringStringMap) {
        if (stringStringMap == null) {
            return 0L;
        }
        return stringStringMap.swigCPtr;
    }

    private Iterator find(String str) {
        return new Iterator(ILAMaterialSDKJNI.StringStringMap_find(this.swigCPtr, this, str), true);
    }

    private void removeUnchecked(Iterator iterator) {
        ILAMaterialSDKJNI.StringStringMap_removeUnchecked(this.swigCPtr, this, Iterator.getCPtr(iterator), iterator);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsImpl((String) obj);
    }

    public StringStringMap(StringStringMap stringStringMap) {
        this(ILAMaterialSDKJNI.new_StringStringMap__SWIG_1(getCPtr(stringStringMap), stringStringMap), true);
    }

    public static long swigRelease(StringStringMap stringStringMap) {
        if (stringStringMap != null) {
            if (stringStringMap.swigCMemOwn) {
                long j = stringStringMap.swigCPtr;
                stringStringMap.swigCMemOwn = false;
                stringStringMap.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public String get(Object obj) {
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
    public String remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        Iterator iteratorFind = find((String) obj);
        if (!iteratorFind.isNot(end())) {
            return null;
        }
        String value = iteratorFind.getValue();
        removeUnchecked(iteratorFind);
        return value;
    }

    public StringStringMap(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void putUnchecked(String str, String str2) {
        ILAMaterialSDKJNI.StringStringMap_putUnchecked(this.swigCPtr, this, str, str2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public String put(String str, String str2) {
        Iterator iteratorFind = find(str);
        if (iteratorFind.isNot(end())) {
            String value = iteratorFind.getValue();
            iteratorFind.setValue(str2);
            return value;
        }
        putUnchecked(str, str2);
        return null;
    }
}
