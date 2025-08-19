package com.bytedance.pangle;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public final class i {
    public static String a = "_i";
    public static String b = "_d";
    public static String c = "_p";
    public static String d = "pangle_p";
    public static final String e;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pangle".toUpperCase());
        sb.append("_PLUGIN_");
        e = StringBuilderCache.release(sb);
    }
}
