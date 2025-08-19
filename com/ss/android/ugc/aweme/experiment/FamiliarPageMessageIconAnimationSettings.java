package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("familiarPage_message_animation_settings")
/* loaded from: classes.dex */
public final class FamiliarPageMessageIconAnimationSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FamiliarPageMessageIconAnimationSettings$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.FamiliarPageMessageIconAnimationSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 1000;
            try {
                intValue = SettingsManager.getInstance().getIntValue("familiarPage_message_animation_settings", 1000);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.FamiliarPageMessageIconAnimationSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Integer.valueOf(intValue);
        }
    });
}
