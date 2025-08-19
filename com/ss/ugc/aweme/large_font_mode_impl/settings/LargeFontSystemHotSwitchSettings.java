package com.ss.ugc.aweme.large_font_mode_impl.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("large_font_system_hot_switch")
/* loaded from: classes.dex */
public final class LargeFontSystemHotSwitchSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LargeFontSystemHotSwitchSettings$enable$2) new Function0<Boolean>() { // from class: com.ss.ugc.aweme.large_font_mode_impl.settings.LargeFontSystemHotSwitchSettings$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("large_font_system_hot_switch", false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.u.aw.lar.set1.LargeFontSystemHotSwitchSettings$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
