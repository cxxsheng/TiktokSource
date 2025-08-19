package com.ss.ugc.aweme.large_font_mode_impl.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LaunchCostOptAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("large_font_comment_hot_switch_adapt")
/* loaded from: classes.dex */
public final class LargeFontCommentHotSwitchAdaptSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LargeFontCommentHotSwitchAdaptSettings$valueFromKeva$2) new Function0<Boolean>() { // from class: com.ss.ugc.aweme.large_font_mode_impl.settings.LargeFontCommentHotSwitchAdaptSettings$valueFromKeva$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(LaunchCostOptAB.LIZ("key_large_font_comment", true));
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((LargeFontCommentHotSwitchAdaptSettings$enable$2) new Function0<Boolean>() { // from class: com.ss.ugc.aweme.large_font_mode_impl.settings.LargeFontCommentHotSwitchAdaptSettings$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("large_font_comment_hot_switch_adapt", true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.u.aw.lar.set1.LargeFontCommentHotSwitchAdaptSettings$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                booleanValue = false;
            }
            return Boolean.valueOf(booleanValue);
        }
    });

    public static boolean LIZ() {
        if ((((Number) LaunchCostOptAB.LIZ.getValue()).intValue() & 1) > 0) {
            return ((Boolean) LIZ.getValue()).booleanValue();
        }
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }
}
