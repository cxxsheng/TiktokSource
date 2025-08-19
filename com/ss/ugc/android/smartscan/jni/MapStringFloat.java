package com.ss.ugc.android.smartscan.jni;

import X.C2387731ISi;
import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes49.dex */
public class MapStringFloat extends AbstractMap<String, Float> {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public static class Iterator {
        public transient boolean swigCMemOwn;
        public transient long swigCPtr;

        public void finalize() {
            delete();
        }

        public String getKey() {
            return SmartScanJNI.MapStringFloat_Iterator_getKey(this.swigCPtr, this);
        }

        public float getValue() {
            return SmartScanJNI.MapStringFloat_Iterator_getValue(this.swigCPtr, this);
        }

        public Iterator getNextUnchecked() {
            return new Iterator(SmartScanJNI.MapStringFloat_Iterator_getNextUnchecked(this.swigCPtr, this), true);
        }

        public synchronized void delete() {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    SmartScanJNI.delete_MapStringFloat_Iterator(j);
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

        public void setValue(float f) {
            SmartScanJNI.MapStringFloat_Iterator_setValue(this.swigCPtr, this, f);
        }

        public boolean isNot(Iterator iterator) {
            return SmartScanJNI.MapStringFloat_Iterator_isNot(this.swigCPtr, this, getCPtr(iterator), iterator);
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
        return SmartScanJNI.MapStringFloat_sizeImpl(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        SmartScanJNI.MapStringFloat_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return SmartScanJNI.MapStringFloat_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return sizeImpl();
    }

    private Iterator begin() {
        return new Iterator(SmartScanJNI.MapStringFloat_begin(this.swigCPtr, this), true);
    }

    private Iterator end() {
        return new Iterator(SmartScanJNI.MapStringFloat_end(this.swigCPtr, this), true);
    }

    public MapStringFloat() {
        this(SmartScanJNI.new_MapStringFloat__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_MapStringFloat(j);
            }
            this.swigCPtr = 0L;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<String, Float>> entrySet() {
        HashSet hashSet = new HashSet();
        Iterator iteratorEnd = end();
        for (Iterator iteratorBegin = begin(); iteratorBegin.isNot(iteratorEnd); iteratorBegin = iteratorBegin.getNextUnchecked()) {
            C2387731ISi c2387731ISi = new C2387731ISi(this);
            c2387731ISi.a = iteratorBegin;
            hashSet.add(c2387731ISi);
        }
        return hashSet;
    }

    private boolean containsImpl(String str) {
        return SmartScanJNI.MapStringFloat_containsImpl(this.swigCPtr, this, str);
    }

    public static long getCPtr(MapStringFloat mapStringFloat) {
        if (mapStringFloat == null) {
            return 0L;
        }
        return mapStringFloat.swigCPtr;
    }

    public MapStringFloat(MapStringFloat mapStringFloat) {
        this(SmartScanJNI.new_MapStringFloat__SWIG_1(getCPtr(mapStringFloat), mapStringFloat), true);
    }

    private Iterator find(String str) {
        return new Iterator(SmartScanJNI.MapStringFloat_find(this.swigCPtr, this, str), true);
    }

    private void removeUnchecked(Iterator iterator) {
        SmartScanJNI.MapStringFloat_removeUnchecked(this.swigCPtr, this, Iterator.getCPtr(iterator), iterator);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsImpl((String) obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Float get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        Iterator iteratorFind = find((String) obj);
        if (!iteratorFind.isNot(end())) {
            return null;
        }
        return Float.valueOf(iteratorFind.getValue());
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Float remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        Iterator iteratorFind = find((String) obj);
        if (!iteratorFind.isNot(end())) {
            return null;
        }
        Float fValueOf = Float.valueOf(iteratorFind.getValue());
        removeUnchecked(iteratorFind);
        return fValueOf;
    }

    public MapStringFloat(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void putUnchecked(String str, float f) {
        SmartScanJNI.MapStringFloat_putUnchecked(this.swigCPtr, this, str, f);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Float put(String str, Float f) {
        Iterator iteratorFind = find(str);
        if (iteratorFind.isNot(end())) {
            Float fValueOf = Float.valueOf(iteratorFind.getValue());
            iteratorFind.setValue(f.floatValue());
            return fValueOf;
        }
        putUnchecked(str, f.floatValue());
        return null;
    }
}
