package com.facebook.yoga;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes53.dex */
public enum YogaOverflow {
    VISIBLE(0),
    HIDDEN(1),
    SCROLL(2);

    public final int mIntValue;

    public int intValue() {
        return this.mIntValue;
    }

    public static YogaOverflow fromInt(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return SCROLL;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unknown enum value: ");
                sb.append(i);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            return HIDDEN;
        }
        return VISIBLE;
    }

    YogaOverflow(int i) {
        this.mIntValue = i;
    }
}
