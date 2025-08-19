package com.ss.ugc.android.davinciresource.jni;

import X.C1097920eZH;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes19.dex */
public enum DAVLogLevel {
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

    public static DAVLogLevel swigToEnum(int i) {
        DAVLogLevel[] dAVLogLevelArr = (DAVLogLevel[]) DAVLogLevel.class.getEnumConstants();
        if (i < dAVLogLevelArr.length && i >= 0) {
            DAVLogLevel dAVLogLevel = dAVLogLevelArr[i];
            if (dAVLogLevel.swigValue == i) {
                return dAVLogLevel;
            }
        }
        for (DAVLogLevel dAVLogLevel2 : dAVLogLevelArr) {
            if (dAVLogLevel2.swigValue == i) {
                return dAVLogLevel2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(DAVLogLevel.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    DAVLogLevel() {
        int i = C1097920eZH.LIZ;
        C1097920eZH.LIZ = i + 1;
        this.swigValue = i;
    }

    DAVLogLevel(int i) {
        this.swigValue = i;
        C1097920eZH.LIZ = i + 1;
    }

    DAVLogLevel(DAVLogLevel dAVLogLevel) {
        int i = dAVLogLevel.swigValue;
        this.swigValue = i;
        C1097920eZH.LIZ = i + 1;
    }
}
