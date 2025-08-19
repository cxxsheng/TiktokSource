package com.xiaomi.push.service;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class aj {
    public static long a = 0;

    /* renamed from: a, reason: collision with other field name */
    public static String f1023a = "";

    public static String b() {
        return com.xiaomi.push.ba.a(32);
    }

    public static String a() {
        if (TextUtils.isEmpty(f1023a)) {
            f1023a = com.xiaomi.push.ba.a(4);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(f1023a);
        long j = a;
        a = 1 + j;
        sb.append(j);
        return StringBuilderCache.release(sb);
    }

    public static String a(String str) {
        if (!TextUtils.isEmpty(str) && str.length() >= 32) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BlockId_");
                sb.append(str.substring(8));
                return StringBuilderCache.release(sb);
            } catch (Exception e) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Exception occurred when filtering registration packet id for log. ");
                sb2.append(e);
                com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb2));
                return "UnexpectedId";
            }
        }
        return str;
    }
}
