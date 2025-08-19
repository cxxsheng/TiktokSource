package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum AERotateMode {
    ROTATE_CW_0(0),
    ROTATE_CW_90(1),
    ROTATE_CW_180(2),
    ROTATE_CW_270(3);

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static AERotateMode swigToEnum(int i) {
        AERotateMode[] aERotateModeArr = (AERotateMode[]) AERotateMode.class.getEnumConstants();
        if (i < aERotateModeArr.length && i >= 0) {
            AERotateMode aERotateMode = aERotateModeArr[i];
            if (aERotateMode.swigValue == i) {
                return aERotateMode;
            }
        }
        for (AERotateMode aERotateMode2 : aERotateModeArr) {
            if (aERotateMode2.swigValue == i) {
                return aERotateMode2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(AERotateMode.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    AERotateMode() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    AERotateMode(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    AERotateMode(AERotateMode aERotateMode) {
        int i = aERotateMode.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
