package com.bytedance.timon_monitor_impl.basicpipline;

import X.C0ITF;
import X.C1246130iQK;
import X.C444301hO;
import android.app.Application;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timonbase.TMEnv;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

/* loaded from: classes14.dex */
public final class BasicSkipFilterSystem implements TimonSystem {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(154));

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "BasicSkipFilterSystem";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
        if (c0itfLIZLLL != null) {
            C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZLLL;
            Application application = TMEnv.LJ;
            if (application != null && LIZ(c1246130iQK, application)) {
                return false;
            }
            return true;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity timonEntity) {
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
        if (c0itfLIZLLL != null) {
            C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZLLL;
            Application application = TMEnv.LJ;
            if (application != null && LIZ(c1246130iQK, application)) {
                return false;
            }
            return true;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
    }

    public final boolean LIZ(C1246130iQK c1246130iQK, Application application) {
        boolean z = false;
        try {
            C444301hO c444301hO = (C444301hO) this.LIZ.getValue();
            int iLIZ = c1246130iQK.LIZ();
            Object[] objArr = c1246130iQK.f;
            c444301hO.getClass();
            while (true) {
                z = false;
                for (Map map : C444301hO.LIZ(iLIZ, objArr)) {
                    try {
                        if (!z) {
                            C444301hO c444301hO2 = (C444301hO) this.LIZ.getValue();
                            int iLIZ2 = c1246130iQK.LIZ();
                            c444301hO2.getClass();
                            if (C444301hO.LIZIZ(application, iLIZ2, map)) {
                            }
                        }
                        z = true;
                    } catch (Throwable th) {
                        th = th;
                        CatcherTrace.reportThrowable(th, "c.b.timon_monitor_impl.basicpipline.BasicSkipFilterSystem", "doEventSkip", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        return z;
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
                return z;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
