package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.experiment.MemLowConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class MemLowConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(749));

    @ABKey("mem_server_ttwebview_switch")
    public static final class MemoryTTWebviewSwitch {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(748));
    }

    @NoCache
    @ABKey("mem_sensitive_ttwebview_opt_v2")
    /* loaded from: classes.dex */
    public static final class MemoryTTWebviewSensitive {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MemLowConfig$MemoryTTWebviewSensitive$optOption$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.MemLowConfig$MemoryTTWebviewSensitive$optOption$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                C385001Uv c385001Uv = new C385001Uv("ab_repo_cold_boot", true);
                Lazy lazy = MemLowConfig.MemoryTTWebviewSensitive.LIZ;
                return Integer.valueOf(c385001Uv.LIZJ(0, "mem_sensitive_ttwebview_opt_v2", "com/ss/android/ugc/aweme/experiment/MemLowConfig$MemoryTTWebviewSensitive", "default"));
            }
        });

        public static final int LIZ() {
            return ((Number) LIZ.getValue()).intValue();
        }
    }

    public static Keva LIZ() {
        return (Keva) LIZ.getValue();
    }
}
