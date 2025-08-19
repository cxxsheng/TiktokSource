package com.bytedance.ies.security.deeplink;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("deeplink_lynx_fallback_seclink_switch")
/* loaded from: classes.dex */
public final class LynxFallbackUrlSecLinkSwitch {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LynxFallbackUrlSecLinkSwitch$ENABLE$2) new Function0<Boolean>() { // from class: com.bytedance.ies.security.deeplink.LynxFallbackUrlSecLinkSwitch$ENABLE$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("deeplink_lynx_fallback_seclink_switch", true));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.sec.dee.LynxFallbackUrlSecLinkSwitch$ENABLE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Lazy lazy = LynxFallbackUrlSecLinkSwitch.LIZ;
            Boolean bool = Boolean.TRUE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            return (Boolean) objCreateFailure;
        }
    });
}
