package com.bytedance.creationkit.jni;

import X.C713420Rrt;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum NPConfigType {
    LV(0),
    CC,
    TTUGC,
    D_Recommend,
    Xiangsu,
    Beauty,
    Kesong;

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static NPConfigType swigToEnum(int i) {
        NPConfigType[] nPConfigTypeArr = (NPConfigType[]) NPConfigType.class.getEnumConstants();
        if (i < nPConfigTypeArr.length && i >= 0) {
            NPConfigType nPConfigType = nPConfigTypeArr[i];
            if (nPConfigType.swigValue == i) {
                return nPConfigType;
            }
        }
        for (NPConfigType nPConfigType2 : nPConfigTypeArr) {
            if (nPConfigType2.swigValue == i) {
                return nPConfigType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NPConfigType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NPConfigType() {
        int i = C713420Rrt.LIZ;
        C713420Rrt.LIZ = i + 1;
        this.swigValue = i;
    }

    NPConfigType(NPConfigType nPConfigType) {
        int i = nPConfigType.swigValue;
        this.swigValue = i;
        C713420Rrt.LIZ = i + 1;
    }

    NPConfigType(int i) {
        this.swigValue = i;
        C713420Rrt.LIZ = i + 1;
    }
}
