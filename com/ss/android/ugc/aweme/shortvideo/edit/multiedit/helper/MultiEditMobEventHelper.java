package com.ss.android.ugc.aweme.shortvideo.edit.multiedit.helper;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS31S0001000_16;
import kotlin.jvm.internal.ALambdaS7S0120000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class MultiEditMobEventHelper {
    public static String LIZ;
    public static String LIZIZ;
    public static String LIZJ;
    public static String LIZLLL;
    public static String LJ;

    public static EventMapBuilder LIZ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_way", LIZIZ);
        eventMapBuilderNewBuilder.appendParam("creation_id", LIZ);
        eventMapBuilderNewBuilder.appendParam("enter_from", LIZJ);
        eventMapBuilderNewBuilder.appendParam("content_type", LIZLLL);
        eventMapBuilderNewBuilder.appendParam("content_source", LJ);
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_edit_page");
        return eventMapBuilderNewBuilder;
    }

    @JvmStatic
    public static final void LIZJ(int i) {
        CreativeMonitorExperiment.LJII("back_to_video_trim", new ALambdaS31S0001000_16(i, 14));
    }

    public static void LIZLLL(ShortVideoContext shortVideoContext) {
        if (shortVideoContext == null) {
            return;
        }
        LIZ = shortVideoContext.F;
        LIZIZ = shortVideoContext.getEditReportModel().getShootWay();
        LIZJ = shortVideoContext.getEditReportModel().getEnterFrom();
        LIZLLL = UGCMonitor.TYPE_VIDEO;
        LJ = "shoot";
    }

    public static void LIZIZ(VideoPublishEditModel model, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("click_video_trim", new ALambdaS7S0120000_16(z2, z, model, 2));
    }
}
