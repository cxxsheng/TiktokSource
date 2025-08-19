package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.feature.logicfeature;

import X.C01PH;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("fanta_estimate_score_config")
/* loaded from: classes.dex */
public final class EstimateScoreFeatureConfigAB {

    @Group(isDefault = true, value = "default")
    public static final C01PH LIZ = new C01PH(null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((EstimateScoreFeatureConfigAB$config$2) new Function0<C01PH>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.feature.logicfeature.EstimateScoreFeatureConfigAB$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C01PH invoke() {
            ABManager aBManager = ABManager.getInstance();
            C01PH c01ph = EstimateScoreFeatureConfigAB.LIZ;
            C01PH c01ph2 = (C01PH) aBManager.getValueSafely(true, "fanta_estimate_score_config", 31744, C01PH.class, c01ph);
            if (c01ph2 == null) {
                C01PH c01ph3 = EstimateScoreFeatureConfigAB.LIZ;
                return c01ph;
            }
            return c01ph2;
        }
    });
}
