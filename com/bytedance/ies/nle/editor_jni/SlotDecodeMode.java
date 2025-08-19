package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum SlotDecodeMode {
    Default(0),
    Static(1),
    LoopDecode(2);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static SlotDecodeMode swigToEnum(int i) {
        SlotDecodeMode[] slotDecodeModeArr = (SlotDecodeMode[]) SlotDecodeMode.class.getEnumConstants();
        if (i < slotDecodeModeArr.length && i >= 0) {
            SlotDecodeMode slotDecodeMode = slotDecodeModeArr[i];
            if (slotDecodeMode.swigValue == i) {
                return slotDecodeMode;
            }
        }
        for (SlotDecodeMode slotDecodeMode2 : slotDecodeModeArr) {
            if (slotDecodeMode2.swigValue == i) {
                return slotDecodeMode2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(SlotDecodeMode.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    SlotDecodeMode() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    SlotDecodeMode(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    SlotDecodeMode(SlotDecodeMode slotDecodeMode) {
        int i = slotDecodeMode.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
