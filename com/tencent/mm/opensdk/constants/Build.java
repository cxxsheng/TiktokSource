package com.tencent.mm.opensdk.constants;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public final class Build {
    public static final int SDK_INT = 638058496;

    public Build() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Build");
        sb.append(" should not be instantiated");
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public static int getMajorVersion() {
        return 6;
    }

    public static int getMinorVersion() {
        return 8;
    }
}
