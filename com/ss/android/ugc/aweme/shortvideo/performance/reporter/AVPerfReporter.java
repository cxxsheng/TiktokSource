package com.ss.android.ugc.aweme.shortvideo.performance.reporter;

import X.C1349390l6s;
import X.C2311171FRw;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.entity.AVPerfInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class AVPerfReporter {
    public static void LIZLLL(AVPerfInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (info.LIZ.LIZ.length() > 0) {
            Function1<EventMapBuilder, EventMapBuilder> function1 = info.LIZ.LIZLLL;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
            final EventMapBuilder eventMapBuilderInvoke = function1.invoke(eventMapBuilderNewBuilder);
            C1349390l6s c1349390l6s = info.LIZ;
            eventMapBuilderInvoke.appendParam("action", c1349390l6s.LIZJ);
            eventMapBuilderInvoke.appendParam(Scene.SCENE_SERVICE, c1349390l6s.LIZ);
            LIZ(eventMapBuilderInvoke, info);
            CreativeMonitorExperiment.LJII("tool_performance_base_info", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.performance.reporter.AVPerfReporter$reportSingleInfo$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam(eventMapBuilderInvoke.builder());
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, AVPerfInfo aVPerfInfo) {
        eventMapBuilder.appendParam("cpu_rate", Double.valueOf(aVPerfInfo.LIZIZ.LIZ));
        eventMapBuilder.appendParam("cpu_speed", Double.valueOf(aVPerfInfo.LIZIZ.LIZIZ));
        eventMapBuilder.appendParam("gpu_usage", Double.valueOf(aVPerfInfo.LIZJ));
        eventMapBuilder.appendParam("memory_rate", Double.valueOf(aVPerfInfo.LIZ()));
        eventMapBuilder.appendParam("memory_usage", aVPerfInfo.LIZLLL.LIZ.totalPss);
        eventMapBuilder.appendParam("memory_java_total", aVPerfInfo.LIZLLL.LIZ.javaTotalMemory);
        eventMapBuilder.appendParam("memory_java_free", aVPerfInfo.LIZLLL.LIZ.javaFreeMemory);
        eventMapBuilder.appendParam("memory_java_used", aVPerfInfo.LIZLLL.LIZ.javaUsedMemory);
        eventMapBuilder.appendParam("memory_pss_dalvik", aVPerfInfo.LIZLLL.LIZ.pssDalvik);
        eventMapBuilder.appendParam("memory_pss_native", aVPerfInfo.LIZLLL.LIZ.pssNative);
        eventMapBuilder.appendParam("memory_pss_total", aVPerfInfo.LIZLLL.LIZ.pssTotal);
        eventMapBuilder.appendParam("memory_graphics", aVPerfInfo.LIZLLL.LIZ.graphics);
        eventMapBuilder.appendParam("memory_vmsize", aVPerfInfo.LIZLLL.LIZ.vmSize);
        eventMapBuilder.appendParam("temperature", Double.valueOf(aVPerfInfo.LJFF.LIZ));
        eventMapBuilder.appendParam("battery_level", aVPerfInfo.LJFF.LIZIZ);
        eventMapBuilder.appendParam("battery_state", aVPerfInfo.LJFF.LIZJ);
        eventMapBuilder.appendParam("battery_low_power", aVPerfInfo.LJ ? 1 : 0);
    }

    public static void LIZJ(AVPerfInfo startInfo, AVPerfInfo endInfo) {
        Intrinsics.checkNotNullParameter(startInfo, "startInfo");
        Intrinsics.checkNotNullParameter(endInfo, "endInfo");
        Function1<EventMapBuilder, EventMapBuilder> function1 = startInfo.LIZ.LIZLLL;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        final EventMapBuilder eventMapBuilderInvoke = endInfo.LIZ.LIZLLL.invoke(function1.invoke(eventMapBuilderNewBuilder));
        C1349390l6s c1349390l6s = startInfo.LIZ;
        C1349390l6s c1349390l6s2 = endInfo.LIZ;
        eventMapBuilderInvoke.appendParam(Scene.SCENE_SERVICE, c1349390l6s2.LIZ);
        eventMapBuilderInvoke.appendParam("action", c1349390l6s2.LIZJ);
        eventMapBuilderInvoke.appendParam("action_start", c1349390l6s.LIZJ);
        eventMapBuilderInvoke.appendParam("action_end", c1349390l6s2.LIZJ);
        LIZ(eventMapBuilderInvoke, endInfo);
        eventMapBuilderInvoke.appendParam("duration", endInfo.LJI - startInfo.LJI);
        eventMapBuilderInvoke.appendParam("cpu_rate_start", Double.valueOf(startInfo.LIZIZ.LIZ));
        eventMapBuilderInvoke.appendParam("cpu_rate_end", Double.valueOf(endInfo.LIZIZ.LIZ));
        eventMapBuilderInvoke.appendParam("cpu_speed_start", Double.valueOf(startInfo.LIZIZ.LIZIZ));
        eventMapBuilderInvoke.appendParam("cpu_speed_end", Double.valueOf(endInfo.LIZIZ.LIZIZ));
        eventMapBuilderInvoke.appendParam("gpu_usage_start", Double.valueOf(startInfo.LIZJ));
        eventMapBuilderInvoke.appendParam("gpu_usage_end", Double.valueOf(endInfo.LIZJ));
        eventMapBuilderInvoke.appendParam("memory_rate_start", Double.valueOf(startInfo.LIZ()));
        eventMapBuilderInvoke.appendParam("memory_usage_start", startInfo.LIZLLL.LIZ.totalPss);
        eventMapBuilderInvoke.appendParam("memory_java_total_start", startInfo.LIZLLL.LIZ.javaTotalMemory);
        eventMapBuilderInvoke.appendParam("memory_java_free_start", startInfo.LIZLLL.LIZ.javaFreeMemory);
        eventMapBuilderInvoke.appendParam("memory_java_used_start", startInfo.LIZLLL.LIZ.javaUsedMemory);
        eventMapBuilderInvoke.appendParam("memory_pss_dalvik_start", startInfo.LIZLLL.LIZ.pssDalvik);
        eventMapBuilderInvoke.appendParam("memory_pss_native_start", startInfo.LIZLLL.LIZ.pssNative);
        eventMapBuilderInvoke.appendParam("memory_pss_total_start", startInfo.LIZLLL.LIZ.pssTotal);
        eventMapBuilderInvoke.appendParam("memory_graphics_start", startInfo.LIZLLL.LIZ.graphics);
        eventMapBuilderInvoke.appendParam("memory_vmsize_start", startInfo.LIZLLL.LIZ.vmSize);
        eventMapBuilderInvoke.appendParam("memory_rate_end", Double.valueOf(endInfo.LIZ()));
        eventMapBuilderInvoke.appendParam("memory_usage_end", endInfo.LIZLLL.LIZ.totalPss);
        eventMapBuilderInvoke.appendParam("memory_java_total_end", endInfo.LIZLLL.LIZ.javaTotalMemory);
        eventMapBuilderInvoke.appendParam("memory_java_free_end", endInfo.LIZLLL.LIZ.javaFreeMemory);
        eventMapBuilderInvoke.appendParam("memory_java_used_end", endInfo.LIZLLL.LIZ.javaUsedMemory);
        eventMapBuilderInvoke.appendParam("memory_pss_dalvik_end", endInfo.LIZLLL.LIZ.pssDalvik);
        eventMapBuilderInvoke.appendParam("memory_pss_native_end", endInfo.LIZLLL.LIZ.pssNative);
        eventMapBuilderInvoke.appendParam("memory_pss_total_end", endInfo.LIZLLL.LIZ.pssTotal);
        eventMapBuilderInvoke.appendParam("memory_graphics_end", endInfo.LIZLLL.LIZ.graphics);
        eventMapBuilderInvoke.appendParam("memory_vmsize_end", endInfo.LIZLLL.LIZ.vmSize);
        eventMapBuilderInvoke.appendParam("temperature_start", Double.valueOf(startInfo.LJFF.LIZ));
        eventMapBuilderInvoke.appendParam("temperature_end", Double.valueOf(endInfo.LJFF.LIZ));
        eventMapBuilderInvoke.appendParam("battery_level_start", startInfo.LJFF.LIZIZ);
        eventMapBuilderInvoke.appendParam("battery_level_end", endInfo.LJFF.LIZIZ);
        eventMapBuilderInvoke.appendParam("battery_state_start", startInfo.LJFF.LIZJ);
        eventMapBuilderInvoke.appendParam("battery_state_end", endInfo.LJFF.LIZJ);
        eventMapBuilderInvoke.appendParam("battery_low_power_start", startInfo.LJ ? 1 : 0);
        eventMapBuilderInvoke.appendParam("battery_low_power_end", endInfo.LJ ? 1 : 0);
        CreativeMonitorExperiment.LJII("tool_performance_base_info", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.performance.reporter.AVPerfReporter$reportSceneInfo$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(eventMapBuilderInvoke.builder());
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZIZ(C1349390l6s startScene, C1349390l6s endScene, C2311171FRw fpsInfo) {
        Intrinsics.checkNotNullParameter(startScene, "startScene");
        Intrinsics.checkNotNullParameter(endScene, "endScene");
        Intrinsics.checkNotNullParameter(fpsInfo, "fpsInfo");
        Function1<EventMapBuilder, EventMapBuilder> function1 = startScene.LIZLLL;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        final EventMapBuilder eventMapBuilderInvoke = endScene.LIZLLL.invoke(function1.invoke(eventMapBuilderNewBuilder));
        eventMapBuilderInvoke.appendParam(Scene.SCENE_SERVICE, endScene.LIZ);
        eventMapBuilderInvoke.appendParam("action", endScene.LIZJ);
        eventMapBuilderInvoke.appendParam("action_start", startScene.LIZJ);
        eventMapBuilderInvoke.appendParam("action_end", endScene.LIZJ);
        eventMapBuilderInvoke.appendParam("duration", fpsInfo.LIZ);
        eventMapBuilderInvoke.appendParam("fps", Double.valueOf(fpsInfo.LIZIZ));
        eventMapBuilderInvoke.appendParam("drop_max", fpsInfo.LJ);
        eventMapBuilderInvoke.appendParam("block_duration", fpsInfo.LIZLLL);
        eventMapBuilderInvoke.appendParam("level_1", fpsInfo.LJI);
        eventMapBuilderInvoke.appendParam("level_2", fpsInfo.LJII);
        eventMapBuilderInvoke.appendParam("level_3", fpsInfo.LJIIIIZZ);
        eventMapBuilderInvoke.appendParam("level_4", fpsInfo.LJIIIZ);
        CreativeMonitorExperiment.LJII("tool_performance_fps_info", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.performance.reporter.AVPerfReporter$reportFpsInfo$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(eventMapBuilderInvoke.builder());
                return Unit.INSTANCE;
            }
        });
    }
}
