package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("AnrPssHighKillSelfAB")
/* loaded from: classes.dex */
public final class AnrPssHighKillSelfAB {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.AnrPssHighKillSelfAB$threshold$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy2 = AnrPssHighKillSelfAB.LIZ;
                return Integer.valueOf(c385001UvLJ.LIZJ(-1, "AnrPssHighKillSelfAB", "com/ss/android/ugc/aweme/experiment/AnrPssHighKillSelfAB", "ExpGroup2"));
            }
        });
        LIZ = lazy;
        if (((Number) lazy.getValue()).intValue() != -1 && ((Number) lazy.getValue()).intValue() > 1536) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
    }
}
