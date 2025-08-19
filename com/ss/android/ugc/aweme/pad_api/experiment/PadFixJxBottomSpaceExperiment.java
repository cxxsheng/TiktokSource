package com.ss.android.ugc.aweme.pad_api.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("fix_jx_bottom_space")
/* loaded from: classes.dex */
public final class PadFixJxBottomSpaceExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PadFixJxBottomSpaceExperiment$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.pad_api.experiment.PadFixJxBottomSpaceExperiment$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = false;
            if (IPadCommonServiceDelegate.INSTANCE.isPad() && ABManager.getInstance().getBooleanValue(true, "fix_jx_bottom_space", 31744, false)) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });
}
