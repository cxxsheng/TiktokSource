package com.ss.android.ugc.awemepushlib.experiments;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("push_uid_opt")
/* loaded from: classes.dex */
public final class PushUidOptExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PushUidOptExperiment$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.awemepushlib.experiments.PushUidOptExperiment$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = PushUidOptExperiment.LIZ;
            boolean z = false;
            if (c385001UvLJ.LIZJ(0, "push_uid_opt", "com/ss/android/ugc/awemepushlib/experiments/PushUidOptExperiment", "ExpGroup2") == 1) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });
}
