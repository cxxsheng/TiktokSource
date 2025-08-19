package com.bytedance.ilasdk.jni;

import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes32.dex */
public class StringBooleanMap extends AbstractMap<String, Boolean> {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public static class Iterator {
        public transient boolean swigCMemOwn;
        public transient long swigCPtr;

        public void finalize() {
            delete();
        }

        public String getKey() {
            return ILAMaterialSDKJNI.StringBooleanMap_Iterator_getKey(this.swigCPtr, this);
        }

        public boolean getValue() {
            return ILAMaterialSDKJNI.StringBooleanMap_Iterator_getValue(this.swigCPtr, this);
        }

        public Iterator getNextUnchecked() {
            return new Iterator(ILAMaterialSDKJNI.StringBooleanMap_Iterator_getNextUnchecked(this.swigCPtr, this), true);
        }

        public synchronized void delete() {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    ILAMaterialSDKJNI.delete_StringBooleanMap_Iterator(j);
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

        public void setValue(boolean z) {
            ILAMaterialSDKJNI.StringBooleanMap_Iterator_setValue(this.swigCPtr, this, z);
        }

        public boolean isNot(Iterator iterator) {
            return ILAMaterialSDKJNI.StringBooleanMap_Iterator_isNot(this.swigCPtr, this, getCPtr(iterator), iterator);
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
        return ILAMaterialSDKJNI.StringBooleanMap_sizeImpl(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        ILAMaterialSDKJNI.StringBooleanMap_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.StringBooleanMap_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return sizeImpl();
    }

    public StringBooleanMap() {
        this(ILAMaterialSDKJNI.new_StringBooleanMap__SWIG_0(), true);
    }

    private Iterator begin() {
        return new Iterator(ILAMaterialSDKJNI.StringBooleanMap_begin(this.swigCPtr, this), true);
    }

    private Iterator end() {
        return new Iterator(ILAMaterialSDKJNI.StringBooleanMap_end(this.swigCPtr, this), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_StringBooleanMap(j);
            }
            this.swigCPtr = 0L;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.ilasdk.jni.StringBooleanMap$1, java.lang.Object] */
    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<String, Boolean>> entrySet() {
        HashSet hashSet = new HashSet();
        Iterator iteratorEnd = end();
        for (Iterator iteratorBegin = begin(); iteratorBegin.isNot(iteratorEnd); iteratorBegin = iteratorBegin.getNextUnchecked()) {
            ?? r0 = new Map.Entry<String, Boolean>() { // from class: com.bytedance.ilasdk.jni.StringBooleanMap.1
                public Iterator iterator;

                @Override // java.util.Map.Entry
                public String getKey() {
                    return this.iterator.getKey();
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.Map.Entry
                public Boolean getValue() {
                    return Boolean.valueOf(this.iterator.getValue());
                }

                public Map.Entry<String, Boolean> init(Iterator iterator) {
                    this.iterator = iterator;
                    return this;
                }

                @Override // java.util.Map.Entry
                public Boolean setValue(Boolean bool) {
                    Boolean boolValueOf = Boolean.valueOf(this.iterator.getValue());
                    this.iterator.setValue(bool.booleanValue());
                    return boolValueOf;
                }
            };
            r0.init(iteratorBegin);
            hashSet.add(r0);
        }
        return hashSet;
    }

    private boolean containsImpl(String str) {
        return ILAMaterialSDKJNI.StringBooleanMap_containsImpl(this.swigCPtr, this, str);
    }

    public static long getCPtr(StringBooleanMap stringBooleanMap) {
        if (stringBooleanMap == null) {
            return 0L;
        }
        return stringBooleanMap.swigCPtr;
    }

    private Iterator find(String str) {
        return new Iterator(ILAMaterialSDKJNI.StringBooleanMap_find(this.swigCPtr, this, str), true);
    }

    private void removeUnchecked(Iterator iterator) {
        ILAMaterialSDKJNI.StringBooleanMap_removeUnchecked(this.swigCPtr, this, Iterator.getCPtr(iterator), iterator);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsImpl((String) obj);
    }

    public StringBooleanMap(StringBooleanMap stringBooleanMap) {
        this(ILAMaterialSDKJNI.new_StringBooleanMap__SWIG_1(getCPtr(stringBooleanMap), stringBooleanMap), true);
    }

    public static long swigRelease(StringBooleanMap stringBooleanMap) {
        if (stringBooleanMap != null) {
            if (stringBooleanMap.swigCMemOwn) {
                long j = stringBooleanMap.swigCPtr;
                stringBooleanMap.swigCMemOwn = false;
                stringBooleanMap.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Boolean get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        Iterator iteratorFind = find((String) obj);
        if (!iteratorFind.isNot(end())) {
            return null;
        }
        return Boolean.valueOf(iteratorFind.getValue());
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Boolean remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        Iterator iteratorFind = find((String) obj);
        if (!iteratorFind.isNot(end())) {
            return null;
        }
        Boolean boolValueOf = Boolean.valueOf(iteratorFind.getValue());
        removeUnchecked(iteratorFind);
        return boolValueOf;
    }

    public StringBooleanMap(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void putUnchecked(String str, boolean z) {
        ILAMaterialSDKJNI.StringBooleanMap_putUnchecked(this.swigCPtr, this, str, z);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Boolean put(String str, Boolean bool) {
        Iterator iteratorFind = find(str);
        if (iteratorFind.isNot(end())) {
            Boolean boolValueOf = Boolean.valueOf(iteratorFind.getValue());
            iteratorFind.setValue(bool.booleanValue());
            return boolValueOf;
        }
        putUnchecked(str, bool.booleanValue());
        return null;
    }
}
