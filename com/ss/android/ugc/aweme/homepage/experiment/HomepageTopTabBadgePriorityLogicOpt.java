package com.ss.android.ugc.aweme.homepage.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("homepage_top_tab_badge_priority_logic_opt")
/* loaded from: classes.dex */
public final class HomepageTopTabBadgePriorityLogicOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.homepage.experiment.HomepageTopTabBadgePriorityLogicOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "homepage_top_tab_badge_priority_logic_opt", 31744, 0));
        }
    });
}
