package com.loc;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public final class em {
    public String a;
    public byte[] d;
    public Map<String, String> b = new HashMap();
    public boolean c = true;
    public int e = 10000;

    public static String a() {
        return "lc_" + ((int) ej.a());
    }

    public static String b() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ej.c());
        sb.append("*");
        sb.append(ej.f());
        return StringBuilderCache.release(sb);
    }
}
