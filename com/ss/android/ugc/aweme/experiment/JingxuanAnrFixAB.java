package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("jingxuan_anr_fix")
/* loaded from: classes.dex */
public final class JingxuanAnrFixAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((JingxuanAnrFixAB$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.JingxuanAnrFixAB$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = JingxuanAnrFixAB.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("jingxuan_anr_fix", "com/ss/android/ugc/aweme/experiment/JingxuanAnrFixAB", "default", true));
        }
    });
}
