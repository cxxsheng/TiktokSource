package com.ss.ugc.android.davinciresource.jni;

import X.C2318641Fid;
import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes47.dex */
public class MapStringBool extends AbstractMap<String, Boolean> {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public static class Iterator {
        public transient boolean swigCMemOwn;
        public transient long swigCPtr;

        public void finalize() {
            delete();
        }

        public String getKey() {
            return CKResourceJniJNI.MapStringBool_Iterator_getKey(this.swigCPtr, this);
        }

        public boolean getValue() {
            return CKResourceJniJNI.MapStringBool_Iterator_getValue(this.swigCPtr, this);
        }

        public Iterator getNextUnchecked() {
            return new Iterator(CKResourceJniJNI.MapStringBool_Iterator_getNextUnchecked(this.swigCPtr, this), true);
        }

        public synchronized void delete() {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    CKResourceJniJNI.delete_MapStringBool_Iterator(j);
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
            CKResourceJniJNI.MapStringBool_Iterator_setValue(this.swigCPtr, this, z);
        }

        public boolean isNot(Iterator iterator) {
            return CKResourceJniJNI.MapStringBool_Iterator_isNot(this.swigCPtr, this, getCPtr(iterator), iterator);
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
        return CKResourceJniJNI.MapStringBool_sizeImpl(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        CKResourceJniJNI.MapStringBool_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return CKResourceJniJNI.MapStringBool_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return sizeImpl();
    }

    public MapStringBool() {
        this(CKResourceJniJNI.new_MapStringBool__SWIG_0(), true);
    }

    private Iterator begin() {
        return new Iterator(CKResourceJniJNI.MapStringBool_begin(this.swigCPtr, this), true);
    }

    private Iterator end() {
        return new Iterator(CKResourceJniJNI.MapStringBool_end(this.swigCPtr, this), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                CKResourceJniJNI.delete_MapStringBool(j);
            }
            this.swigCPtr = 0L;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<String, Boolean>> entrySet() {
        HashSet hashSet = new HashSet();
        Iterator iteratorEnd = end();
        for (Iterator iteratorBegin = begin(); iteratorBegin.isNot(iteratorEnd); iteratorBegin = iteratorBegin.getNextUnchecked()) {
            C2318641Fid c2318641Fid = new C2318641Fid(this);
            c2318641Fid.a = iteratorBegin;
            hashSet.add(c2318641Fid);
        }
        return hashSet;
    }

    private boolean containsImpl(String str) {
        return CKResourceJniJNI.MapStringBool_containsImpl(this.swigCPtr, this, str);
    }

    public static long getCPtr(MapStringBool mapStringBool) {
        if (mapStringBool == null) {
            return 0L;
        }
        return mapStringBool.swigCPtr;
    }

    private Iterator find(String str) {
        return new Iterator(CKResourceJniJNI.MapStringBool_find(this.swigCPtr, this, str), true);
    }

    private void removeUnchecked(Iterator iterator) {
        CKResourceJniJNI.MapStringBool_removeUnchecked(this.swigCPtr, this, Iterator.getCPtr(iterator), iterator);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsImpl((String) obj);
    }

    public MapStringBool(MapStringBool mapStringBool) {
        this(CKResourceJniJNI.new_MapStringBool__SWIG_1(getCPtr(mapStringBool), mapStringBool), true);
    }

    public static long swigRelease(MapStringBool mapStringBool) {
        if (mapStringBool != null) {
            if (mapStringBool.swigCMemOwn) {
                long j = mapStringBool.swigCPtr;
                mapStringBool.swigCMemOwn = false;
                mapStringBool.delete();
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

    public MapStringBool(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void putUnchecked(String str, boolean z) {
        CKResourceJniJNI.MapStringBool_putUnchecked(this.swigCPtr, this, str, z);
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
