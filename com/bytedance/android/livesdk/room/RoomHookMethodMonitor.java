package com.bytedance.android.livesdk.room;

import X.C944720aaB;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.livesdk.config.LIVE_ROOM_CONTROLLER_COST_TIME_MONITOR;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class RoomHookMethodMonitor {
    public static final Boolean LIZIZ = LIVE_ROOM_CONTROLLER_COST_TIME_MONITOR.INSTANCE.getValue();
    public static final Lazy<RoomHookMethodMonitor> LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS320S0000000_22.get$arr$(575));
    public final Map<String, Map<String, Long>> LIZ = new LinkedHashMap();

    public final void LIZ(String eventName) throws JSONException {
        Map<String, Map<String, Long>> map;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (LIZIZ.booleanValue() && (map = this.LIZ) != null && !map.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            long j = 0;
            for (Map.Entry entry : ((LinkedHashMap) this.LIZ).entrySet()) {
                String str = (String) entry.getKey();
                Map map2 = (Map) entry.getValue();
                if (map2 != null && !map2.isEmpty()) {
                    for (Map.Entry entry2 : map2.entrySet()) {
                        String str2 = (String) entry2.getKey();
                        long jLongValue = ((Number) entry2.getValue()).longValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(str2);
                        jSONObject.put(StringBuilderCache.release(sb), jLongValue);
                        j += jLongValue;
                    }
                }
            }
            jSONObject.put("total_cost_time", j);
            ALogger.d("RoomObserverMonitor", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            C944720aaB c944720aaB = new C944720aaB(eventName, LiveTracingMonitor.EventModule.LIVE_ROOM_OBSERVER);
            c944720aaB.LJIIJ(jSONObject);
            c944720aaB.LJFF = true;
            c944720aaB.LIZ().LIZ();
            ((LinkedHashMap) this.LIZ).clear();
        }
    }

    public final void LIZIZ(String methodName, String businessType) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        if (LIZIZ.booleanValue()) {
            Map<String, Long> linkedHashMap = (Map) ((LinkedHashMap) this.LIZ).get(methodName);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            linkedHashMap.put(businessType, Long.valueOf(SystemClock.uptimeMillis()));
            this.LIZ.put(methodName, linkedHashMap);
        }
    }

    public final void LIZJ(String methodName, String businessType) {
        Map map;
        Long l;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        if (LIZIZ.booleanValue() && (map = (Map) ((LinkedHashMap) this.LIZ).get(methodName)) != null && (l = (Long) map.get(businessType)) != null) {
            map.put(businessType, Long.valueOf(SystemClock.uptimeMillis() - l.longValue()));
        }
    }
}
