package com.ss.android.ugc.aweme.shortvideo.ckbeauty.male;

import X.InterfaceC1392410mEG;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CKBeautyMonitor {
    public final long LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((CKBeautyMonitor$map$2) new Function0<Map<String, Long>>() { // from class: com.ss.android.ugc.aweme.shortvideo.ckbeauty.male.CKBeautyMonitor$map$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, Long> invoke() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enable_panel_fetch_optimize", 1L);
            linkedHashMap.put("enable_panel_use_cache", 1L);
            return linkedHashMap;
        }
    });

    public final Map<String, Long> LIZIZ() {
        return (Map) this.LIZIZ.getValue();
    }

    public CKBeautyMonitor(long j) {
        this.LIZ = j;
    }

    public final void LIZ(boolean z) {
        long j;
        long jLongValue;
        Map<String, Long> mapLIZIZ = LIZIZ();
        long jLongValue2 = 0;
        if (z) {
            j = 0;
        } else {
            j = 1;
        }
        mapLIZIZ.put("status", Long.valueOf(j));
        LIZIZ().put("apply_total_duration", Long.valueOf(System.currentTimeMillis() - this.LIZ));
        Map<String, Long> mapLIZIZ2 = LIZIZ();
        Long l = LIZIZ().get("apply_total_duration");
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        Long l2 = LIZIZ().get("node_start_fetch_first_frame");
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        }
        mapLIZIZ2.put("apply_total_only_beauty", Long.valueOf(jLongValue - jLongValue2));
        InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CKBeautyMonitor ");
        sb.append(LIZIZ());
        CKBeautyLog.LIZ(StringBuilderCache.release(sb));
        final EventMapBuilder eventMapBuilder = new EventMapBuilder();
        for (Map.Entry<String, Long> entry : LIZIZ().entrySet()) {
            eventMapBuilder.appendParam(entry.getKey(), entry.getValue().longValue());
        }
        CreativeMonitorExperiment.LJII("tool_performance_default_beauty_apply_time", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.ckbeauty.male.CKBeautyMonitor$dataApply$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder2) {
                EventMapBuilder creativeMobEvent = eventMapBuilder2;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(eventMapBuilder.builder());
                return Unit.INSTANCE;
            }
        });
    }
}
