package com.ss.android.ugc.aweme.live_ad.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("live_lynx_landing_replace_bullet_container")
/* loaded from: classes.dex */
public final class LiveLynxLandingReplaceBulletContainerSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LiveLynxLandingReplaceBulletContainerSettings$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.live_ad.settings.LiveLynxLandingReplaceBulletContainerSettings$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("live_lynx_landing_replace_bullet_container", false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.liv9.set1.LiveLynxLandingReplaceBulletContainerSettings$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                Lazy lazy = LiveLynxLandingReplaceBulletContainerSettings.LIZ;
                objCreateFailure = Boolean.FALSE;
            }
            return (Boolean) objCreateFailure;
        }
    });
}
