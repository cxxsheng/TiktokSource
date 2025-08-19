package com.ss.bytertc.engine.video;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public enum VideoApplyRotation {
    DEFAULT(-1),
    DEGREE_0(0);

    public int value;

    public int getValue() {
        return this.value;
    }

    public static VideoApplyRotation convertFromInt(int i) {
        if (i != -1) {
            if (i == 0) {
                return DEGREE_0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VideoApplyRotation enum value invalidate: ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        return DEFAULT;
    }

    VideoApplyRotation(int i) {
        this.value = i;
    }
}
