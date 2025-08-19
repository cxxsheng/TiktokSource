package com.ss.android.ugc.aweme.lite.dylite_assistant.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("douyin_assistant_query_show_experiment")
/* loaded from: classes.dex */
public final class DyAssistantQueryShowExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DyAssistantQueryShowExperiment$abValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.lite.dylite_assistant.exp.DyAssistantQueryShowExperiment$abValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "douyin_assistant_query_show_experiment", 31744, 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lit.dyl.exp1.DyAssistantQueryShowExperiment$abValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Integer.valueOf(intValue);
        }
    });

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
