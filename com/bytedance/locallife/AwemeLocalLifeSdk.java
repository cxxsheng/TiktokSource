package com.bytedance.locallife;

import X.InterfaceC1016610cS8;
import X.InterfaceC1492840oqF;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.locallife.host.ILifeBulletService;
import com.bytedance.locallife.host.ILifeLiveHostService;
import com.bytedance.locallife.sdk.LocalLifeSdk;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AwemeLocalLifeSdk {
    @JvmStatic
    public static final void LIZ() {
        Object objCreateFailure;
        boolean z = LocalLifeSdk.LIZ;
        if (LocalLifeSdk.LIZIZ) {
            return;
        }
        try {
            LIZIZ();
            ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
            LifeServiceManager.LIZJ = new InterfaceC1016610cS8() { // from class: X.0cS9
                @Override // X.InterfaceC1016610cS8
                public final void LIZ(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    CrashlyticsWrapper.logException(e);
                    Ensure.ensureNotReachHere(e, "AwemeLocalLifeSdk");
                }
            };
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.awe96", "in", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ALog.e("AwemeLocalLifeSdk", "init exception", thM1869exceptionOrNullimpl);
            Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl, "AwemeLocalLifeSdk");
        }
    }

    public static void LIZIZ() {
        boolean z = LocalLifeSdk.LIZ;
        AFLambdaS340S0000000_42 baseBlock = AFLambdaS340S0000000_42.get$arr$(40);
        AFLambdaS340S0000000_42 totalBlock = AFLambdaS340S0000000_42.get$arr$(41);
        Intrinsics.checkNotNullParameter(baseBlock, "baseBlock");
        Intrinsics.checkNotNullParameter(totalBlock, "totalBlock");
        if (!LocalLifeSdk.LIZIZ) {
            synchronized (LocalLifeSdk.class) {
                if (LocalLifeSdk.LIZIZ) {
                    return;
                }
                if (!LocalLifeSdk.LIZ) {
                    LocalLifeSdk.LIZ(baseBlock, totalBlock);
                    LocalLifeSdk.LIZ = true;
                }
                Function0<Unit> function0 = LocalLifeSdk.LIZJ;
                if (function0 != null) {
                    function0.invoke();
                }
                ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
                ((ILifeLiveHostService) LifeServiceManager.LIZ(ILifeLiveHostService.class)).initialize();
                ((ILifeBulletService) LifeServiceManager.LIZ(ILifeBulletService.class)).initializeCrossPlatform();
                ((InterfaceC1492840oqF) LifeServiceManager.LIZ(InterfaceC1492840oqF.class)).init();
                LocalLifeSdk.LIZIZ = true;
            }
        }
    }
}
