package com.ss.android.ugc.aweme.commercialize.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("enable_ad_page_open_fail_setting")
/* loaded from: classes.dex */
public final class AdPageOpenFailSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AdPageOpenFailSettings$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commercialize.ab.AdPageOpenFailSettings$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("enable_ad_page_open_fail_setting", true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ab.AdPageOpenFailSettings$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = AdPageOpenFailSettings.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
