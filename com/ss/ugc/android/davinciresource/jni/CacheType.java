package com.ss.ugc.android.davinciresource.jni;

import X.C2314351Fbi;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes47.dex */
public enum CacheType {
    Unknown(-1),
    Effect,
    Algorithm,
    Music,
    Artist,
    Media,
    Zip,
    CommonResource;

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static CacheType swigToEnum(int i) {
        CacheType[] cacheTypeArr = (CacheType[]) CacheType.class.getEnumConstants();
        if (i < cacheTypeArr.length && i >= 0) {
            CacheType cacheType = cacheTypeArr[i];
            if (cacheType.swigValue == i) {
                return cacheType;
            }
        }
        for (CacheType cacheType2 : cacheTypeArr) {
            if (cacheType2.swigValue == i) {
                return cacheType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(CacheType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    CacheType() {
        int i = C2314351Fbi.LIZ;
        C2314351Fbi.LIZ = i + 1;
        this.swigValue = i;
    }

    CacheType(int i) {
        this.swigValue = i;
        C2314351Fbi.LIZ = i + 1;
    }

    CacheType(CacheType cacheType) {
        int i = cacheType.swigValue;
        this.swigValue = i;
        C2314351Fbi.LIZ = i + 1;
    }
}
