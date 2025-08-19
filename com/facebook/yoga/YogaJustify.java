package com.facebook.yoga;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes32.dex */
public enum YogaJustify {
    FLEX_START(0),
    CENTER(1),
    FLEX_END(2),
    SPACE_BETWEEN(3),
    SPACE_AROUND(4),
    SPACE_EVENLY(5);

    public final int mIntValue;

    public int intValue() {
        return this.mIntValue;
    }

    public static YogaJustify fromInt(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                return SPACE_EVENLY;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Unknown enum value: ");
                            sb.append(i);
                            throw new IllegalArgumentException(StringBuilderCache.release(sb));
                        }
                        return SPACE_AROUND;
                    }
                    return SPACE_BETWEEN;
                }
                return FLEX_END;
            }
            return CENTER;
        }
        return FLEX_START;
    }

    YogaJustify(int i) {
        this.mIntValue = i;
    }
}
