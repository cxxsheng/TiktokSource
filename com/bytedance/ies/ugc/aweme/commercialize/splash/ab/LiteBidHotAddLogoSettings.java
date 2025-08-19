package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("bda_splash_hot_add_logo_disable")
/* loaded from: classes.dex */
public final class LiteBidHotAddLogoSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LiteBidHotAddLogoSettings$disAbleAddDouyinLogo$2) new Function0<Boolean>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.ab.LiteBidHotAddLogoSettings$disAbleAddDouyinLogo$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("bda_splash_hot_add_logo_disable", false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.ab.LiteBidHotAddLogoSettings$disAbleAddDouyinLogo$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                Lazy lazy = LiteBidHotAddLogoSettings.LIZ;
                objCreateFailure = Boolean.FALSE;
            }
            return (Boolean) objCreateFailure;
        }
    });
}
