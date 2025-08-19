package com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("general_search_inner_rerank")
/* loaded from: classes.dex */
public final class MultiColumnInnerReRankExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MultiColumnInnerReRankExperiment$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MultiColumnInnerReRankExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "general_search_inner_rerank", 31744, 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ada.mutilcolumn.ex.MultiColumnInnerReRankExperiment$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Integer.valueOf(intValue);
        }
    });

    @JvmStatic
    public static final boolean LIZ() {
        Lazy lazy = LIZ;
        if (((Number) lazy.getValue()).intValue() == 1 || ((Number) lazy.getValue()).intValue() == 2) {
            return true;
        }
        return false;
    }
}
