package com.ss.android.ugc.aweme.experiment;

import X.C2319031FjG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("obj_cache_pool_size_ab")
/* loaded from: classes21.dex */
public final class ObjCachePoolSizeAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ObjCachePoolSizeAB$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.ObjCachePoolSizeAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int i;
            if (C2319031FjG.LJ()) {
                i = 134224143;
            } else if (C2319031FjG.LJFF()) {
                i = 134220936;
            } else {
                i = 6405;
                try {
                    i = Keva.getRepo("ab_repo_cold_boot").getInt("OBJ_CACHE_POOL_SIZE_AB", 6405);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.ObjCachePoolSizeAB$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    ALog.e("ObjCachePoolSizeAB", "ObjCachePoolSizeAB get value error ");
                }
            }
            return Integer.valueOf(i);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(761));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(760));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(762));
}
