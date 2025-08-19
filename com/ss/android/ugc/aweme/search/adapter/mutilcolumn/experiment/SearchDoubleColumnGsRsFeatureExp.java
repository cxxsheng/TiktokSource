package com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("enable_keep_general_search_layout")
/* loaded from: classes.dex */
public final class SearchDoubleColumnGsRsFeatureExp {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy((SearchDoubleColumnGsRsFeatureExp$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchDoubleColumnGsRsFeatureExp$value$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = 0;
                try {
                    intValue = ABManager.getInstance().getIntValue(true, "enable_keep_general_search_layout", 31744, 0);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ada.mutilcolumn.ex.SearchDoubleColumnGsRsFeatureExp$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    Lazy lazy2 = SearchDoubleColumnGsRsFeatureExp.LIZ;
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
