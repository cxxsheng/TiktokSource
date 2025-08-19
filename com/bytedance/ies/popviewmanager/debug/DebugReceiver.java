package com.bytedance.ies.popviewmanager.debug;

import X.C19527511Li;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class DebugReceiver {
    public static final /* synthetic */ int LIZ = 0;

    public static final class Companion {
        public static String LIZ(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                return context.getResources().getString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0).applicationInfo.labelRes);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.popviewmanager.deb.DebugReceiver$Companion", "appName", "java/lang/Exception", ProfileManager.VERSION);
                C19527511Li.LIZ(new ALambdaS832S0100000_1(e, 69));
                return null;
            }
        }
    }
}
