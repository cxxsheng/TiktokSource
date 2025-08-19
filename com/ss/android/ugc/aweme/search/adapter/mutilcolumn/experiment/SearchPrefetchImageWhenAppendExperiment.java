package com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("search_prefetch_image_when_append")
/* loaded from: classes.dex */
public final class SearchPrefetchImageWhenAppendExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchPrefetchImageWhenAppendExperiment$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchPrefetchImageWhenAppendExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "search_prefetch_image_when_append", 31744, 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ada.mutilcolumn.ex.SearchPrefetchImageWhenAppendExperiment$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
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
