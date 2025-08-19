package com.ss.android.ugc.aweme.degrade.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("bg_to_bootfinish_restore")
/* loaded from: classes.dex */
public final class BgToBootFinishTaskRestoreAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((BgToBootFinishTaskRestoreAB$isEnabled$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.degrade.experiment.BgToBootFinishTaskRestoreAB$isEnabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = BgToBootFinishTaskRestoreAB.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("bg_to_bootfinish_restore", "com/ss/android/ugc/aweme/degrade/experiment/BgToBootFinishTaskRestoreAB", "default", false));
        }
    });
}
