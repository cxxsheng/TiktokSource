package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("applog_pre_filter_opt")
/* loaded from: classes.dex */
public final class ApplogPreFilterOptExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.ApplogPreFilterOptExperiment$statue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(Keva.getRepo("ab_repo_cold_boot").getInt("applog_pre_filter_opt_key", 0));
        }
    });

    @JvmStatic
    public static final void LIZ() {
        Keva.getRepo("ab_repo_cold_boot").storeInt("applog_pre_filter_opt_key", ABManager.getInstance().getIntValue(true, "applog_pre_filter_opt", 31744, 0));
    }
}
