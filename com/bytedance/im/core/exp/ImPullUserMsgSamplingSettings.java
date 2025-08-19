package com.bytedance.im.core.exp;

import X.InterfaceC20412614nJ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.ab_settings.ABSettingsValueMemoryCache;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImPullUserMsgSamplingSettings {
    static {
        new ImPullUserMsgSamplingSettings();
    }

    @JvmStatic
    public static final double LIZ(IMSdkContext context) {
        double d;
        double dLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.isPigeon()) {
            d = 0.0d;
        } else {
            d = 0.001d;
        }
        ABSettingsManager.LIZ.getClass();
        try {
            ABSettingsValueMemoryCache aBSettingsCache = context.getABSettingsCache();
            aBSettingsCache.getClass();
            Double d2 = aBSettingsCache.LIZJ.get("im_pull_user_msg_sampling");
            if (d2 != null) {
                return d2.doubleValue();
            }
            InterfaceC20412614nJ aBSettingsDepend = context.getABSettingsDepend();
            if (aBSettingsDepend != null) {
                dLIZIZ = aBSettingsDepend.LIZIZ(d);
            } else {
                dLIZIZ = d;
            }
            ABSettingsValueMemoryCache aBSettingsCache2 = context.getABSettingsCache();
            aBSettingsCache2.getClass();
            aBSettingsCache2.LIZJ.put("im_pull_user_msg_sampling", Double.valueOf(dLIZIZ));
            return dLIZIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.ab_.abs9", "gdou1va", "java/lang/Throwable", ProfileManager.VERSION);
            return d;
        }
    }
}
