package com.bytedance.creationkit.jni;

import X.C0U06;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes11.dex */
public enum NPFILLMODE {
    NONE(0),
    NPFill(1),
    NPCrop(2),
    NPFill_Crop(3),
    NPRotation(4),
    NPFill_Crop_Rotation(7),
    NPFit(8);

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static NPFILLMODE swigToEnum(int i) {
        NPFILLMODE[] npfillmodeArr = (NPFILLMODE[]) NPFILLMODE.class.getEnumConstants();
        if (i < npfillmodeArr.length && i >= 0) {
            NPFILLMODE npfillmode = npfillmodeArr[i];
            if (npfillmode.swigValue == i) {
                return npfillmode;
            }
        }
        for (NPFILLMODE npfillmode2 : npfillmodeArr) {
            if (npfillmode2.swigValue == i) {
                return npfillmode2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NPFILLMODE.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NPFILLMODE() {
        int i = C0U06.LIZ;
        C0U06.LIZ = i + 1;
        this.swigValue = i;
    }

    NPFILLMODE(int i) {
        this.swigValue = i;
        C0U06.LIZ = i + 1;
    }

    NPFILLMODE(NPFILLMODE npfillmode) {
        int i = npfillmode.swigValue;
        this.swigValue = i;
        C0U06.LIZ = i + 1;
    }
}
