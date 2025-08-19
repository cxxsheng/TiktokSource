package com.bytedance.android.livesdk.notification.multilink;

import X.C442650HHg;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class MultiLinkCaptureNotificationManager {
    public static final Lazy<MultiLinkCaptureNotificationManager> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(444));
    public final Context LIZ;

    public MultiLinkCaptureNotificationManager() {
        Application applicationLIZ = C442650HHg.LIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
        this.LIZ = applicationLIZ;
    }

    public static void LIZ(Context context, Intent intent) {
        if (context == null) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                context.startForegroundService(intent);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.no.mul3.mul97", "stsersaf1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
