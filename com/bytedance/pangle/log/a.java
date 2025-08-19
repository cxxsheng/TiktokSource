package com.bytedance.pangle.log;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public final class a {
    public String a;
    public String b;
    public String c;
    public long d;
    public long e;

    public final long a() {
        return System.currentTimeMillis() - this.d;
    }

    public final long a(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.e;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - this.d;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append(String.format(" watcher[%s]-%s cost=%s, total=%s", this.c, str, Long.valueOf(jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis2)));
        ZeusLogger.i(str2, StringBuilderCache.release(sb));
        return jCurrentTimeMillis2;
    }

    public static a a(String str, String str2, String str3) {
        return new a(str, str2, str3);
    }

    public a(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.e = jCurrentTimeMillis;
        this.d = jCurrentTimeMillis;
        String str4 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append(String.format(" watcher[%s]-start", str3));
        ZeusLogger.i(str4, StringBuilderCache.release(sb));
    }
}
