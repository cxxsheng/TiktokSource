package com.facebook.yoga;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes32.dex */
public enum YogaPositionType {
    STATIC(0),
    RELATIVE(1),
    ABSOLUTE(2);

    public final int mIntValue;

    public int intValue() {
        return this.mIntValue;
    }

    public static YogaPositionType fromInt(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return ABSOLUTE;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unknown enum value: ");
                sb.append(i);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            return RELATIVE;
        }
        return STATIC;
    }

    YogaPositionType(int i) {
        this.mIntValue = i;
    }
}
