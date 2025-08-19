package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("jato_connect_manager_leak_opt")
/* loaded from: classes.dex */
public final class ConnectManagerLeakOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.ConnectManagerLeakOptAB$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = ConnectManagerLeakOptAB.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("jato_connect_manager_leak_opt", "com/ss/android/ugc/aweme/experiment/ConnectManagerLeakOptAB", "default", false));
        }
    });
}
