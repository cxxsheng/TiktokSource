package com.ss.android.ugc.aweme.ad.feed.twist.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("disable_topview_twist_unregister_when_not_splash")
/* loaded from: classes.dex */
public final class DisableTopViewTwistUnregisterWhenNotSplashSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DisableTopViewTwistUnregisterWhenNotSplashSettings$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ad.feed.twist.settings.DisableTopViewTwistUnregisterWhenNotSplashSettings$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            boolean zBooleanValue = false;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("disable_topview_twist_unregister_when_not_splash", false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.f.twist.set1.DisableTopViewTwistUnregisterWhenNotSplashSettings$isEnable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Boolean bool = (Boolean) objCreateFailure;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                Lazy lazy = DisableTopViewTwistUnregisterWhenNotSplashSettings.LIZ;
            }
            return Boolean.valueOf(zBooleanValue);
        }
    });
}
