package com.bytedance.ies.mediaprocessors.delegates_jni;

import X.C2395351Ij4;
import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes50.dex */
public final class MapStrStr extends AbstractMap<String, String> {
    public static final /* synthetic */ int c = 0;
    public transient long a;
    public transient boolean b;

    public MapStrStr() {
        this(MediaDelegatesJNI.new_MapStrStr__SWIG_0());
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        MediaDelegatesJNI.MapStrStr_clear(this.a, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return MediaDelegatesJNI.MapStrStr_isEmpty(this.a, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return MediaDelegatesJNI.MapStrStr_sizeImpl(this.a, this);
    }

    public final Iterator LIZ() {
        return new Iterator(MediaDelegatesJNI.MapStrStr_end(this.a, this));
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
                        MediaDelegatesJNI.delete_MapStrStr_Iterator(j);
                    }
                    this.LIZ = 0L;
                }
            }
        }

        public Iterator(long j) {
            this.LIZ = j;
        }

        public final boolean LIZ(Iterator iterator) {
            return MediaDelegatesJNI.MapStrStr_Iterator_isNot(this.LIZ, this, iterator.LIZ, iterator);
        }
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.a;
            if (j != 0) {
                if (this.b) {
                    this.b = false;
                    MediaDelegatesJNI.delete_MapStrStr(j);
                }
                this.a = 0L;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<String, String>> entrySet() {
        HashSet hashSet = new HashSet();
        Iterator iteratorLIZ = LIZ();
        for (Iterator iterator = new Iterator(MediaDelegatesJNI.MapStrStr_begin(this.a, this)); iterator.LIZ(iteratorLIZ); iterator = new Iterator(MediaDelegatesJNI.MapStrStr_Iterator_getNextUnchecked(iterator.LIZ, iterator))) {
            C2395351Ij4 c2395351Ij4 = new C2395351Ij4(this);
            c2395351Ij4.a = iterator;
            hashSet.add(c2395351Ij4);
        }
        return hashSet;
    }

    public MapStrStr(long j) {
        this.b = true;
        this.a = j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return MediaDelegatesJNI.MapStrStr_containsImpl(this.a, this, (String) obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (obj instanceof String) {
            Iterator iterator = new Iterator(MediaDelegatesJNI.MapStrStr_find(this.a, this, (String) obj));
            if (iterator.LIZ(LIZ())) {
                return MediaDelegatesJNI.MapStrStr_Iterator_getValue(iterator.LIZ, iterator);
            }
            return null;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (obj instanceof String) {
            Iterator iterator = new Iterator(MediaDelegatesJNI.MapStrStr_find(this.a, this, (String) obj));
            if (iterator.LIZ(LIZ())) {
                String strMapStrStr_Iterator_getValue = MediaDelegatesJNI.MapStrStr_Iterator_getValue(iterator.LIZ, iterator);
                MediaDelegatesJNI.MapStrStr_removeUnchecked(this.a, this, iterator.LIZ, iterator);
                return strMapStrStr_Iterator_getValue;
            }
            return null;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        Iterator iterator = new Iterator(MediaDelegatesJNI.MapStrStr_find(this.a, this, str));
        if (iterator.LIZ(LIZ())) {
            String strMapStrStr_Iterator_getValue = MediaDelegatesJNI.MapStrStr_Iterator_getValue(iterator.LIZ, iterator);
            MediaDelegatesJNI.MapStrStr_Iterator_setValue(iterator.LIZ, iterator, str2);
            return strMapStrStr_Iterator_getValue;
        }
        MediaDelegatesJNI.MapStrStr_putUnchecked(this.a, this, str, str2);
        return null;
    }
}
