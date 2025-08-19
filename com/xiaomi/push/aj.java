package com.xiaomi.push;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class aj {
    public static volatile boolean a;

    public static boolean a(Context context) {
        try {
            Class<?> clsA = q.a(context, "com.bun.miitmdid.core.JLibrary");
            if (clsA != null) {
                a(clsA, context);
                return true;
            }
            return false;
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mdid:check error ");
            sb.append(th);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            return false;
        }
    }

    public static void a(Class<?> cls, Context context) {
        if (!a) {
            try {
                a = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls.getDeclaredMethod("InitEntry", Context.class), cls, new Object[]{context});
            } catch (Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mdid:load lib error ");
                sb.append(th);
                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            }
        }
    }
}
