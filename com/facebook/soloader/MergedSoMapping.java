package com.facebook.soloader;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes22.dex */
public class MergedSoMapping {
    public static String mapLibName(String str) {
        return null;
    }

    public static void invokeJniOnload(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unknown library: ");
        sb.append(str);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
