package com.ss.ugc.android.davinciresource.jni;

import X.C2318621Fib;
import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes47.dex */
public class MapStringDouble extends AbstractMap<String, Double> {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public static class Iterator {
        public transient boolean swigCMemOwn;
        public transient long swigCPtr;

        public void finalize() {
            delete();
        }

        public String getKey() {
            return CKResourceJniJNI.MapStringDouble_Iterator_getKey(this.swigCPtr, this);
        }

        public double getValue() {
            return CKResourceJniJNI.MapStringDouble_Iterator_getValue(this.swigCPtr, this);
        }

        public Iterator getNextUnchecked() {
            return new Iterator(CKResourceJniJNI.MapStringDouble_Iterator_getNextUnchecked(this.swigCPtr, this), true);
        }

        public synchronized void delete() {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    CKResourceJniJNI.delete_MapStringDouble_Iterator(j);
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

        public void setValue(double d) {
            CKResourceJniJNI.MapStringDouble_Iterator_setValue(this.swigCPtr, this, d);
        }

        public boolean isNot(Iterator iterator) {
            return CKResourceJniJNI.MapStringDouble_Iterator_isNot(this.swigCPtr, this, getCPtr(iterator), iterator);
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
        return CKResourceJniJNI.MapStringDouble_sizeImpl(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        CKResourceJniJNI.MapStringDouble_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return CKResourceJniJNI.MapStringDouble_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return sizeImpl();
    }

    public MapStringDouble() {
        this(CKResourceJniJNI.new_MapStringDouble__SWIG_0(), true);
    }

    private Iterator begin() {
        return new Iterator(CKResourceJniJNI.MapStringDouble_begin(this.swigCPtr, this), true);
    }

    private Iterator end() {
        return new Iterator(CKResourceJniJNI.MapStringDouble_end(this.swigCPtr, this), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                CKResourceJniJNI.delete_MapStringDouble(j);
            }
            this.swigCPtr = 0L;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<String, Double>> entrySet() {
        HashSet hashSet = new HashSet();
        Iterator iteratorEnd = end();
        for (Iterator iteratorBegin = begin(); iteratorBegin.isNot(iteratorEnd); iteratorBegin = iteratorBegin.getNextUnchecked()) {
            C2318621Fib c2318621Fib = new C2318621Fib(this);
            c2318621Fib.a = iteratorBegin;
            hashSet.add(c2318621Fib);
        }
        return hashSet;
    }

    private boolean containsImpl(String str) {
        return CKResourceJniJNI.MapStringDouble_containsImpl(this.swigCPtr, this, str);
    }

    public static long getCPtr(MapStringDouble mapStringDouble) {
        if (mapStringDouble == null) {
            return 0L;
        }
        return mapStringDouble.swigCPtr;
    }

    private Iterator find(String str) {
        return new Iterator(CKResourceJniJNI.MapStringDouble_find(this.swigCPtr, this, str), true);
    }

    private void removeUnchecked(Iterator iterator) {
        CKResourceJniJNI.MapStringDouble_removeUnchecked(this.swigCPtr, this, Iterator.getCPtr(iterator), iterator);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsImpl((String) obj);
    }

    public MapStringDouble(MapStringDouble mapStringDouble) {
        this(CKResourceJniJNI.new_MapStringDouble__SWIG_1(getCPtr(mapStringDouble), mapStringDouble), true);
    }

    public static long swigRelease(MapStringDouble mapStringDouble) {
        if (mapStringDouble != null) {
            if (mapStringDouble.swigCMemOwn) {
                long j = mapStringDouble.swigCPtr;
                mapStringDouble.swigCMemOwn = false;
                mapStringDouble.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Double get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        Iterator iteratorFind = find((String) obj);
        if (!iteratorFind.isNot(end())) {
            return null;
        }
        return Double.valueOf(iteratorFind.getValue());
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Double remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        Iterator iteratorFind = find((String) obj);
        if (!iteratorFind.isNot(end())) {
            return null;
        }
        Double dValueOf = Double.valueOf(iteratorFind.getValue());
        removeUnchecked(iteratorFind);
        return dValueOf;
    }

    public MapStringDouble(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void putUnchecked(String str, double d) {
        CKResourceJniJNI.MapStringDouble_putUnchecked(this.swigCPtr, this, str, d);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Double put(String str, Double d) {
        Iterator iteratorFind = find(str);
        if (iteratorFind.isNot(end())) {
            Double dValueOf = Double.valueOf(iteratorFind.getValue());
            iteratorFind.setValue(d.doubleValue());
            return dValueOf;
        }
        putUnchecked(str, d.doubleValue());
        return null;
    }
}
