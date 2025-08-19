package com.ss.android.ugc.aweme.launch;

import X.InterfaceC909103aA;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.aweme.dito.config.AwemeDitoSettings;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.interceptor.IPrefetchInterceptorService;
import com.ss.android.ugc.aweme.interceptor.PrefetchInterceptorServiceImpl;
import com.ss.android.ugc.aweme.interceptor.strategy.ILifeServiceUseTrace;
import com.ss.android.ugc.aweme.interceptor.strategy.LifeServiceUseTraceCore;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PoiLynxPreloadTask extends BasePoiLynxPreloadTask {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.03a8] */
    @Override // com.ss.android.ugc.aweme.launch.BasePoiLynxPreloadTask, com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Object objCreateFailure;
        IPrefetchInterceptorService iPrefetchInterceptorServiceLIZLLL;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lau.PoiLynxPreloadTask", "initPrefetchInterceptor", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (AwemeDitoSettings.LIZ().getPrefetchInterceptorEnable()) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPrefetchInterceptorService.class, false);
            if (serviceFromMap != null) {
                iPrefetchInterceptorServiceLIZLLL = (IPrefetchInterceptorService) serviceFromMap;
            } else {
                iPrefetchInterceptorServiceLIZLLL = PrefetchInterceptorServiceImpl.LIZLLL();
            }
            if (iPrefetchInterceptorServiceLIZLLL == 0) {
                objCreateFailure = null;
            } else {
                iPrefetchInterceptorServiceLIZLLL.LIZIZ(new InterfaceC909103aA() { // from class: X.03a8
                    @Override // X.InterfaceC909103aA
                    public final boolean intercept(String schema, Map map) {
                        Object objCreateFailure2;
                        ILifeServiceUseTrace iLifeServiceUseTraceLIZJ;
                        long jLIZ;
                        Object obj;
                        Number number;
                        int iIntValue;
                        Intrinsics.checkNotNullParameter(schema, "schema");
                        try {
                            Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(ILifeServiceUseTrace.class, false);
                            if (serviceFromMap2 != null) {
                                iLifeServiceUseTraceLIZJ = (ILifeServiceUseTrace) serviceFromMap2;
                            } else {
                                iLifeServiceUseTraceLIZJ = LifeServiceUseTraceCore.LIZJ();
                            }
                            if (iLifeServiceUseTraceLIZJ != null) {
                                jLIZ = iLifeServiceUseTraceLIZJ.LIZ();
                            } else {
                                jLIZ = Keva.getRepo("life_service_use_trace").getLong("last_use_ts", 0L);
                            }
                            obj = null;
                            if (map != null) {
                                obj = map.get("interval");
                            }
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.int2.str.LifeServiceUseIntervalPrefetchStrategy", "int", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        if (!(obj instanceof Number) || (number = (Number) obj) == null || (iIntValue = number.intValue()) <= 0) {
                            return false;
                        }
                        long jCurrentTimeMillis = (System.currentTimeMillis() - jLIZ) / 86400000;
                        if (jCurrentTimeMillis > iIntValue) {
                            ALog.w("LifeServiceUseInterval", "===>schema: " + schema + " is intercepted,lastUseInterval:" + jCurrentTimeMillis + ",interval:" + iIntValue);
                            return true;
                        }
                        objCreateFailure2 = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure2);
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                        if (thM1869exceptionOrNullimpl != null) {
                            Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
                        }
                        return false;
                    }
                });
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
            }
        }
        super.run(context);
    }
}
