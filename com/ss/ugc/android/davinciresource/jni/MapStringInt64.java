package com.ss.ugc.android.davinciresource.jni;

import X.C2318631Fic;
import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes47.dex */
public class MapStringInt64 extends AbstractMap<String, Long> {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public static class Iterator {
        public transient boolean swigCMemOwn;
        public transient long swigCPtr;

        public void finalize() {
            delete();
        }

        public String getKey() {
            return CKResourceJniJNI.MapStringInt64_Iterator_getKey(this.swigCPtr, this);
        }

        public long getValue() {
            return CKResourceJniJNI.MapStringInt64_Iterator_getValue(this.swigCPtr, this);
        }

        public Iterator getNextUnchecked() {
            return new Iterator(CKResourceJniJNI.MapStringInt64_Iterator_getNextUnchecked(this.swigCPtr, this), true);
        }

        public synchronized void delete() {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    CKResourceJniJNI.delete_MapStringInt64_Iterator(j);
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

        public void setValue(long j) {
            CKResourceJniJNI.MapStringInt64_Iterator_setValue(this.swigCPtr, this, j);
        }

        public boolean isNot(Iterator iterator) {
            return CKResourceJniJNI.MapStringInt64_Iterator_isNot(this.swigCPtr, this, getCPtr(iterator), iterator);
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
        return CKResourceJniJNI.MapStringInt64_sizeImpl(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        CKResourceJniJNI.MapStringInt64_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return CKResourceJniJNI.MapStringInt64_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return sizeImpl();
    }

    public MapStringInt64() {
        this(CKResourceJniJNI.new_MapStringInt64__SWIG_0(), true);
    }

    private Iterator begin() {
        return new Iterator(CKResourceJniJNI.MapStringInt64_begin(this.swigCPtr, this), true);
    }

    private Iterator end() {
        return new Iterator(CKResourceJniJNI.MapStringInt64_end(this.swigCPtr, this), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                CKResourceJniJNI.delete_MapStringInt64(j);
            }
            this.swigCPtr = 0L;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<String, Long>> entrySet() {
        HashSet hashSet = new HashSet();
        Iterator iteratorEnd = end();
        for (Iterator iteratorBegin = begin(); iteratorBegin.isNot(iteratorEnd); iteratorBegin = iteratorBegin.getNextUnchecked()) {
            C2318631Fic c2318631Fic = new C2318631Fic(this);
            c2318631Fic.a = iteratorBegin;
            hashSet.add(c2318631Fic);
        }
        return hashSet;
    }

    private boolean containsImpl(String str) {
        return CKResourceJniJNI.MapStringInt64_containsImpl(this.swigCPtr, this, str);
    }

    public static long getCPtr(MapStringInt64 mapStringInt64) {
        if (mapStringInt64 == null) {
            return 0L;
        }
        return mapStringInt64.swigCPtr;
    }

    private Iterator find(String str) {
        return new Iterator(CKResourceJniJNI.MapStringInt64_find(this.swigCPtr, this, str), true);
    }

    private void removeUnchecked(Iterator iterator) {
        CKResourceJniJNI.MapStringInt64_removeUnchecked(this.swigCPtr, this, Iterator.getCPtr(iterator), iterator);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsImpl((String) obj);
    }

    public MapStringInt64(MapStringInt64 mapStringInt64) {
        this(CKResourceJniJNI.new_MapStringInt64__SWIG_1(getCPtr(mapStringInt64), mapStringInt64), true);
    }

    public static long swigRelease(MapStringInt64 mapStringInt64) {
        if (mapStringInt64 != null) {
            if (mapStringInt64.swigCMemOwn) {
                long j = mapStringInt64.swigCPtr;
                mapStringInt64.swigCMemOwn = false;
                mapStringInt64.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Long get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        Iterator iteratorFind = find((String) obj);
        if (!iteratorFind.isNot(end())) {
            return null;
        }
        return Long.valueOf(iteratorFind.getValue());
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Long remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        Iterator iteratorFind = find((String) obj);
        if (!iteratorFind.isNot(end())) {
            return null;
        }
        Long lValueOf = Long.valueOf(iteratorFind.getValue());
        removeUnchecked(iteratorFind);
        return lValueOf;
    }

    public MapStringInt64(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void putUnchecked(String str, long j) {
        CKResourceJniJNI.MapStringInt64_putUnchecked(this.swigCPtr, this, str, j);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Long put(String str, Long l) {
        Iterator iteratorFind = find(str);
        if (iteratorFind.isNot(end())) {
            Long lValueOf = Long.valueOf(iteratorFind.getValue());
            iteratorFind.setValue(l.longValue());
            return lValueOf;
        }
        putUnchecked(str, l.longValue());
        return null;
    }
}
