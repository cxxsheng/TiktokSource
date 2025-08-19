package com.bytedance.ilasdk.jni;

import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes32.dex */
public class StringSearchMatchInfoVectorMap extends AbstractMap<String, SearchMatchInfoVector> {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public static class Iterator {
        public transient boolean swigCMemOwn;
        public transient long swigCPtr;

        public void finalize() {
            delete();
        }

        public String getKey() {
            return ILASDKDouyinJNI.StringSearchMatchInfoVectorMap_Iterator_getKey(this.swigCPtr, this);
        }

        public Iterator getNextUnchecked() {
            return new Iterator(ILASDKDouyinJNI.StringSearchMatchInfoVectorMap_Iterator_getNextUnchecked(this.swigCPtr, this), true);
        }

        public SearchMatchInfoVector getValue() {
            return new SearchMatchInfoVector(ILASDKDouyinJNI.StringSearchMatchInfoVectorMap_Iterator_getValue(this.swigCPtr, this), true);
        }

        public synchronized void delete() {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    ILASDKDouyinJNI.delete_StringSearchMatchInfoVectorMap_Iterator(j);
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
            return ILASDKDouyinJNI.StringSearchMatchInfoVectorMap_Iterator_isNot(this.swigCPtr, this, getCPtr(iterator), iterator);
        }

        public void setValue(SearchMatchInfoVector searchMatchInfoVector) {
            ILASDKDouyinJNI.StringSearchMatchInfoVectorMap_Iterator_setValue(this.swigCPtr, this, SearchMatchInfoVector.getCPtr(searchMatchInfoVector), searchMatchInfoVector);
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
        return ILASDKDouyinJNI.StringSearchMatchInfoVectorMap_sizeImpl(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        ILASDKDouyinJNI.StringSearchMatchInfoVectorMap_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return ILASDKDouyinJNI.StringSearchMatchInfoVectorMap_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return sizeImpl();
    }

    public StringSearchMatchInfoVectorMap() {
        this(ILASDKDouyinJNI.new_StringSearchMatchInfoVectorMap__SWIG_0(), true);
    }

    private Iterator begin() {
        return new Iterator(ILASDKDouyinJNI.StringSearchMatchInfoVectorMap_begin(this.swigCPtr, this), true);
    }

    private Iterator end() {
        return new Iterator(ILASDKDouyinJNI.StringSearchMatchInfoVectorMap_end(this.swigCPtr, this), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_StringSearchMatchInfoVectorMap(j);
            }
            this.swigCPtr = 0L;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.ilasdk.jni.StringSearchMatchInfoVectorMap$1, java.lang.Object] */
    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<String, SearchMatchInfoVector>> entrySet() {
        HashSet hashSet = new HashSet();
        Iterator iteratorEnd = end();
        for (Iterator iteratorBegin = begin(); iteratorBegin.isNot(iteratorEnd); iteratorBegin = iteratorBegin.getNextUnchecked()) {
            ?? r0 = new Map.Entry<String, SearchMatchInfoVector>() { // from class: com.bytedance.ilasdk.jni.StringSearchMatchInfoVectorMap.1
                public Iterator iterator;

                @Override // java.util.Map.Entry
                public String getKey() {
                    return this.iterator.getKey();
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.Map.Entry
                public SearchMatchInfoVector getValue() {
                    return this.iterator.getValue();
                }

                public Map.Entry<String, SearchMatchInfoVector> init(Iterator iterator) {
                    this.iterator = iterator;
                    return this;
                }

                @Override // java.util.Map.Entry
                public SearchMatchInfoVector setValue(SearchMatchInfoVector searchMatchInfoVector) {
                    SearchMatchInfoVector value = this.iterator.getValue();
                    this.iterator.setValue(searchMatchInfoVector);
                    return value;
                }
            };
            r0.init(iteratorBegin);
            hashSet.add(r0);
        }
        return hashSet;
    }

    private boolean containsImpl(String str) {
        return ILASDKDouyinJNI.StringSearchMatchInfoVectorMap_containsImpl(this.swigCPtr, this, str);
    }

    public static long getCPtr(StringSearchMatchInfoVectorMap stringSearchMatchInfoVectorMap) {
        if (stringSearchMatchInfoVectorMap == null) {
            return 0L;
        }
        return stringSearchMatchInfoVectorMap.swigCPtr;
    }

    private Iterator find(String str) {
        return new Iterator(ILASDKDouyinJNI.StringSearchMatchInfoVectorMap_find(this.swigCPtr, this, str), true);
    }

    private void removeUnchecked(Iterator iterator) {
        ILASDKDouyinJNI.StringSearchMatchInfoVectorMap_removeUnchecked(this.swigCPtr, this, Iterator.getCPtr(iterator), iterator);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsImpl((String) obj);
    }

    public StringSearchMatchInfoVectorMap(StringSearchMatchInfoVectorMap stringSearchMatchInfoVectorMap) {
        this(ILASDKDouyinJNI.new_StringSearchMatchInfoVectorMap__SWIG_1(getCPtr(stringSearchMatchInfoVectorMap), stringSearchMatchInfoVectorMap), true);
    }

    public static long swigRelease(StringSearchMatchInfoVectorMap stringSearchMatchInfoVectorMap) {
        if (stringSearchMatchInfoVectorMap != null) {
            if (stringSearchMatchInfoVectorMap.swigCMemOwn) {
                long j = stringSearchMatchInfoVectorMap.swigCPtr;
                stringSearchMatchInfoVectorMap.swigCMemOwn = false;
                stringSearchMatchInfoVectorMap.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public SearchMatchInfoVector get(Object obj) {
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
    public SearchMatchInfoVector remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        Iterator iteratorFind = find((String) obj);
        if (!iteratorFind.isNot(end())) {
            return null;
        }
        SearchMatchInfoVector value = iteratorFind.getValue();
        removeUnchecked(iteratorFind);
        return value;
    }

    public StringSearchMatchInfoVectorMap(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void putUnchecked(String str, SearchMatchInfoVector searchMatchInfoVector) {
        ILASDKDouyinJNI.StringSearchMatchInfoVectorMap_putUnchecked(this.swigCPtr, this, str, SearchMatchInfoVector.getCPtr(searchMatchInfoVector), searchMatchInfoVector);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public SearchMatchInfoVector put(String str, SearchMatchInfoVector searchMatchInfoVector) {
        Iterator iteratorFind = find(str);
        if (iteratorFind.isNot(end())) {
            SearchMatchInfoVector value = iteratorFind.getValue();
            iteratorFind.setValue(searchMatchInfoVector);
            return value;
        }
        putUnchecked(str, searchMatchInfoVector);
        return null;
    }
}
