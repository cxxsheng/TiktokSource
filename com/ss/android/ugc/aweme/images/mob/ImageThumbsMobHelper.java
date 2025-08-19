package com.ss.android.ugc.aweme.images.mob;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS20S1101000_18;
import kotlin.jvm.internal.ALambdaS2S2102000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ImageThumbsMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(VideoPublishEditModel model, int i) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("camera_multi_photo_click", new ALambdaS20S1101000_18(model, i, "video_edit_page", 0));
    }

    public static void LIZIZ(VideoPublishEditModel model, int i, String enterFrom) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("delete_multi_photo", new ALambdaS20S1101000_18(model, i, enterFrom, 1));
    }

    public static void LIZLLL(VideoPublishEditModel model, int i, String enterFrom) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("multi_photo_add_picture", new ALambdaS20S1101000_18(model, i, enterFrom, 2));
    }

    public static EventMapBuilder LIZJ(VideoPublishEditModel videoPublishEditModel, int i, boolean z) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_way", videoPublishEditModel.getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("creation_id", videoPublishEditModel.getEditContextModel().getCreationId());
        eventMapBuilderNewBuilder.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(videoPublishEditModel));
        eventMapBuilderNewBuilder.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ(videoPublishEditModel));
        if (z) {
            eventMapBuilderNewBuilder.appendParam("pic_cnt", videoPublishEditModel.getImageAlbumData().getImageAlbumItems().size() + 1);
        } else {
            eventMapBuilderNewBuilder.appendParam("pic_cnt", videoPublishEditModel.getImageAlbumData().getImageAlbumItems().size());
        }
        if (i != -1) {
            eventMapBuilderNewBuilder.appendParam("pic_location", i + 1);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        return eventMapBuilderNewBuilder;
    }

    public static void LJ(int i, String enterFrom, VideoPublishEditModel model, int i2) {
        String str;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (i > i2) {
            str = "back";
        } else if (i == i2) {
            str = "none";
        } else {
            str = "forward";
        }
        CreativeMonitorExperiment.LJII("multi_photo_adjust_order", new ALambdaS2S2102000_18(model, i2, i, enterFrom, str, 0));
    }
}
