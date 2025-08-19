package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("mem_sensitive_degradation_opt")
/* loaded from: classes.dex */
public final class MemSensitiveOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MemSensitiveOptAB$optOption$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.MemSensitiveOptAB$optOption$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "mem_sensitive_degradation_opt", 31744, true));
        }
    });
}
