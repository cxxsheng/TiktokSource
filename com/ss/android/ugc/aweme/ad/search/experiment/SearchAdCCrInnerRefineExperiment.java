package com.ss.android.ugc.aweme.ad.search.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("ad_enable_ccr_refine_inner")
/* loaded from: classes.dex */
public final class SearchAdCCrInnerRefineExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchAdCCrInnerRefineExperiment$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ad.search.experiment.SearchAdCCrInnerRefineExperiment$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "ad_enable_ccr_refine_inner", 31744, false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.sea.ex.SearchAdCCrInnerRefineExperiment$isEnable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = SearchAdCCrInnerRefineExperiment.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
