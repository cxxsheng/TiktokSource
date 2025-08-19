package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("fix_fail_condition")
/* loaded from: classes.dex */
public final class FixFailCondition {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FixFailCondition$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.FixFailCondition$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = FixFailCondition.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("fix_fail_condition", "com/ss/android/ugc/aweme/experiment/FixFailCondition", "default", false));
        }
    });
}
