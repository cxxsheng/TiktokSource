package com.bytedance.ies.ugc.nunki.pythia;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_module_degrade_pythia_opt_ab")
/* loaded from: classes.dex */
public final class FeedModuleDegradePythiaOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedModuleDegradePythiaOptAB$isEnabled$2) new Function0<Boolean>() { // from class: com.bytedance.ies.ugc.nunki.pythia.FeedModuleDegradePythiaOptAB$isEnabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = FeedModuleDegradePythiaOptAB.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("feed_module_degrade_pythia_opt_ab", "com/bytedance/ies/ugc/nunki/pythia/FeedModuleDegradePythiaOptAB", "default", false));
        }
    });
}
