package com.bytedance.ies.mediaprocessors.extractor_jni;

import X.C2395301Iiz;
import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes50.dex */
public final class StringFloatMap extends AbstractMap<String, Float> {
    public transient long a;
    public transient boolean b;

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        MPFeatureExtractorJNI.StringFloatMap_clear(this.a, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return MPFeatureExtractorJNI.StringFloatMap_isEmpty(this.a, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return MPFeatureExtractorJNI.StringFloatMap_sizeImpl(this.a, this);
    }

    public StringFloatMap() {
        long jNew_StringFloatMap__SWIG_0 = MPFeatureExtractorJNI.new_StringFloatMap__SWIG_0();
        this.b = true;
        this.a = jNew_StringFloatMap__SWIG_0;
    }

    public final Iterator LIZ() {
        return new Iterator(MPFeatureExtractorJNI.StringFloatMap_end(this.a, this));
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
                        MPFeatureExtractorJNI.delete_StringFloatMap_Iterator(j);
                    }
                    this.LIZ = 0L;
                }
            }
        }

        public Iterator(long j) {
            this.LIZ = j;
        }

        public final boolean LIZ(Iterator iterator) {
            return MPFeatureExtractorJNI.StringFloatMap_Iterator_isNot(this.LIZ, this, iterator.LIZ, iterator);
        }
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.a;
            if (j != 0) {
                if (this.b) {
                    this.b = false;
                    MPFeatureExtractorJNI.delete_StringFloatMap(j);
                }
                this.a = 0L;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<String, Float>> entrySet() {
        HashSet hashSet = new HashSet();
        Iterator iteratorLIZ = LIZ();
        for (Iterator iterator = new Iterator(MPFeatureExtractorJNI.StringFloatMap_begin(this.a, this)); iterator.LIZ(iteratorLIZ); iterator = new Iterator(MPFeatureExtractorJNI.StringFloatMap_Iterator_getNextUnchecked(iterator.LIZ, iterator))) {
            C2395301Iiz c2395301Iiz = new C2395301Iiz(this);
            c2395301Iiz.a = iterator;
            hashSet.add(c2395301Iiz);
        }
        return hashSet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return MPFeatureExtractorJNI.StringFloatMap_containsImpl(this.a, this, (String) obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (obj instanceof String) {
            Iterator iterator = new Iterator(MPFeatureExtractorJNI.StringFloatMap_find(this.a, this, (String) obj));
            if (iterator.LIZ(LIZ())) {
                return Float.valueOf(MPFeatureExtractorJNI.StringFloatMap_Iterator_getValue(iterator.LIZ, iterator));
            }
            return null;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (obj instanceof String) {
            Iterator iterator = new Iterator(MPFeatureExtractorJNI.StringFloatMap_find(this.a, this, (String) obj));
            if (iterator.LIZ(LIZ())) {
                Float fValueOf = Float.valueOf(MPFeatureExtractorJNI.StringFloatMap_Iterator_getValue(iterator.LIZ, iterator));
                MPFeatureExtractorJNI.StringFloatMap_removeUnchecked(this.a, this, iterator.LIZ, iterator);
                return fValueOf;
            }
            return null;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        String str = (String) obj;
        Float f = (Float) obj2;
        Iterator iterator = new Iterator(MPFeatureExtractorJNI.StringFloatMap_find(this.a, this, str));
        if (iterator.LIZ(LIZ())) {
            Float fValueOf = Float.valueOf(MPFeatureExtractorJNI.StringFloatMap_Iterator_getValue(iterator.LIZ, iterator));
            MPFeatureExtractorJNI.StringFloatMap_Iterator_setValue(iterator.LIZ, iterator, f.floatValue());
            return fValueOf;
        }
        MPFeatureExtractorJNI.StringFloatMap_putUnchecked(this.a, this, str, f.floatValue());
        return null;
    }
}
