package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes3.dex */
public class cj {

    /* renamed from: a, reason: collision with other field name */
    public static final List<String> f302a = Arrays.asList("001", "002", "003", "004", "005");
    public static Boolean a = null;

    public static void a(String str, String str2) {
    }

    public static void a(String str) {
        a("Push-ConnectionQualityStatsHelper", str);
    }

    public static boolean a(Context context) {
        if (a == null) {
            try {
                if (!j.m1703a(context)) {
                    a = Boolean.FALSE;
                }
                String strM1821a = com.xiaomi.push.service.q.m1821a(context);
                if (!TextUtils.isEmpty(strM1821a) && strM1821a.length() >= 3) {
                    a = Boolean.valueOf(f302a.contains(strM1821a.substring(strM1821a.length() - 3)));
                } else {
                    a = Boolean.FALSE;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Sampling statistical connection quality: ");
                sb.append(a);
                a(StringBuilderCache.release(sb));
            } catch (Throwable th) {
                a = Boolean.FALSE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Determine sampling switch error: ");
                sb2.append(th);
                com.xiaomi.channel.commonutils.logger.b.c("Push-ConnectionQualityStatsHelper", StringBuilderCache.release(sb2));
            }
        }
        return a.booleanValue();
    }
}
