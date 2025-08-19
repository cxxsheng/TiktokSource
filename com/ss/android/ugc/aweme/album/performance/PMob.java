package com.ss.android.ugc.aweme.album.performance;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PMob {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String name, Function1 appendEventMap) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(appendEventMap, "appendEventMap");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("album_");
        sb.append(name);
        LIZIZ(StringBuilderCache.release(sb), appendEventMap);
    }

    public static void LIZIZ(String name, Function1 appendEventMap) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(appendEventMap, "appendEventMap");
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        appendEventMap.invoke(eventMapBuilderNewBuilder);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tool_performance_");
        sb.append(name);
        CreativeMonitorExperiment.LJII(StringBuilderCache.release(sb), new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.album.performance.PMob$general$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(eventMapBuilderNewBuilder.builder());
                return Unit.INSTANCE;
            }
        });
    }
}
