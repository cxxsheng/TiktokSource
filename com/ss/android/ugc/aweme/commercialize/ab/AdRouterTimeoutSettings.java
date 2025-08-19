package com.ss.android.ugc.aweme.commercialize.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("ad_router_timeout")
/* loaded from: classes.dex */
public final class AdRouterTimeoutSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AdRouterTimeoutSettings$timeout$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.commercialize.ab.AdRouterTimeoutSettings$timeout$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            try {
                intValue = SettingsManager.getInstance().getIntValue("ad_router_timeout", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ab.AdRouterTimeoutSettings$timeout$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = AdRouterTimeoutSettings.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });
}
