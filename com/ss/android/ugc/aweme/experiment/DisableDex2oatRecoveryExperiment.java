package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("disable_dex2oat_recovery_option")
/* loaded from: classes.dex */
public final class DisableDex2oatRecoveryExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DisableDex2oatRecoveryExperiment$sValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.DisableDex2oatRecoveryExperiment$sValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "disable_dex2oat_recovery_option", 31744, 0));
        }
    });

    public static boolean LIZ() {
        long updateVersionCode = AppContextManager.INSTANCE.getUpdateVersionCode();
        Object value = DisableDex2oatExperiment.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        long j = ((Keva) value).getLong("last_recovery_version", 0L);
        if (j != 0 && j == updateVersionCode) {
            return true;
        }
        return false;
    }
}
