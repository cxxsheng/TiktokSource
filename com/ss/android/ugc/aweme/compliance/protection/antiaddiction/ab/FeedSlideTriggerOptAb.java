package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("elder_mode_dialog_trigger_opt_ab_v2")
/* loaded from: classes.dex */
public final class FeedSlideTriggerOptAb {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab.FeedSlideTriggerOptAb$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = FeedSlideTriggerOptAb.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "elder_mode_dialog_trigger_opt_ab_v2", "com/ss/android/ugc/aweme/compliance/protection/antiaddiction/ab/FeedSlideTriggerOptAb", "ExpGroup2"));
        }
    });
}
