package com.facebook.yoga;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes32.dex */
public enum YogaUnit {
    UNDEFINED(0),
    POINT(1),
    PERCENT(2),
    AUTO(3);

    public final int mIntValue;

    public int intValue() {
        return this.mIntValue;
    }

    public static YogaUnit fromInt(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return AUTO;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unknown enum value: ");
                    sb.append(i);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                return PERCENT;
            }
            return POINT;
        }
        return UNDEFINED;
    }

    YogaUnit(int i) {
        this.mIntValue = i;
    }
}
