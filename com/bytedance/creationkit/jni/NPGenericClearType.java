package com.bytedance.creationkit.jni;

import X.C782230Ufa;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public enum NPGenericClearType {
    Resource,
    Memory,
    All;

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static NPGenericClearType swigToEnum(int i) {
        NPGenericClearType[] nPGenericClearTypeArr = (NPGenericClearType[]) NPGenericClearType.class.getEnumConstants();
        if (i < nPGenericClearTypeArr.length && i >= 0) {
            NPGenericClearType nPGenericClearType = nPGenericClearTypeArr[i];
            if (nPGenericClearType.swigValue == i) {
                return nPGenericClearType;
            }
        }
        for (NPGenericClearType nPGenericClearType2 : nPGenericClearTypeArr) {
            if (nPGenericClearType2.swigValue == i) {
                return nPGenericClearType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NPGenericClearType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NPGenericClearType() {
        int i = C782230Ufa.LIZ;
        C782230Ufa.LIZ = i + 1;
        this.swigValue = i;
    }

    NPGenericClearType(NPGenericClearType nPGenericClearType) {
        int i = nPGenericClearType.swigValue;
        this.swigValue = i;
        C782230Ufa.LIZ = i + 1;
    }

    NPGenericClearType(int i) {
        this.swigValue = i;
        C782230Ufa.LIZ = i + 1;
    }
}
