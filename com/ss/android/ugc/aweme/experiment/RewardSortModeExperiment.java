package com.ss.android.ugc.aweme.experiment;

import X.C01KU;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("share_panel_reward_sort")
/* loaded from: classes.dex */
public final class RewardSortModeExperiment {

    @Group(isDefault = true, value = "默认，保持原始顺序")
    public static final C01KU LIZ = new C01KU(0, "", "");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((RewardSortModeExperiment$value$2) new Function0<C01KU>() { // from class: com.ss.android.ugc.aweme.experiment.RewardSortModeExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C01KU invoke() {
            ABManager aBManager = ABManager.getInstance();
            C01KU c01ku = RewardSortModeExperiment.LIZ;
            C01KU c01ku2 = (C01KU) aBManager.getValueSafely(true, "share_panel_reward_sort", 31744, C01KU.class, c01ku);
            if (c01ku2 != null) {
                return c01ku2;
            }
            return c01ku;
        }
    });
}
