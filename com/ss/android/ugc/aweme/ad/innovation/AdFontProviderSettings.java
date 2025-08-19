package com.ss.android.ugc.aweme.ad.innovation;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("ad_lynx_canvas_krypton_font_register")
/* loaded from: classes.dex */
public final class AdFontProviderSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AdFontProviderSettings$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ad.innovation.AdFontProviderSettings$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("ad_lynx_canvas_krypton_font_register", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.inn27.AdFontProviderSettings$enable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = AdFontProviderSettings.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
