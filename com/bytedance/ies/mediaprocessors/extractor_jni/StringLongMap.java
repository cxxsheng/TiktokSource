package com.bytedance.ies.mediaprocessors.extractor_jni;

import X.C2395311Ij0;
import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes50.dex */
public final class StringLongMap extends AbstractMap<String, Long> {
    public transient long a;
    public transient boolean b;

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        MPFeatureExtractorJNI.StringLongMap_clear(this.a, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return MPFeatureExtractorJNI.StringLongMap_isEmpty(this.a, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return MPFeatureExtractorJNI.StringLongMap_sizeImpl(this.a, this);
    }

    public StringLongMap() {
        long jNew_StringLongMap__SWIG_0 = MPFeatureExtractorJNI.new_StringLongMap__SWIG_0();
        this.b = true;
        this.a = jNew_StringLongMap__SWIG_0;
    }

    public final Iterator LIZ() {
        return new Iterator(MPFeatureExtractorJNI.StringLongMap_end(this.a, this));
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
                        MPFeatureExtractorJNI.delete_StringLongMap_Iterator(j);
                    }
                    this.LIZ = 0L;
                }
            }
        }

        public Iterator(long j) {
            this.LIZ = j;
        }

        public final boolean LIZ(Iterator iterator) {
            return MPFeatureExtractorJNI.StringLongMap_Iterator_isNot(this.LIZ, this, iterator.LIZ, iterator);
        }
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.a;
            if (j != 0) {
                if (this.b) {
                    this.b = false;
                    MPFeatureExtractorJNI.delete_StringLongMap(j);
                }
                this.a = 0L;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<String, Long>> entrySet() {
        HashSet hashSet = new HashSet();
        Iterator iteratorLIZ = LIZ();
        for (Iterator iterator = new Iterator(MPFeatureExtractorJNI.StringLongMap_begin(this.a, this)); iterator.LIZ(iteratorLIZ); iterator = new Iterator(MPFeatureExtractorJNI.StringLongMap_Iterator_getNextUnchecked(iterator.LIZ, iterator))) {
            C2395311Ij0 c2395311Ij0 = new C2395311Ij0(this);
            c2395311Ij0.a = iterator;
            hashSet.add(c2395311Ij0);
        }
        return hashSet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return MPFeatureExtractorJNI.StringLongMap_containsImpl(this.a, this, (String) obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (obj instanceof String) {
            Iterator iterator = new Iterator(MPFeatureExtractorJNI.StringLongMap_find(this.a, this, (String) obj));
            if (iterator.LIZ(LIZ())) {
                return Long.valueOf(MPFeatureExtractorJNI.StringLongMap_Iterator_getValue(iterator.LIZ, iterator));
            }
            return null;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (obj instanceof String) {
            Iterator iterator = new Iterator(MPFeatureExtractorJNI.StringLongMap_find(this.a, this, (String) obj));
            if (iterator.LIZ(LIZ())) {
                Long lValueOf = Long.valueOf(MPFeatureExtractorJNI.StringLongMap_Iterator_getValue(iterator.LIZ, iterator));
                MPFeatureExtractorJNI.StringLongMap_removeUnchecked(this.a, this, iterator.LIZ, iterator);
                return lValueOf;
            }
            return null;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        String str = (String) obj;
        Long l = (Long) obj2;
        Iterator iterator = new Iterator(MPFeatureExtractorJNI.StringLongMap_find(this.a, this, str));
        if (iterator.LIZ(LIZ())) {
            Long lValueOf = Long.valueOf(MPFeatureExtractorJNI.StringLongMap_Iterator_getValue(iterator.LIZ, iterator));
            MPFeatureExtractorJNI.StringLongMap_Iterator_setValue(iterator.LIZ, iterator, l.longValue());
            return lValueOf;
        }
        MPFeatureExtractorJNI.StringLongMap_putUnchecked(this.a, this, str, l.longValue());
        return null;
    }
}
