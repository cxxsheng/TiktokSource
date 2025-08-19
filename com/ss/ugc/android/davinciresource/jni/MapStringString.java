package com.ss.ugc.android.davinciresource.jni;

import X.C2318681Fih;
import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes47.dex */
public class MapStringString extends AbstractMap<String, String> {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public static class Iterator {
        public transient boolean swigCMemOwn;
        public transient long swigCPtr;

        public void finalize() {
            delete();
        }

        public String getKey() {
            return CKResourceJniJNI.MapStringString_Iterator_getKey(this.swigCPtr, this);
        }

        public String getValue() {
            return CKResourceJniJNI.MapStringString_Iterator_getValue(this.swigCPtr, this);
        }

        public Iterator getNextUnchecked() {
            return new Iterator(CKResourceJniJNI.MapStringString_Iterator_getNextUnchecked(this.swigCPtr, this), true);
        }

        public synchronized void delete() {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    CKResourceJniJNI.delete_MapStringString_Iterator(j);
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
            CKResourceJniJNI.MapStringString_Iterator_setValue(this.swigCPtr, this, str);
        }

        public boolean isNot(Iterator iterator) {
            return CKResourceJniJNI.MapStringString_Iterator_isNot(this.swigCPtr, this, getCPtr(iterator), iterator);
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
        return CKResourceJniJNI.MapStringString_sizeImpl(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        CKResourceJniJNI.MapStringString_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return CKResourceJniJNI.MapStringString_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return sizeImpl();
    }

    public MapStringString() {
        this(CKResourceJniJNI.new_MapStringString__SWIG_0(), true);
    }

    private Iterator begin() {
        return new Iterator(CKResourceJniJNI.MapStringString_begin(this.swigCPtr, this), true);
    }

    private Iterator end() {
        return new Iterator(CKResourceJniJNI.MapStringString_end(this.swigCPtr, this), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                CKResourceJniJNI.delete_MapStringString(j);
            }
            this.swigCPtr = 0L;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<String, String>> entrySet() {
        HashSet hashSet = new HashSet();
        Iterator iteratorEnd = end();
        for (Iterator iteratorBegin = begin(); iteratorBegin.isNot(iteratorEnd); iteratorBegin = iteratorBegin.getNextUnchecked()) {
            C2318681Fih c2318681Fih = new C2318681Fih(this);
            c2318681Fih.a = iteratorBegin;
            hashSet.add(c2318681Fih);
        }
        return hashSet;
    }

    private boolean containsImpl(String str) {
        return CKResourceJniJNI.MapStringString_containsImpl(this.swigCPtr, this, str);
    }

    public static long getCPtr(MapStringString mapStringString) {
        if (mapStringString == null) {
            return 0L;
        }
        return mapStringString.swigCPtr;
    }

    private Iterator find(String str) {
        return new Iterator(CKResourceJniJNI.MapStringString_find(this.swigCPtr, this, str), true);
    }

    private void removeUnchecked(Iterator iterator) {
        CKResourceJniJNI.MapStringString_removeUnchecked(this.swigCPtr, this, Iterator.getCPtr(iterator), iterator);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsImpl((String) obj);
    }

    public MapStringString(MapStringString mapStringString) {
        this(CKResourceJniJNI.new_MapStringString__SWIG_1(getCPtr(mapStringString), mapStringString), true);
    }

    public static long swigRelease(MapStringString mapStringString) {
        if (mapStringString != null) {
            if (mapStringString.swigCMemOwn) {
                long j = mapStringString.swigCPtr;
                mapStringString.swigCMemOwn = false;
                mapStringString.delete();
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

    public MapStringString(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    private void putUnchecked(String str, String str2) {
        CKResourceJniJNI.MapStringString_putUnchecked(this.swigCPtr, this, str, str2);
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
