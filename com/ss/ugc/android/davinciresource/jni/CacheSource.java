package com.ss.ugc.android.davinciresource.jni;

import X.C782270Ufe;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public enum CacheSource {
    Unknown(-1),
    EP,
    DAV;

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static CacheSource swigToEnum(int i) {
        CacheSource[] cacheSourceArr = (CacheSource[]) CacheSource.class.getEnumConstants();
        if (i < cacheSourceArr.length && i >= 0) {
            CacheSource cacheSource = cacheSourceArr[i];
            if (cacheSource.swigValue == i) {
                return cacheSource;
            }
        }
        for (CacheSource cacheSource2 : cacheSourceArr) {
            if (cacheSource2.swigValue == i) {
                return cacheSource2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(CacheSource.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    CacheSource() {
        int i = C782270Ufe.LIZ;
        C782270Ufe.LIZ = i + 1;
        this.swigValue = i;
    }

    CacheSource(CacheSource cacheSource) {
        int i = cacheSource.swigValue;
        this.swigValue = i;
        C782270Ufe.LIZ = i + 1;
    }

    CacheSource(int i) {
        this.swigValue = i;
        C782270Ufe.LIZ = i + 1;
    }
}
