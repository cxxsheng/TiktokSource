package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum AEFlipMode {
    FLIP_NONE(0),
    FLIP_VERTICAL(1),
    FLIP_HORIZONAL(2),
    FLIP_BOTH(3);

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static AEFlipMode swigToEnum(int i) {
        AEFlipMode[] aEFlipModeArr = (AEFlipMode[]) AEFlipMode.class.getEnumConstants();
        if (i < aEFlipModeArr.length && i >= 0) {
            AEFlipMode aEFlipMode = aEFlipModeArr[i];
            if (aEFlipMode.swigValue == i) {
                return aEFlipMode;
            }
        }
        for (AEFlipMode aEFlipMode2 : aEFlipModeArr) {
            if (aEFlipMode2.swigValue == i) {
                return aEFlipMode2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(AEFlipMode.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    AEFlipMode() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    AEFlipMode(AEFlipMode aEFlipMode) {
        int i = aEFlipMode.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    AEFlipMode(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
