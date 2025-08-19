package com.ss.android.ugc.pendant.core;

import X.AbstractC1127610fLA;
import X.C1102220egD;
import X.C1127840fLX;
import X.C1129000fNP;
import X.C1129010fNQ;
import X.C1129030fNS;
import X.C1129110fNa;
import X.C1129130fNc;
import X.InterfaceC1126520fJP;
import X.InterfaceC1128170fM4;
import X.InterfaceC1129050fNU;
import android.graphics.PointF;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.core.manager.FloatLayerScheduler;
import com.ss.android.ugc.pendant.core.model.FloatLayerState;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FloatLayerServiceImpl implements FloatLayerService {
    public static volatile FloatLayerServiceImpl LIZ;

    public static FloatLayerServiceImpl LJII() {
        if (LIZ == null) {
            synchronized (FloatLayerServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FloatLayerServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.pendant.core.FloatLayerService
    public final void LJ() {
        FloatLayerScheduler floatLayerScheduler = FloatLayerScheduler.a;
        FloatLayerScheduler.LJIIIIZZ(FloatLayerScheduler.k);
    }

    @Override // com.ss.android.ugc.pendant.core.FloatLayerService
    public final void initService() {
        C1127840fLX.LIZJ(false);
    }

    @Override // com.ss.android.ugc.pendant.core.FloatLayerService
    public final PointF LIZIZ() {
        return (PointF) ((LinkedHashMap) C1129110fNa.LIZ).get("pendant");
    }

    public static FloatLayerService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(FloatLayerService.class, false);
        if (serviceFromMap != null) {
            return (FloatLayerService) serviceFromMap;
        }
        return LJII();
    }

    @Override // com.ss.android.ugc.pendant.core.FloatLayerService
    public final void LIZLLL(String floatName) {
        Intrinsics.checkNotNullParameter(floatName, "floatName");
        FloatLayerScheduler floatLayerScheduler = FloatLayerScheduler.a;
        final String strLIZ = C1129030fNS.LIZ("pendant", floatName);
        if (floatName.length() != 0) {
            if (((LinkedHashMap) C1129030fNS.LIZ).get(C1129030fNS.LIZ("pendant", floatName)) != null) {
                try {
                    TransmitHandler transmitHandler = FloatLayerScheduler.i;
                    transmitHandler.post(new Runnable() { // from class: X.0fNi
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String id = strLIZ;
                            Intrinsics.checkNotNullParameter(id, "id");
                            C1129010fNQ.LIZ.remove(id);
                            C1129010fNQ.LIZIZ.remove(id);
                            String id2 = strLIZ;
                            Intrinsics.checkNotNullParameter(id2, "id");
                            C1129030fNS.LIZ.remove(id2);
                        }
                    });
                    ConcurrentHashMap<String, InterfaceC1129050fNU> concurrentHashMap = FloatLayerScheduler.e;
                    final InterfaceC1129050fNU interfaceC1129050fNU = concurrentHashMap.get(strLIZ);
                    if (interfaceC1129050fNU != null) {
                        concurrentHashMap.remove(strLIZ);
                        C1129130fNc info = interfaceC1129050fNU.LJIILL();
                        Intrinsics.checkNotNullParameter(info, "info");
                        ((ArrayList) C1129110fNa.LIZIZ).remove(info);
                        if (interfaceC1129050fNU.getStage() == FloatLayerState.ON_SHOWED) {
                            FloatLayerScheduler.LJIIIIZZ(FloatLayerScheduler.k);
                            transmitHandler.post(new Runnable() { // from class: X.0fNj
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    InterfaceC1129150fNe interfaceC1129150fNeLJIIJ = interfaceC1129050fNU.LJIIJ();
                                    if (interfaceC1129150fNeLJIIJ != null) {
                                        interfaceC1129150fNeLJIIJ.onDestroy();
                                    }
                                }
                            });
                            return;
                        } else {
                            transmitHandler.post(new Runnable() { // from class: X.0fNk
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    InterfaceC1129150fNe interfaceC1129150fNeLJIIJ = interfaceC1129050fNU.LJIIJ();
                                    if (interfaceC1129150fNeLJIIJ != null) {
                                        interfaceC1129150fNeLJIIJ.onDestroy();
                                    }
                                }
                            });
                            return;
                        }
                    }
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.pen1.co.man.flo16", "unr1fllay1", "java/lang/Exception", ProfileManager.VERSION);
                    C1129000fNP.LJ("unregisterFloatLayer", ExceptionsKt__ExceptionsKt.stackTraceToString(e));
                    return;
                }
            }
        }
        C1102220egD.LIZJ("FloatLayerScheduler", "not registerFloatLayer");
    }

    @Override // com.ss.android.ugc.pendant.core.FloatLayerService
    public final void LIZJ(String floatType, String floatName) {
        Intrinsics.checkNotNullParameter(floatType, "floatType");
        Intrinsics.checkNotNullParameter(floatName, "floatName");
        FloatLayerScheduler floatLayerScheduler = FloatLayerScheduler.a;
        FloatLayerScheduler.LIZLLL(floatType, floatName);
    }

    @Override // com.ss.android.ugc.pendant.core.FloatLayerService
    public final InterfaceC1128170fM4 LIZ(String floatType, String floatName) {
        Intrinsics.checkNotNullParameter(floatType, "floatType");
        Intrinsics.checkNotNullParameter(floatName, "floatName");
        FloatLayerScheduler floatLayerScheduler = FloatLayerScheduler.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFloatLayerExecutor ");
        ConcurrentHashMap<String, InterfaceC1129050fNU> concurrentHashMap = FloatLayerScheduler.e;
        sb.append(concurrentHashMap.get(C1129030fNS.LIZ(floatType, floatName)));
        C1102220egD.LIZJ("FloatLayerScheduler", StringBuilderCache.release(sb));
        return concurrentHashMap.get(C1129030fNS.LIZ(floatType, floatName));
    }

    @Override // com.ss.android.ugc.pendant.core.FloatLayerService
    public final void LJFF(boolean z, AbstractC1127610fLA config, Function1 creator) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(creator, "creator");
        FloatLayerScheduler floatLayerScheduler = FloatLayerScheduler.a;
        if (FloatLayerScheduler.c != null && FloatLayerScheduler.d != null && !FloatLayerScheduler.o.getAndSet(true)) {
            floatLayerScheduler.LJFF();
        }
        try {
            C1129030fNS.LIZIZ(config);
            config.getType();
            C1129010fNQ.LIZIZ.put(C1129030fNS.LIZ("pendant", config.getName()), creator);
            Set<String> setLJIIIZ = config.LJIIIZ();
            if (setLJIIIZ != null) {
                for (String str : setLJIIIZ) {
                    InterfaceC1126520fJP interfaceC1126520fJP = FloatLayerScheduler.d;
                    if (interfaceC1126520fJP != null) {
                        interfaceC1126520fJP.LIZ(str);
                    }
                }
            }
            if (z) {
                FloatLayerScheduler.LJIIIIZZ(FloatLayerScheduler.k);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen1.co.man.flo16", "regfllay1", "java/lang/Exception", ProfileManager.VERSION);
            C1129000fNP.LJ("registerFloatLayer", ExceptionsKt__ExceptionsKt.stackTraceToString(e));
        }
    }
}
