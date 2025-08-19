package com.xiaomi.push;

import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class p {
    public static String a(String str, String str2) {
        try {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(q.a(null, "android.os.SystemProperties").getMethod(FetchV3Method.METHOD_GET, String.class, String.class), null, new Object[]{str, str2});
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SystemProperties.get: ");
            sb.append(e);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            return str2;
        }
    }
}
