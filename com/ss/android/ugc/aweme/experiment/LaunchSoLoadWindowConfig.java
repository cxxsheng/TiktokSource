package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("launch_so_load_window_config")
/* loaded from: classes.dex */
public final class LaunchSoLoadWindowConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LaunchSoLoadWindowConfig$value$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.experiment.LaunchSoLoadWindowConfig$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("launch_so_load_monitor_repo");
            Lazy lazy = LaunchSoLoadWindowConfig.LIZ;
            return Long.valueOf(c385001UvLJ.LIZLLL(5150L, "launch_so_load_window_config", "com/ss/android/ugc/aweme/experiment/LaunchSoLoadWindowConfig", "default"));
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((LaunchSoLoadWindowConfig$windowBuffer$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.experiment.LaunchSoLoadWindowConfig$windowBuffer$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            return Long.valueOf(((Number) LaunchSoLoadWindowConfig.LIZ.getValue()).longValue() >>> 10);
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((LaunchSoLoadWindowConfig$windowSize$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.experiment.LaunchSoLoadWindowConfig$windowSize$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            return Long.valueOf(((Number) LaunchSoLoadWindowConfig.LIZ.getValue()).longValue() & 1023);
        }
    });
}
