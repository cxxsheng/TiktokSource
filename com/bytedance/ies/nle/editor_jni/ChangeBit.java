package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum ChangeBit {
    NONE(0),
    PROPERTY(1),
    CHILD(2),
    EXTRA(4);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static ChangeBit swigToEnum(int i) {
        ChangeBit[] changeBitArr = (ChangeBit[]) ChangeBit.class.getEnumConstants();
        if (i < changeBitArr.length && i >= 0) {
            ChangeBit changeBit = changeBitArr[i];
            if (changeBit.swigValue == i) {
                return changeBit;
            }
        }
        for (ChangeBit changeBit2 : changeBitArr) {
            if (changeBit2.swigValue == i) {
                return changeBit2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(ChangeBit.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    ChangeBit() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    ChangeBit(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    ChangeBit(ChangeBit changeBit) {
        int i = changeBit.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
