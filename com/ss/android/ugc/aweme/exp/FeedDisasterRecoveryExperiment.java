package com.ss.android.ugc.aweme.exp;

import X.C01R3;
import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_disaster_recovery_config")
/* loaded from: classes.dex */
public final class FeedDisasterRecoveryExperiment {

    @Group(isDefault = true, value = "默认关闭")
    public static final C01R3 LIZ = new C01R3();
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;
    public static final int LIZLLL;

    static {
        boolean zLIZ;
        int iLIZLLL;
        Lazy lazy = LazyKt__LazyJVMKt.lazy((FeedDisasterRecoveryExperiment$expConfig$2) new Function0<C01R3>() { // from class: com.ss.android.ugc.aweme.exp.FeedDisasterRecoveryExperiment$expConfig$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C01R3 invoke() {
                return (C01R3) C385001Uv.LJ("ab_repo_cold_boot").LJII("feed_disaster_recovery_config", "com/ss/android/ugc/aweme/exp/FeedDisasterRecoveryExperiment", C01R3.class, FeedDisasterRecoveryExperiment.LIZ, "ExpGroup2");
            }
        });
        LIZIZ = lazy;
        C01R3 c01r3 = (C01R3) lazy.getValue();
        if (c01r3 != null) {
            zLIZ = c01r3.LIZ();
        } else {
            zLIZ = false;
        }
        LIZJ = zLIZ;
        C01R3 c01r32 = (C01R3) lazy.getValue();
        if (c01r32 != null) {
            iLIZLLL = c01r32.LIZLLL();
        } else {
            iLIZLLL = 24;
        }
        LIZLLL = iLIZLLL;
    }
}
