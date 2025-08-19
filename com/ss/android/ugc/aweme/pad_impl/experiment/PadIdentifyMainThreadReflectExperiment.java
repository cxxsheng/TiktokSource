package com.ss.android.ugc.aweme.pad_impl.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.deviceregister.DeviceRegisterManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringNumberConversionsKt;

@ABKey("pad_identify_main_thread_reflect_experiment")
/* loaded from: classes.dex */
public final class PadIdentifyMainThreadReflectExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PadIdentifyMainThreadReflectExperiment$deviceId$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.pad_impl.experiment.PadIdentifyMainThreadReflectExperiment$deviceId$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            long jLongValue;
            Long longOrNull;
            String deviceId = DeviceRegisterManager.getDeviceId();
            if (deviceId != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(deviceId)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            return Long.valueOf(jLongValue);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((PadIdentifyMainThreadReflectExperiment$config$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.pad_impl.experiment.PadIdentifyMainThreadReflectExperiment$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = PadIdentifyMainThreadReflectExperiment.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(100, "pad_identify_main_thread_reflect_experiment", "com/ss/android/ugc/aweme/pad_impl/experiment/PadIdentifyMainThreadReflectExperiment", "ExpGroup1"));
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((PadIdentifyMainThreadReflectExperiment$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.pad_impl.experiment.PadIdentifyMainThreadReflectExperiment$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z;
            Lazy lazy = PadIdentifyMainThreadReflectExperiment.LIZ;
            if (((Number) lazy.getValue()).longValue() <= 0) {
                return Boolean.TRUE;
            }
            if (((Number) PadIdentifyMainThreadReflectExperiment.LIZIZ.getValue()).intValue() >= 0 && ((Number) lazy.getValue()).longValue() % 100 <= ((Number) r2.getValue()).intValue()) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
}
