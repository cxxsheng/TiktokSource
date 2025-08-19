package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("helios_method_invoke_opt")
/* loaded from: classes.dex */
public final class HeilosInvokeOptExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.HeilosInvokeOptExperiment$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(Keva.getRepo("ab_repo_cold_boot").getBoolean("helios_method_invoke_opt_key", false));
        }
    });

    @JvmStatic
    public static final void LIZ() {
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("helios_method_invoke_opt_key", ABManager.getInstance().getBooleanValue(true, "helios_method_invoke_opt", 31744, false));
    }
}
