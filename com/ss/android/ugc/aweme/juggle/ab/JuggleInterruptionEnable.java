package com.ss.android.ugc.aweme.juggle.ab;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("juggle_interruption_monitor_enable")
/* loaded from: classes.dex */
public final class JuggleInterruptionEnable {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((JuggleInterruptionEnable$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.juggle.ab.JuggleInterruptionEnable$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = JuggleInterruptionEnable.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("juggle_interruption_monitor_enable", "com/ss/android/ugc/aweme/juggle/ab/JuggleInterruptionEnable", "default", false));
        }
    });
}
