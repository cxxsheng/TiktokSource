package com.ss.ugc.android.davinciresource.jni;

import X.C782340Ufl;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public enum CacheBizSpace {
    Unknown(-1),
    Aweme,
    Xingtu,
    Jianying;

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static CacheBizSpace swigToEnum(int i) {
        CacheBizSpace[] cacheBizSpaceArr = (CacheBizSpace[]) CacheBizSpace.class.getEnumConstants();
        if (i < cacheBizSpaceArr.length && i >= 0) {
            CacheBizSpace cacheBizSpace = cacheBizSpaceArr[i];
            if (cacheBizSpace.swigValue == i) {
                return cacheBizSpace;
            }
        }
        for (CacheBizSpace cacheBizSpace2 : cacheBizSpaceArr) {
            if (cacheBizSpace2.swigValue == i) {
                return cacheBizSpace2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(CacheBizSpace.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    CacheBizSpace() {
        int i = C782340Ufl.LIZ;
        C782340Ufl.LIZ = i + 1;
        this.swigValue = i;
    }

    CacheBizSpace(CacheBizSpace cacheBizSpace) {
        int i = cacheBizSpace.swigValue;
        this.swigValue = i;
        C782340Ufl.LIZ = i + 1;
    }

    CacheBizSpace(int i) {
        this.swigValue = i;
        C782340Ufl.LIZ = i + 1;
    }
}
