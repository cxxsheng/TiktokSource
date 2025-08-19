package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("ANRSnapBoostOptAB_blacklist")
/* loaded from: classes.dex */
public final class AnrSnapBoostDisableOptBlackListAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<String>() { // from class: com.ss.android.ugc.aweme.experiment.AnrSnapBoostDisableOptBlackListAB$blacklistStr$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = AnrSnapBoostDisableOptBlackListAB.LIZ;
            return c385001UvLJ.LJFF("ANRSnapBoostOptAB_blacklist", "com/ss/android/ugc/aweme/experiment/AnrSnapBoostDisableOptBlackListAB", "", "default");
        }
    });
}
