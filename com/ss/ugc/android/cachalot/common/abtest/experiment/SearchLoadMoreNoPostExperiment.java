package com.ss.ugc.android.cachalot.common.abtest.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("search_load_more_no_post")
/* loaded from: classes.dex */
public final class SearchLoadMoreNoPostExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchLoadMoreNoPostExperiment$value$2) new Function0<Integer>() { // from class: com.ss.ugc.android.cachalot.common.abtest.experiment.SearchLoadMoreNoPostExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 1;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "search_load_more_no_post", 31744, 1);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.cac.com.ab.ex.SearchLoadMoreNoPostExperiment$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Integer.valueOf(intValue);
        }
    });
}
