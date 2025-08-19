package com.ss.android.ugc.aweme.ab;

import X.C2319031FjG;
import X.C385001Uv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("alog_async_opt_1")
/* loaded from: classes.dex */
public final class ALogMainAsyncOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ALogMainAsyncOptAB$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.ab.ALogMainAsyncOptAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int iLIZJ;
            if (C2319031FjG.LJ()) {
                iLIZJ = 6;
            } else {
                iLIZJ = 0;
                try {
                    C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                    Lazy lazy = ALogMainAsyncOptAB.LIZ;
                    iLIZJ = c385001UvLJ.LIZJ(0, "alog_async_opt_1", "com/ss/android/ugc/aweme/ab/ALogMainAsyncOptAB", "ExpGroup1");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ab.ALogMainAsyncOptAB$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            return Integer.valueOf(iLIZJ);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ALogMainAsyncOptAB$isOptPostAsync$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ab.ALogMainAsyncOptAB$isOptPostAsync$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z;
            if ((((Number) ALogMainAsyncOptAB.LIZ.getValue()).intValue() & 4) != 0) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((ALogMainAsyncOptAB$isOptLegoThread$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ab.ALogMainAsyncOptAB$isOptLegoThread$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z;
            if ((((Number) ALogMainAsyncOptAB.LIZ.getValue()).intValue() & 8) != 0) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
}
