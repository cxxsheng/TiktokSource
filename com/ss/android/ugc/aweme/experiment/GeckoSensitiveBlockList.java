package com.ss.android.ugc.aweme.experiment;

import X.C363901Ms;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("gecko_resource_degradation_strategy")
/* loaded from: classes.dex */
public final class GeckoSensitiveBlockList {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((GeckoSensitiveBlockList$value$2) new Function0<C363901Ms>() { // from class: com.ss.android.ugc.aweme.experiment.GeckoSensitiveBlockList$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C363901Ms invoke() {
            try {
                return (C363901Ms) SettingsManager.getInstance().getValue("gecko_resource_degradation_strategy", C363901Ms.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.GeckoSensitiveBlockList$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
    });

    public static Integer LIZ() {
        C363901Ms c363901Ms = (C363901Ms) LIZ.getValue();
        if (c363901Ms != null) {
            return c363901Ms.LIZIZ();
        }
        return null;
    }
}
