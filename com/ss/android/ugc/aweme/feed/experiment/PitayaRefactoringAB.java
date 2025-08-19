package com.ss.android.ugc.aweme.feed.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("enable_pitaya_opt")
/* loaded from: classes.dex */
public final class PitayaRefactoringAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PitayaRefactoringAB$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.experiment.PitayaRefactoringAB$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = PitayaRefactoringAB.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("enable_pitaya_opt", "com/ss/android/ugc/aweme/feed/experiment/PitayaRefactoringAB", "ExpGroup1", false));
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
