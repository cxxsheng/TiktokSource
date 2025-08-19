package com.ss.android.ugc.aweme.tools.infini.thumb;

import X.C425680Gfr;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import kotlin.jvm.internal.ALambdaS114S0101000_9;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InfiniThumbnailMobUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(CreationData creationData, int i) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("thumbnail_bar_edit_click", new ALambdaS114S0101000_9(creationData, i, 22));
    }

    public static void LIZJ(CreationData creationData, C425680Gfr params) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(params, "params");
        CreativeMonitorExperiment.LJII("thumbnail_bar_edit_position", new ALambdaS91S1200000_9("thumbnail_bar_edit_position", creationData, params, 48));
    }

    public static void LIZ(CreationData creationData, EventMapBuilder eventMapBuilder) {
        eventMapBuilder.appendParam("shoot_way", creationData.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("enter_from", "video_edit_page");
        eventMapBuilder.appendParam("creation_id", creationData.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(creationData));
        eventMapBuilder.appendParam("content_type", CreationReviewerExtKt.LJJIL(creationData));
        eventMapBuilder.appendParam("is_multi_content", MobUtilsKt.LJJJJZ(creationData));
    }
}
