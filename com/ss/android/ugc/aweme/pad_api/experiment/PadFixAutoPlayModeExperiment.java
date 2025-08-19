package com.ss.android.ugc.aweme.pad_api.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("pad_fix_auto_play_mode")
/* loaded from: classes.dex */
public final class PadFixAutoPlayModeExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PadFixAutoPlayModeExperiment$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.pad_api.experiment.PadFixAutoPlayModeExperiment$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = PadFixAutoPlayModeExperiment.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("pad_fix_auto_play_mode", "com/ss/android/ugc/aweme/pad_api/experiment/PadFixAutoPlayModeExperiment", "default", true));
        }
    });
}
