package com.ss.android.ugc.aweme.deeplink.ab.link_proxy;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("ug_link_proxy_timeout")
/* loaded from: classes.dex */
public final class UGLinkProxyTimeoutSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((UGLinkProxyTimeoutSettings$count$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.deeplink.ab.link_proxy.UGLinkProxyTimeoutSettings$count$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Integer.valueOf(SettingsManager.getInstance().getIntValue("ug_link_proxy_timeout", 2));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.ab.link_proxy.UGLinkProxyTimeoutSettings$count$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                Lazy lazy = UGLinkProxyTimeoutSettings.LIZ;
                objCreateFailure = 2;
            }
            return (Integer) objCreateFailure;
        }
    });
}
