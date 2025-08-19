package com.ss.android.ugc.aweme.commercialize.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("ad_open_browser_jsb_settings")
/* loaded from: classes.dex */
public final class AdOpenBrowserJsbSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AdOpenBrowserJsbSettings$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commercialize.ab.AdOpenBrowserJsbSettings$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("ad_open_browser_jsb_settings", true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ab.AdOpenBrowserJsbSettings$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = AdOpenBrowserJsbSettings.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
