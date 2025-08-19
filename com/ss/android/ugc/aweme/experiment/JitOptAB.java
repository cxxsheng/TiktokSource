package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("jit_opt_exp")
/* loaded from: classes.dex */
public final class JitOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((JitOptAB$jitOptDelayTime$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.JitOptAB$jitOptDelayTime$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(Keva.getRepo("ab_repo_cold_boot").getInt("abmock_jit_opt_key", -1));
        }
    });

    @JvmStatic
    public static final void LIZ() {
        Keva.getRepo("ab_repo_cold_boot").storeInt("abmock_jit_opt_key", ABManager.getInstance().getIntValue(true, "jit_opt_exp", 31744, -1));
    }
}
