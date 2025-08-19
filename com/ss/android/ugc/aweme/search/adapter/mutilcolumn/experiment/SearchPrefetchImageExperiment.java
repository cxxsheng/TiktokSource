package com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("search_prefetch_image")
/* loaded from: classes.dex */
public final class SearchPrefetchImageExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchPrefetchImageExperiment$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchPrefetchImageExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "search_prefetch_image", 31744, 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ada.mutilcolumn.ex.SearchPrefetchImageExperiment$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Integer.valueOf(intValue);
        }
    });

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
