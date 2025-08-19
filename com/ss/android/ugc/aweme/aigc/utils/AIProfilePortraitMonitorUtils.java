package com.ss.android.ugc.aweme.aigc.utils;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS16S0000100_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIProfilePortraitMonitorUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(long j) {
        CreativeMonitorExperiment.LJII("fetch_lora_wall_data", new ALambdaS16S0000100_9(j, 0));
    }

    public static void LIZLLL(long j) {
        CreativeMonitorExperiment.LJII("lora_wall_first_frame", new ALambdaS16S0000100_9(j, 1));
    }

    public static void LIZ(final int i, final long j) {
        CreativeMonitorExperiment.LJII("enter_ai_portrait_page", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.utils.AIProfilePortraitMonitorUtils$monitorEnterHomepage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("cost", j);
                creativeMobEvent.appendParam("ai_portrait_page_type", i);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJ(final int i, final long j, final boolean z) {
        CreativeMonitorExperiment.LJII("remove_lora_record_list", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.utils.AIProfilePortraitMonitorUtils$monitorRemoveRecordList$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("cost", j);
                creativeMobEvent.appendParam("count", i);
                creativeMobEvent.appendParam("is_success", ObjectExtKt.toInt(z));
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZJ(final int i, final int i2, final int i3, final long j) {
        CreativeMonitorExperiment.LJII("fetch_lora_record_list", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.utils.AIProfilePortraitMonitorUtils$monitorFetchRecordList$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("cost", j);
                creativeMobEvent.appendParam("cursor", i);
                creativeMobEvent.appendParam("count", i2);
                creativeMobEvent.appendParam("success_count", i3);
                return Unit.INSTANCE;
            }
        });
    }
}
