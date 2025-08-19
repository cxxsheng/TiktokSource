package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("merge_search_common_card_class")
/* loaded from: classes.dex */
public final class MergeSearchCommonCardExperiment {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy((MergeSearchCommonCardExperiment$config$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.search.abtest.experiment.MergeSearchCommonCardExperiment$config$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue;
                try {
                    intValue = ABManager.getInstance().getIntValue(true, "merge_search_common_card_class", 31744, 1);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ab.ex.MergeSearchCommonCardExperiment$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    Lazy lazy2 = MergeSearchCommonCardExperiment.LIZ;
                    intValue = 0;
                }
                return Integer.valueOf(intValue);
            }
        });
        LIZ = lazy;
        int iIntValue = ((Number) lazy.getValue()).intValue();
        boolean z = true;
        if (iIntValue != 1) {
            z = false;
        }
        LIZIZ = z;
    }
}
