package com.huawei.hms.stats;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.support.log.HMSLog;

/* loaded from: classes3.dex */
public class c {
    public static final Object a = new Object();
    public static boolean b;
    public static boolean c;

    public static boolean a() {
        boolean z;
        synchronized (a) {
            if (!b) {
                boolean z2 = false;
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.hianalytics.process.HiAnalyticsInstance");
                    z = true;
                } catch (ClassNotFoundException unused) {
                    HMSLog.i("HianalyticsExist", "In isHianalyticsExist, Failed to find class HiAnalyticsConfig.");
                    z = false;
                }
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.hms.hatool.HmsHiAnalyticsUtils");
                    z2 = true;
                } catch (ClassNotFoundException unused2) {
                    HMSLog.i("HianalyticsExist", "In isHianalyticsExist, Failed to find class HmsHiAnalyticsUtils.");
                }
                if (z && !z2) {
                    c = true;
                }
                b = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hianalytics exist: ");
                sb.append(c);
                HMSLog.i("HianalyticsExist", StringBuilderCache.release(sb));
            }
        }
        return c;
    }
}
