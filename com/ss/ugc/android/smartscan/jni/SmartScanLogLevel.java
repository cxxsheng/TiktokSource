package com.ss.ugc.android.smartscan.jni;

import X.C1097860eZB;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes19.dex */
public enum SmartScanLogLevel {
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

    public static SmartScanLogLevel swigToEnum(int i) {
        SmartScanLogLevel[] smartScanLogLevelArr = (SmartScanLogLevel[]) SmartScanLogLevel.class.getEnumConstants();
        if (i < smartScanLogLevelArr.length && i >= 0) {
            SmartScanLogLevel smartScanLogLevel = smartScanLogLevelArr[i];
            if (smartScanLogLevel.swigValue == i) {
                return smartScanLogLevel;
            }
        }
        for (SmartScanLogLevel smartScanLogLevel2 : smartScanLogLevelArr) {
            if (smartScanLogLevel2.swigValue == i) {
                return smartScanLogLevel2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(SmartScanLogLevel.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    SmartScanLogLevel() {
        int i = C1097860eZB.LIZ;
        C1097860eZB.LIZ = i + 1;
        this.swigValue = i;
    }

    SmartScanLogLevel(int i) {
        this.swigValue = i;
        C1097860eZB.LIZ = i + 1;
    }

    SmartScanLogLevel(SmartScanLogLevel smartScanLogLevel) {
        int i = smartScanLogLevel.swigValue;
        this.swigValue = i;
        C1097860eZB.LIZ = i + 1;
    }
}
