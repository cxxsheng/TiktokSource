package com.ss.android.ugc.aweme.videoquality.publish.da;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS142S1100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class VideoQualityCheckMobUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(VideoPublishEditModel model, String str) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("miss_check_publish_resolution", new ALambdaS142S1100000_17(model, str, 58));
    }

    public static void LIZLLL(CreationData creationData, String str) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("miss_check_publish_resolution", new ALambdaS142S1100000_17(creationData, str, 59));
    }

    public static void LIZ(String str, String str2, final EventMapBuilder eventMapBuilder) {
        eventMapBuilder.appendParam("creative_scene", str);
        eventMapBuilder.appendParam("material_id", str2);
        CreativeMonitorExperiment.LJII("check_publish_resolution", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.videoquality.publish.da.VideoQualityCheckMobUtils$mobCommonResolution$1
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

    public static void LIZIZ(String str, String str2, String str3, String str4, boolean z) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_enable_hd", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("compile_benchmark_resolution", str2);
        eventMapBuilderNewBuilder.appendParam("compile_output_resolution", str3);
        eventMapBuilderNewBuilder.appendParam("output_file_resolution", str4);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZ("fallback", str, eventMapBuilderNewBuilder);
    }

    public static void LJ(String str, boolean z, boolean z2, boolean z3, String str2, String str3, String str4, String str5) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_enable_remux", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_enable_hd", z2 ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_multi_video", z3 ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("source_file_resolution", str2);
        eventMapBuilderNewBuilder.appendParam("compile_benchmark_resolution", str3);
        eventMapBuilderNewBuilder.appendParam("compile_output_resolution", str4);
        eventMapBuilderNewBuilder.appendParam("output_file_resolution", str5);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZ("record", str, eventMapBuilderNewBuilder);
    }

    public static void LJFF(String str, boolean z, boolean z2, boolean z3, boolean z4, String str2, String str3, String str4, String str5, String str6) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_fast_import", String.valueOf(z ? 1 : 0));
        eventMapBuilderNewBuilder.appendParam("is_enable_remux", z2 ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_enable_hd", z3 ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_multi_video", z4 ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("source_file_resolution", str2);
        eventMapBuilderNewBuilder.appendParam("compress_file_resolution", str3);
        eventMapBuilderNewBuilder.appendParam("compile_benchmark_resolution", str4);
        eventMapBuilderNewBuilder.appendParam("compile_output_resolution", str5);
        eventMapBuilderNewBuilder.appendParam("output_file_resolution", str6);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZ("upload", str, eventMapBuilderNewBuilder);
    }
}
