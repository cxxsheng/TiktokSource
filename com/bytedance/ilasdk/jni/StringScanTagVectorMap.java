package com.bytedance.ilasdk.jni;

import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes32.dex */
public class StringScanTagVectorMap extends AbstractMap<String, TagVector> {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public static class Iterator {
        public transient boolean swigCMemOwn;
        public transient long swigCPtr;

        public void finalize() {
            delete();
        }

        public String getKey() {
            return ILAMaterialSDKJNI.StringScanTagVectorMap_Iterator_getKey(this.swigCPtr, this);
        }

        public Iterator getNextUnchecked() {
            return new Iterator(ILAMaterialSDKJNI.StringScanTagVectorMap_Iterator_getNextUnchecked(this.swigCPtr, this), true);
        }

        public TagVector getValue() {
            return new TagVector(ILAMaterialSDKJNI.StringScanTagVectorMap_Iterator_getValue(this.swigCPtr, this), true);
        }

        public synchronized void delete() {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    ILAMaterialSDKJNI.delete_StringScanTagVectorMap_Iterator(j);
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
            return ILAMaterialSDKJNI.StringScanTagVectorMap_Iterator_isNot(this.swigCPtr, this, getCPtr(iterator), iterator);
        }

        public void setValue(TagVector tagVector) {
            ILAMaterialSDKJNI.StringScanTagVectorMap_Iterator_setValue(this.swigCPtr, this, TagVector.getCPtr(tagVector), tagVector);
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
        return ILAMaterialSDKJNI.StringScanTagVectorMap_sizeImpl(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        ILAMaterialSDKJNI.StringScanTagVectorMap_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.StringScanTagVectorMap_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return sizeImpl();
    }

    public StringScanTagVectorMap() {
        this(ILAMaterialSDKJNI.new_StringScanTagVectorMap__SWIG_0(), true);
    }

    private Iterator begin() {
        return new Iterator(ILAMaterialSDKJNI.StringScanTagVectorMap_begin(this.swigCPtr, this), true);
    }

    private Iterator end() {
        return new Iterator(ILAMaterialSDKJNI.StringScanTagVectorMap_end(this.swigCPtr, this), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_StringScanTagVectorMap(j);
            }
            this.swigCPtr = 0L;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.ilasdk.jni.StringScanTagVectorMap$1, java.lang.Object] */
    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<String, TagVector>> entrySet() {
        HashSet hashSet = new HashSet();
        Iterator iteratorEnd = end();
        for (Iterator iteratorBegin = begin(); iteratorBegin.isNot(iteratorEnd); iteratorBegin = iteratorBegin.getNextUnchecked()) {
            ?? r0 = new Map.Entry<String, TagVector>() { // from class: com.bytedance.ilasdk.jni.StringScanTagVectorMap.1
                public Iterator iterator;

                @Override // java.util.Map.Entry
                public String getKey() {
                    return this.iterator.getKey();
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.Map.Entry
                public TagVector getValue() {
                    return this.iterator.getValue();
                }

                public Map.Entry<String, TagVector> init(Iterator iterator) {
                    this.iterator = iterator;
                    return this;
                }

                @Override // java.util.Map.Entry
                public TagVector setValue(TagVector tagVector) {
                    TagVector value = this.iterator.getValue();
                    this.iterator.setValue(tagVector);
                    return value;
                }
            };
            r0.init(iteratorBegin);
            hashSet.add(r0);
        }
        return hashSet;
    }

    private boolean containsImpl(String str) {
        return ILAMaterialSDKJNI.StringScanTagVectorMap_containsImpl(this.swigCPtr, this, str);
    }

    public static long getCPtr(StringScanTagVectorMap stringScanTagVectorMap) {
        if (stringScanTagVectorMap == null) {
            return 0L;
        }
        return stringScanTagVectorMap.swigCPtr;
    }

    private Iterator find(String str) {
        return new Iterator(ILAMaterialSDKJNI.StringScanTagVectorMap_find(this.swigCPtr, this, str), true);
    }

    private void removeUnchecked(Iterator iterator) {
        ILAMaterialSDKJNI.StringScanTagVectorMap_removeUnchecked(this.swigCPtr, this, Iterator.getCPtr(iterator), iterator);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsImpl((String) obj);
    }

    public StringScanTagVectorMap(StringScanTagVectorMap stringScanTagVectorMap) {
        this(ILAMaterialSDKJNI.new_StringScanTagVectorMap__SWIG_1(getCPtr(stringScanTagVectorMap), stringScanTagVectorMap), true);
    }

    public static long swigRelease(StringScanTagVectorMap stringScanTagVectorMap) {
        if (stringScanTagVectorMap != null) {
            if (stringScanTagVectorMap.swigCMemOwn) {
                long j = stringScanTagVectorMap.swigCPtr;
                stringScanTagVectorMap.swigCMemOwn = false;
                stringScanTagVectorMap.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public TagVector get(Object obj) {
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
    public TagVector remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        Iterator iteratorFind = find((String) obj);
        if (!iteratorFind.isNot(end())) {
            return null;
        }
        TagVector value = iteratorFind.getValue();
        removeUnchecked(iteratorFind);
        return value;
    }

    public StringScanTagVectorMap(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void putUnchecked(String str, TagVector tagVector) {
        ILAMaterialSDKJNI.StringScanTagVectorMap_putUnchecked(this.swigCPtr, this, str, TagVector.getCPtr(tagVector), tagVector);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public TagVector put(String str, TagVector tagVector) {
        Iterator iteratorFind = find(str);
        if (iteratorFind.isNot(end())) {
            TagVector value = iteratorFind.getValue();
            iteratorFind.setValue(tagVector);
            return value;
        }
        putUnchecked(str, tagVector);
        return null;
    }
}
