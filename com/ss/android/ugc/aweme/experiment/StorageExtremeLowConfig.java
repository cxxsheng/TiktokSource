package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("gecko_extreme_low_storage_switch")
/* loaded from: classes.dex */
public final class StorageExtremeLowConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((StorageExtremeLowConfig$optOption$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.StorageExtremeLowConfig$optOption$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "gecko_extreme_low_storage_switch", 31744, true));
        }
    });
}
