package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("splash_ad_compliance_area_settings")
/* loaded from: classes.dex */
public final class SplashAdComplianceAreaSettings {

    @Group(isDefault = true)
    public static final boolean DEFAULT = true;
    public static final SplashAdComplianceAreaSettings INSTANCE = new SplashAdComplianceAreaSettings();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy((SplashAdComplianceAreaSettings$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.model.SplashAdComplianceAreaSettings$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("splash_ad_compliance_area_settings", true));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.SplashAdComplianceAreaSettings$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            return (Boolean) objCreateFailure;
        }
    });

    public static boolean LIZ() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
