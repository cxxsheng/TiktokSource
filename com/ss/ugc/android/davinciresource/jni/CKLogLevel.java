package com.ss.ugc.android.davinciresource.jni;

import X.C1097890eZE;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes19.dex */
public enum CKLogLevel {
    LEVEL_VERBOSE(0),
    LEVEL_DEBUG(1),
    LEVEL_INFO(2),
    LEVEL_WARNING(3),
    LEVEL_ERROR(4),
    LEVEL_OFF(5);

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static CKLogLevel swigToEnum(int i) {
        CKLogLevel[] cKLogLevelArr = (CKLogLevel[]) CKLogLevel.class.getEnumConstants();
        if (i < cKLogLevelArr.length && i >= 0) {
            CKLogLevel cKLogLevel = cKLogLevelArr[i];
            if (cKLogLevel.swigValue == i) {
                return cKLogLevel;
            }
        }
        for (CKLogLevel cKLogLevel2 : cKLogLevelArr) {
            if (cKLogLevel2.swigValue == i) {
                return cKLogLevel2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(CKLogLevel.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    CKLogLevel() {
        int i = C1097890eZE.LIZ;
        C1097890eZE.LIZ = i + 1;
        this.swigValue = i;
    }

    CKLogLevel(int i) {
        this.swigValue = i;
        C1097890eZE.LIZ = i + 1;
    }

    CKLogLevel(CKLogLevel cKLogLevel) {
        int i = cKLogLevel.swigValue;
        this.swigValue = i;
        C1097890eZE.LIZ = i + 1;
    }
}
