package com.ss.android.ugc.aweme.commercialize.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("profile_page_popup_webpage_settings")
/* loaded from: classes.dex */
public final class ProfilePagePopuoWebPageSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ProfilePagePopuoWebPageSettings$enableWhenFromButtonOrDesc$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commercialize.settings.ProfilePagePopuoWebPageSettings$enableWhenFromButtonOrDesc$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("profile_page_popup_webpage_settings", false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.set1.ProfilePagePopuoWebPageSettings$enableWhenFromButtonOrDesc$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                Lazy lazy = ProfilePagePopuoWebPageSettings.LIZ;
                objCreateFailure = Boolean.FALSE;
            }
            return (Boolean) objCreateFailure;
        }
    });
}
