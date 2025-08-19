package com.ss.android.ugc.aweme.basic.experiment.manage;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("groupon_container_saas_experiment")
/* loaded from: classes.dex */
public final class GrouponContainerSaasExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((GrouponContainerSaasExperiment$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.basic.experiment.manage.GrouponContainerSaasExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "groupon_container_saas_experiment", 31744, false));
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
