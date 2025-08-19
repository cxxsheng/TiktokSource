package com.ss.android.ugc.aweme.aigc.mob;

import X.C0GFD;
import X.C0GPW;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.property.AICreationNewMonitor;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCTaskMobKt {
    public static final void LIZLLL(final Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        CreativeMonitorExperiment.LJII("tools_aigc_core_preprocess", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.mob.AIGCTaskMobKt$mobAIProcessBizTaskPreProcess$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LIZIZ(final Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (((Boolean) AICreationNewMonitor.LIZ.getValue()).booleanValue()) {
            return;
        }
        CreativeMonitorExperiment.LJII("tools_aigc_core_ai_process_all", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.mob.AIGCTaskMobKt$mobAIProcessBizTaskAllProcess$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LIZ(final C0GFD config, final int i, final int i2, final long j) {
        Intrinsics.checkNotNullParameter(config, "config");
        CreativeMonitorExperiment.LJII("tools_aigc_core_ai_process_net_all", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.mob.AIGCTaskMobKt$mobAIProcessBizNetTaskAll$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int i3;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("task_id", config.LJFF());
                creativeMobEvent.appendParam("server_task_id", config.LJ());
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, config.LIZLLL().LIZ);
                creativeMobEvent.appendParam("count", i2);
                if (i == 0) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                creativeMobEvent.appendParam("status", i3);
                creativeMobEvent.appendParam("duration", System.currentTimeMillis() - j);
                creativeMobEvent.appendParam("error_code", i);
                Map<String, Object> mapLIZIZ = config.LIZIZ();
                if (mapLIZIZ != null) {
                    for (Map.Entry<String, Object> entry : mapLIZIZ.entrySet()) {
                        creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LIZJ(final int i, final String taskId, final long j, final String mediaType, final String aigcType, final String str) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(aigcType, "aigcType");
        CreativeMonitorExperiment.LJII("tools_aigc_core_postprocess", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.mob.AIGCTaskMobKt$mobAIProcessBizTaskPostProcess$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("count", i);
                creativeMobEvent.appendParam("task_id", taskId);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("aigc_media_enum", mediaType);
                creativeMobEvent.appendParam("aigc_type", aigcType);
                creativeMobEvent.appendParam("server_task_id", str);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJ(final int i, final String str, final long j, final String str2, final String str3, final C0GPW c0gpw, final int i2, final Boolean bool) {
        CreativeMonitorExperiment.LJII("aweme_aigc_queue_query_finish", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.mob.AIGCTaskMobKt$monitorQueryInQueuePage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str4;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status_code", i);
                creativeMobEvent.appendParam("aigc_type", str);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("task_id", str2);
                creativeMobEvent.appendParam("server_task_id", str3);
                C0GPW c0gpw2 = c0gpw;
                if (c0gpw2 != null) {
                    str4 = c0gpw2.LIZ;
                } else {
                    str4 = null;
                }
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, str4);
                creativeMobEvent.appendParam("query_type", i2);
                creativeMobEvent.appendParam("is_async", bool);
                return Unit.INSTANCE;
            }
        });
    }
}
