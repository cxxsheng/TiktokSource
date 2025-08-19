package com.bytedance.ies.mediaprocessors.extractor_jni;

import X.C2395321Ij1;
import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes50.dex */
public final class StringStringMap extends AbstractMap<String, String> {
    public transient long a;
    public transient boolean b;

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        MPFeatureExtractorJNI.StringStringMap_clear(this.a, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return MPFeatureExtractorJNI.StringStringMap_isEmpty(this.a, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return MPFeatureExtractorJNI.StringStringMap_sizeImpl(this.a, this);
    }

    public StringStringMap() {
        long jNew_StringStringMap__SWIG_0 = MPFeatureExtractorJNI.new_StringStringMap__SWIG_0();
        this.b = true;
        this.a = jNew_StringStringMap__SWIG_0;
    }

    public final Iterator LIZ() {
        return new Iterator(MPFeatureExtractorJNI.StringStringMap_end(this.a, this));
    }

    public static class Iterator {
        public transient long LIZ;
        public transient boolean LIZIZ = true;

        public final void finalize() {
            synchronized (this) {
                long j = this.LIZ;
                if (j != 0) {
                    if (this.LIZIZ) {
                        this.LIZIZ = false;
                        MPFeatureExtractorJNI.delete_StringStringMap_Iterator(j);
                    }
                    this.LIZ = 0L;
                }
            }
        }

        public Iterator(long j) {
            this.LIZ = j;
        }

        public final boolean LIZ(Iterator iterator) {
            return MPFeatureExtractorJNI.StringStringMap_Iterator_isNot(this.LIZ, this, iterator.LIZ, iterator);
        }
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.a;
            if (j != 0) {
                if (this.b) {
                    this.b = false;
                    MPFeatureExtractorJNI.delete_StringStringMap(j);
                }
                this.a = 0L;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<String, String>> entrySet() {
        HashSet hashSet = new HashSet();
        Iterator iteratorLIZ = LIZ();
        for (Iterator iterator = new Iterator(MPFeatureExtractorJNI.StringStringMap_begin(this.a, this)); iterator.LIZ(iteratorLIZ); iterator = new Iterator(MPFeatureExtractorJNI.StringStringMap_Iterator_getNextUnchecked(iterator.LIZ, iterator))) {
            C2395321Ij1 c2395321Ij1 = new C2395321Ij1(this);
            c2395321Ij1.a = iterator;
            hashSet.add(c2395321Ij1);
        }
        return hashSet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return MPFeatureExtractorJNI.StringStringMap_containsImpl(this.a, this, (String) obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (obj instanceof String) {
            Iterator iterator = new Iterator(MPFeatureExtractorJNI.StringStringMap_find(this.a, this, (String) obj));
            if (iterator.LIZ(LIZ())) {
                return MPFeatureExtractorJNI.StringStringMap_Iterator_getValue(iterator.LIZ, iterator);
            }
            return null;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (obj instanceof String) {
            Iterator iterator = new Iterator(MPFeatureExtractorJNI.StringStringMap_find(this.a, this, (String) obj));
            if (iterator.LIZ(LIZ())) {
                String strStringStringMap_Iterator_getValue = MPFeatureExtractorJNI.StringStringMap_Iterator_getValue(iterator.LIZ, iterator);
                MPFeatureExtractorJNI.StringStringMap_removeUnchecked(this.a, this, iterator.LIZ, iterator);
                return strStringStringMap_Iterator_getValue;
            }
            return null;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        Iterator iterator = new Iterator(MPFeatureExtractorJNI.StringStringMap_find(this.a, this, str));
        if (iterator.LIZ(LIZ())) {
            String strStringStringMap_Iterator_getValue = MPFeatureExtractorJNI.StringStringMap_Iterator_getValue(iterator.LIZ, iterator);
            MPFeatureExtractorJNI.StringStringMap_Iterator_setValue(iterator.LIZ, iterator, str2);
            return strStringStringMap_Iterator_getValue;
        }
        MPFeatureExtractorJNI.StringStringMap_putUnchecked(this.a, this, str, str2);
        return null;
    }
}
