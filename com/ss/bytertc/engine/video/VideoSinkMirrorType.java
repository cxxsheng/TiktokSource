package com.ss.bytertc.engine.video;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes45.dex */
public enum VideoSinkMirrorType {
    ON(1),
    OFF(2);

    public int value;

    public int getValue() {
        return this.value;
    }

    public static VideoSinkMirrorType convertFromInt(int i) {
        if (i != 1) {
            if (i == 2) {
                return OFF;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VideoSinkMirrorType enum value invalidate: ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        return ON;
    }

    VideoSinkMirrorType(int i) {
        this.value = i;
    }
}
