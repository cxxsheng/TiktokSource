package com.facebook.yoga;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public enum YogaLogLevel {
    ERROR(0),
    WARN(1),
    INFO(2),
    DEBUG(3),
    VERBOSE(4),
    FATAL(5);

    public final int mIntValue;

    public int intValue() {
        return this.mIntValue;
    }

    public static YogaLogLevel fromInt(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                return FATAL;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Unknown enum value: ");
                            sb.append(i);
                            throw new IllegalArgumentException(StringBuilderCache.release(sb));
                        }
                        return VERBOSE;
                    }
                    return DEBUG;
                }
                return INFO;
            }
            return WARN;
        }
        return ERROR;
    }

    YogaLogLevel(int i) {
        this.mIntValue = i;
    }
}
