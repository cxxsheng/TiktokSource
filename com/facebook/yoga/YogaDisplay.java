package com.facebook.yoga;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes53.dex */
public enum YogaDisplay {
    FLEX(0),
    NONE(1);

    public final int mIntValue;

    public int intValue() {
        return this.mIntValue;
    }

    public static YogaDisplay fromInt(int i) {
        if (i != 0) {
            if (i == 1) {
                return NONE;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unknown enum value: ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        return FLEX;
    }

    YogaDisplay(int i) {
        this.mIntValue = i;
    }
}
