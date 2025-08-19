package com.bytedance.creationkit.jni;

import X.C782290Ufg;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public enum NPSlotExtraType {
    UNKNOWN(0),
    LV_EXTRA(1),
    NLE_SUMMARY(2);

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static NPSlotExtraType swigToEnum(int i) {
        NPSlotExtraType[] nPSlotExtraTypeArr = (NPSlotExtraType[]) NPSlotExtraType.class.getEnumConstants();
        if (i < nPSlotExtraTypeArr.length && i >= 0) {
            NPSlotExtraType nPSlotExtraType = nPSlotExtraTypeArr[i];
            if (nPSlotExtraType.swigValue == i) {
                return nPSlotExtraType;
            }
        }
        for (NPSlotExtraType nPSlotExtraType2 : nPSlotExtraTypeArr) {
            if (nPSlotExtraType2.swigValue == i) {
                return nPSlotExtraType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NPSlotExtraType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NPSlotExtraType() {
        int i = C782290Ufg.LIZ;
        C782290Ufg.LIZ = i + 1;
        this.swigValue = i;
    }

    NPSlotExtraType(NPSlotExtraType nPSlotExtraType) {
        int i = nPSlotExtraType.swigValue;
        this.swigValue = i;
        C782290Ufg.LIZ = i + 1;
    }

    NPSlotExtraType(int i) {
        this.swigValue = i;
        C782290Ufg.LIZ = i + 1;
    }
}
