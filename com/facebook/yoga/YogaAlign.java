package com.facebook.yoga;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes32.dex */
public enum YogaAlign {
    AUTO(0),
    FLEX_START(1),
    CENTER(2),
    FLEX_END(3),
    STRETCH(4),
    BASELINE(5),
    SPACE_BETWEEN(6),
    SPACE_AROUND(7);

    public final int mIntValue;

    public int intValue() {
        return this.mIntValue;
    }

    public static YogaAlign fromInt(int i) {
        switch (i) {
            case 0:
                return AUTO;
            case 1:
                return FLEX_START;
            case 2:
                return CENTER;
            case 3:
                return FLEX_END;
            case 4:
                return STRETCH;
            case 5:
                return BASELINE;
            case 6:
                return SPACE_BETWEEN;
            case 7:
                return SPACE_AROUND;
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unknown enum value: ");
                sb.append(i);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }

    YogaAlign(int i) {
        this.mIntValue = i;
    }
}
