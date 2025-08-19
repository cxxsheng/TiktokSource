package com.ss.ugc.android.smartscan.jni;

import X.C713480Rrz;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum ALGORITHM_TYPE {
    RECOGNITION,
    GRADING;

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static ALGORITHM_TYPE swigToEnum(int i) {
        ALGORITHM_TYPE[] algorithm_typeArr = (ALGORITHM_TYPE[]) ALGORITHM_TYPE.class.getEnumConstants();
        if (i < algorithm_typeArr.length && i >= 0) {
            ALGORITHM_TYPE algorithm_type = algorithm_typeArr[i];
            if (algorithm_type.swigValue == i) {
                return algorithm_type;
            }
        }
        for (ALGORITHM_TYPE algorithm_type2 : algorithm_typeArr) {
            if (algorithm_type2.swigValue == i) {
                return algorithm_type2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(ALGORITHM_TYPE.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    ALGORITHM_TYPE() {
        int i = C713480Rrz.LIZ;
        C713480Rrz.LIZ = i + 1;
        this.swigValue = i;
    }

    ALGORITHM_TYPE(ALGORITHM_TYPE algorithm_type) {
        int i = algorithm_type.swigValue;
        this.swigValue = i;
        C713480Rrz.LIZ = i + 1;
    }

    ALGORITHM_TYPE(int i) {
        this.swigValue = i;
        C713480Rrz.LIZ = i + 1;
    }
}
