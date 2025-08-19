package com.ss.android.ugc.aweme.homepage.experiment;

import X.C2319031FjG;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("top_cover_opt")
/* loaded from: classes.dex */
public final class TopCoverOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((TopCoverOpt$type$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.homepage.experiment.TopCoverOpt$type$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue;
            if (C2319031FjG.LJ()) {
                intValue = 2;
            } else {
                intValue = ABManager.getInstance().getIntValue(true, "top_cover_opt", 31744, 0);
            }
            return Integer.valueOf(intValue);
        }
    });
}
