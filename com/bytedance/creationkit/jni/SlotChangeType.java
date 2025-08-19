package com.bytedance.creationkit.jni;

import X.C732120Sgx;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum SlotChangeType {
    NONE(0),
    UPDATE(1),
    ADD(2),
    DELETE(3);

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static SlotChangeType swigToEnum(int i) {
        SlotChangeType[] slotChangeTypeArr = (SlotChangeType[]) SlotChangeType.class.getEnumConstants();
        if (i < slotChangeTypeArr.length && i >= 0) {
            SlotChangeType slotChangeType = slotChangeTypeArr[i];
            if (slotChangeType.swigValue == i) {
                return slotChangeType;
            }
        }
        for (SlotChangeType slotChangeType2 : slotChangeTypeArr) {
            if (slotChangeType2.swigValue == i) {
                return slotChangeType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(SlotChangeType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    SlotChangeType() {
        int i = C732120Sgx.LIZ;
        C732120Sgx.LIZ = i + 1;
        this.swigValue = i;
    }

    SlotChangeType(SlotChangeType slotChangeType) {
        int i = slotChangeType.swigValue;
        this.swigValue = i;
        C732120Sgx.LIZ = i + 1;
    }

    SlotChangeType(int i) {
        this.swigValue = i;
        C732120Sgx.LIZ = i + 1;
    }
}
