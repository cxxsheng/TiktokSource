package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;

@ABKey("hp_priority_to_show_latter_tab")
/* loaded from: classes.dex */
public final class HpPriorityToShowLatterTab {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((HpPriorityToShowLatterTab$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.HpPriorityToShowLatterTab$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue;
            int i = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "hp_priority_to_show_latter_tab", 31744, 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.HpPriorityToShowLatterTab$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                intValue = 0;
            }
            if (ArraysKt___ArraysKt.contains(new Integer[]{0, 1, 2, 3}, Integer.valueOf(intValue))) {
                i = intValue;
            }
            return Integer.valueOf(i);
        }
    });

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZIZ() {
        if (LIZ() != 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if (LIZ() == 3) {
            return true;
        }
        return false;
    }
}
