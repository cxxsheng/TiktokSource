package com.ss.android.ugc.aweme.entertainment.basement.apm;

import X.C1281950jM6;
import X.C1281970jM8;
import X.C1282060jMH;
import android.app.ActivityManager;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.entertainment.api.IEntertainmentPerformanceApi;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class EntertainmentPerformanceImpl implements IEntertainmentPerformanceApi {
    public static volatile EntertainmentPerformanceImpl LIZ;

    public static EntertainmentPerformanceImpl LJI() {
        if (LIZ == null) {
            synchronized (EntertainmentPerformanceImpl.class) {
                if (LIZ == null) {
                    LIZ = new EntertainmentPerformanceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IEntertainmentPerformanceApi LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IEntertainmentPerformanceApi.class, false);
        if (serviceFromMap != null) {
            return (IEntertainmentPerformanceApi) serviceFromMap;
        }
        return LJI();
    }

    @Override // com.ss.android.ugc.aweme.entertainment.api.IEntertainmentPerformanceApi
    public final Map<String, String> LIZLLL() {
        Object systemService;
        double dLJIIIZ;
        if (!((Boolean) EntertainmentApm.LIZIZ.getValue()).booleanValue()) {
            return MapsKt__MapsKt.emptyMap();
        }
        C1281950jM6 c1281950jM6 = EntertainmentApm.LIZ;
        if (c1281950jM6 != null) {
            c1281950jM6.LJIIJJI();
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (applicationContext != null) {
            systemService = applicationContext.getSystemService("activity");
        } else {
            systemService = null;
        }
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        new HashMap();
        ((ActivityManager) systemService).getMemoryInfo(new ActivityManager.MemoryInfo());
        Pair[] pairArr = new Pair[2];
        C1281950jM6 c1281950jM62 = EntertainmentApm.LIZ;
        double dLJIIL = 0.0d;
        if (c1281950jM62 != null) {
            dLJIIIZ = c1281950jM62.LJIIIZ();
        } else {
            dLJIIIZ = 0.0d;
        }
        double d = 1000;
        pairArr[0] = TuplesKt.to("cpu_speed", String.valueOf(Math.round(dLJIIIZ * d) / d));
        C1281950jM6 c1281950jM63 = EntertainmentApm.LIZ;
        if (c1281950jM63 != null) {
            dLJIIL = c1281950jM63.LJIIL();
        }
        pairArr[1] = TuplesKt.to("cpu_usage", String.valueOf(Math.round(dLJIIL * d) / d));
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    @Override // com.ss.android.ugc.aweme.entertainment.api.IEntertainmentPerformanceApi
    public final void LIZ(ApmOpState op) {
        C1281950jM6 c1281950jM6;
        Intrinsics.checkNotNullParameter(op, "op");
        if (((Boolean) EntertainmentApm.LIZIZ.getValue()).booleanValue() && (c1281950jM6 = EntertainmentApm.LIZ) != null) {
            c1281950jM6.LJIILL();
        }
    }

    @Override // com.ss.android.ugc.aweme.entertainment.api.IEntertainmentPerformanceApi
    public final void LIZIZ(String eventType, ApmOpState op) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(op, "op");
        if (((Boolean) EntertainmentApm.LIZIZ.getValue()).booleanValue()) {
            if (EntertainmentApm.LIZ == null) {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                C1281970jM8 c1281970jM8 = new C1281970jM8();
                c1281970jM8.LIZJ = true;
                EntertainmentApm.LIZ = C1282060jMH.LIZIZ(applicationContext, c1281970jM8);
            }
            C1281950jM6 c1281950jM6 = EntertainmentApm.LIZ;
            if (c1281950jM6 != null) {
                c1281950jM6.start();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.entertainment.api.IEntertainmentPerformanceApi
    public final void LIZJ(ApmOpState op, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(op, "op");
        C1281950jM6 c1281950jM6 = EntertainmentApm.LIZ;
        FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
        String strName = op.name();
        companion.getClass();
        FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ(strName);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String value = entry.getValue();
                if (value != null && fpsMonitorLIZ != null) {
                    fpsMonitorLIZ.LIZ(value, entry.getKey());
                }
            }
        }
        if (fpsMonitorLIZ != null) {
            fpsMonitorLIZ.stop();
        }
    }

    @Override // com.ss.android.ugc.aweme.entertainment.api.IEntertainmentPerformanceApi
    public final void LJ(String eventType, ApmOpState op, Function0<? extends Map<String, String>> function0) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(op, "op");
        C1281950jM6 c1281950jM6 = EntertainmentApm.LIZ;
        String name = op.name();
        Intrinsics.checkNotNullParameter(name, "name");
        FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
        companion.getClass();
        FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ(name);
        if (fpsMonitorLIZ == null) {
            fpsMonitorLIZ = companion.create(name);
        }
        fpsMonitorLIZ.LIZ(eventType, "event_type");
        fpsMonitorLIZ.LIZ(eventType, "event_type");
        Map<String, String> mapInvoke = function0.invoke();
        if (mapInvoke != null) {
            for (Map.Entry<String, String> entry : mapInvoke.entrySet()) {
                fpsMonitorLIZ.LIZ(entry.getValue(), entry.getKey());
            }
        }
        fpsMonitorLIZ.start();
    }
}
