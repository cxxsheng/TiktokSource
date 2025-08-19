package com.bytedance.ilasdk.jni;

import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes32.dex */
public class IntVectorStringMap extends AbstractMap<Integer, StringVector> {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public static class Iterator {
        public transient boolean swigCMemOwn;
        public transient long swigCPtr;

        public void finalize() {
            delete();
        }

        public int getKey() {
            return ILAMaterialSDKJNI.IntVectorStringMap_Iterator_getKey(this.swigCPtr, this);
        }

        public Iterator getNextUnchecked() {
            return new Iterator(ILAMaterialSDKJNI.IntVectorStringMap_Iterator_getNextUnchecked(this.swigCPtr, this), true);
        }

        public StringVector getValue() {
            return new StringVector(ILAMaterialSDKJNI.IntVectorStringMap_Iterator_getValue(this.swigCPtr, this), true);
        }

        public synchronized void delete() {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    ILAMaterialSDKJNI.delete_IntVectorStringMap_Iterator(j);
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
            return ILAMaterialSDKJNI.IntVectorStringMap_Iterator_isNot(this.swigCPtr, this, getCPtr(iterator), iterator);
        }

        public void setValue(StringVector stringVector) {
            ILAMaterialSDKJNI.IntVectorStringMap_Iterator_setValue(this.swigCPtr, this, StringVector.getCPtr(stringVector), stringVector);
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
        return ILAMaterialSDKJNI.IntVectorStringMap_sizeImpl(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        ILAMaterialSDKJNI.IntVectorStringMap_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return ILAMaterialSDKJNI.IntVectorStringMap_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return sizeImpl();
    }

    public IntVectorStringMap() {
        this(ILAMaterialSDKJNI.new_IntVectorStringMap__SWIG_0(), true);
    }

    private Iterator begin() {
        return new Iterator(ILAMaterialSDKJNI.IntVectorStringMap_begin(this.swigCPtr, this), true);
    }

    private Iterator end() {
        return new Iterator(ILAMaterialSDKJNI.IntVectorStringMap_end(this.swigCPtr, this), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_IntVectorStringMap(j);
            }
            this.swigCPtr = 0L;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.ilasdk.jni.IntVectorStringMap$1, java.lang.Object] */
    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<Integer, StringVector>> entrySet() {
        HashSet hashSet = new HashSet();
        Iterator iteratorEnd = end();
        for (Iterator iteratorBegin = begin(); iteratorBegin.isNot(iteratorEnd); iteratorBegin = iteratorBegin.getNextUnchecked()) {
            ?? r0 = new Map.Entry<Integer, StringVector>() { // from class: com.bytedance.ilasdk.jni.IntVectorStringMap.1
                public Iterator iterator;

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.Map.Entry
                public StringVector getValue() {
                    return this.iterator.getValue();
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.Map.Entry
                public Integer getKey() {
                    return Integer.valueOf(this.iterator.getKey());
                }

                public Map.Entry<Integer, StringVector> init(Iterator iterator) {
                    this.iterator = iterator;
                    return this;
                }

                @Override // java.util.Map.Entry
                public StringVector setValue(StringVector stringVector) {
                    StringVector value = this.iterator.getValue();
                    this.iterator.setValue(stringVector);
                    return value;
                }
            };
            r0.init(iteratorBegin);
            hashSet.add(r0);
        }
        return hashSet;
    }

    private boolean containsImpl(int i) {
        return ILAMaterialSDKJNI.IntVectorStringMap_containsImpl(this.swigCPtr, this, i);
    }

    public static long getCPtr(IntVectorStringMap intVectorStringMap) {
        if (intVectorStringMap == null) {
            return 0L;
        }
        return intVectorStringMap.swigCPtr;
    }

    private Iterator find(int i) {
        return new Iterator(ILAMaterialSDKJNI.IntVectorStringMap_find(this.swigCPtr, this, i), true);
    }

    private void removeUnchecked(Iterator iterator) {
        ILAMaterialSDKJNI.IntVectorStringMap_removeUnchecked(this.swigCPtr, this, Iterator.getCPtr(iterator), iterator);
    }

    public IntVectorStringMap(IntVectorStringMap intVectorStringMap) {
        this(ILAMaterialSDKJNI.new_IntVectorStringMap__SWIG_1(getCPtr(intVectorStringMap), intVectorStringMap), true);
    }

    public static long swigRelease(IntVectorStringMap intVectorStringMap) {
        if (intVectorStringMap != null) {
            if (intVectorStringMap.swigCMemOwn) {
                long j = intVectorStringMap.swigCPtr;
                intVectorStringMap.swigCMemOwn = false;
                intVectorStringMap.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        return containsImpl(((Integer) obj).intValue());
    }

    @Override // java.util.AbstractMap, java.util.Map
    public StringVector get(Object obj) {
        if (!(obj instanceof Integer)) {
            return null;
        }
        Iterator iteratorFind = find(((Integer) obj).intValue());
        if (!iteratorFind.isNot(end())) {
            return null;
        }
        return iteratorFind.getValue();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public StringVector remove(Object obj) {
        if (!(obj instanceof Integer)) {
            return null;
        }
        Iterator iteratorFind = find(((Integer) obj).intValue());
        if (!iteratorFind.isNot(end())) {
            return null;
        }
        StringVector value = iteratorFind.getValue();
        removeUnchecked(iteratorFind);
        return value;
    }

    public IntVectorStringMap(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void putUnchecked(int i, StringVector stringVector) {
        ILAMaterialSDKJNI.IntVectorStringMap_putUnchecked(this.swigCPtr, this, i, StringVector.getCPtr(stringVector), stringVector);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public StringVector put(Integer num, StringVector stringVector) {
        Iterator iteratorFind = find(num.intValue());
        if (iteratorFind.isNot(end())) {
            StringVector value = iteratorFind.getValue();
            iteratorFind.setValue(stringVector);
            return value;
        }
        putUnchecked(num.intValue(), stringVector);
        return null;
    }
}
