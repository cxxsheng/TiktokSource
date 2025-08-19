package com.facebook.yoga;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes32.dex */
public enum YogaFlexDirection {
    COLUMN(0),
    COLUMN_REVERSE(1),
    ROW(2),
    ROW_REVERSE(3);

    public final int mIntValue;

    public int intValue() {
        return this.mIntValue;
    }

    public static YogaFlexDirection fromInt(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return ROW_REVERSE;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unknown enum value: ");
                    sb.append(i);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                return ROW;
            }
            return COLUMN_REVERSE;
        }
        return COLUMN;
    }

    YogaFlexDirection(int i) {
        this.mIntValue = i;
    }
}
