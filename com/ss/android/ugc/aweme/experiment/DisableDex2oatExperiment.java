package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("force_disable_dex2oat")
/* loaded from: classes.dex */
public final class DisableDex2oatExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DisableDex2oatExperiment$sValue$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.DisableDex2oatExperiment$sValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object value = DisableDex2oatExperiment.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return Boolean.valueOf(((Keva) value).getBoolean("force_disable_dex2oat", false));
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((DisableDex2oatExperiment$sRepo$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.experiment.DisableDex2oatExperiment$sRepo$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return Keva.getRepo("dex2oat_config_repo");
        }
    });

    public static void LIZ() {
        Keva.getRepo("dex2oat_config_repo").storeBoolean("force_disable_dex2oat", ABManager.getInstance().getBooleanValue(true, "force_disable_dex2oat", 31744, false));
    }
}
