package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public enum SlotType {
    Default(0),
    All(1),
    Photo(2),
    Video(3);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static SlotType swigToEnum(int i) {
        SlotType[] slotTypeArr = (SlotType[]) SlotType.class.getEnumConstants();
        if (i < slotTypeArr.length && i >= 0) {
            SlotType slotType = slotTypeArr[i];
            if (slotType.swigValue == i) {
                return slotType;
            }
        }
        for (SlotType slotType2 : slotTypeArr) {
            if (slotType2.swigValue == i) {
                return slotType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(SlotType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    SlotType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    SlotType(SlotType slotType) {
        int i = slotType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    SlotType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
