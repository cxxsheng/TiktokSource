package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("receiver_leak_fix_v1")
/* loaded from: classes.dex */
public final class ReceiverLeakFixExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.ReceiverLeakFixExperiment$abEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "receiver_leak_fix_v1", 31744, false));
        }
    });
}
