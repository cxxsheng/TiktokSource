package com.facebook.yoga;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public enum YogaDirection {
    INHERIT(0),
    LTR(1),
    RTL(2);

    public final int mIntValue;

    public int intValue() {
        return this.mIntValue;
    }

    public static YogaDirection fromInt(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return RTL;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unknown enum value: ");
                sb.append(i);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            return LTR;
        }
        return INHERIT;
    }

    YogaDirection(int i) {
        this.mIntValue = i;
    }
}
