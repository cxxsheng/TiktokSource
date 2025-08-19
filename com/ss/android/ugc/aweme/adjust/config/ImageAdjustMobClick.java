package com.ss.android.ugc.aweme.adjust.config;

import X.InterfaceC1370120leJ;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import kotlin.jvm.internal.ALambdaS0S2103000_16;
import kotlin.jvm.internal.ALambdaS120S0101000_16;
import kotlin.jvm.internal.ALambdaS18S1101000_16;
import kotlin.jvm.internal.ALambdaS4S1102000_16;
import kotlin.jvm.internal.ALambdaS5S2101000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ImageAdjustMobClick {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJIIIIZZ(InterfaceC1370120leJ interfaceC1370120leJ, int i) {
        Intrinsics.checkNotNullParameter(interfaceC1370120leJ, "<this>");
        String desc = interfaceC1370120leJ.getDesc();
        if (i == 0) {
            return "original";
        }
        return desc;
    }

    public static void LIZ(int i, VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("click_cut_entrance", new ALambdaS120S0101000_16(model, i, 0));
    }

    public static void LIZIZ(CreationData model, int i) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("click_cut_entrance", new ALambdaS120S0101000_16(model, i, 1));
    }

    public static String LJIIIZ(int i, int i2) {
        int i3;
        int i4;
        if (i != 0 && i2 != 0) {
            if (i < i2) {
                i4 = i;
                i3 = i2;
            } else {
                i3 = i;
                i4 = i2;
            }
            while (true) {
                int i5 = i3 % i4;
                if (i5 != 0) {
                    int i6 = i4;
                    i4 = i5;
                    i3 = i6;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i / i4);
                    sb.append(':');
                    sb.append(i2 / i4);
                    return StringBuilderCache.release(sb);
                }
            }
        } else {
            return "0";
        }
    }

    public static EventMapBuilder LJI(int i, VideoPublishEditModel videoPublishEditModel) {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_way", videoPublishEditModel.getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("creation_id", videoPublishEditModel.getEditContextModel().getCreationId());
        eventMapBuilderNewBuilder.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ(videoPublishEditModel));
        eventMapBuilderNewBuilder.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(videoPublishEditModel));
        if (videoPublishEditModel.isInCoverEditPage()) {
            str = "cover_editor_page";
        } else {
            str = "video_edit_page";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("is_multi_content", MobUtilsKt.LJJJJLL(videoPublishEditModel));
        eventMapBuilderNewBuilder.appendParam("pic_cnt", videoPublishEditModel.getImageAlbumData().getImageAlbumItems().size());
        eventMapBuilderNewBuilder.appendParam("pic_location", i + 1);
        MobUtilsKt.LJJJI(videoPublishEditModel, eventMapBuilderNewBuilder);
        return eventMapBuilderNewBuilder;
    }

    public static EventMapBuilder LJII(CreationData creationData, int i) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_way", creationData.getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("creation_id", creationData.getEditContextModel().getCreationId());
        eventMapBuilderNewBuilder.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(creationData));
        eventMapBuilderNewBuilder.appendParam("content_type", CreationReviewerExtKt.LJJIL(creationData));
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_edit_page");
        eventMapBuilderNewBuilder.appendParam("is_multi_content", MobUtilsKt.LJJJJZ(creationData));
        eventMapBuilderNewBuilder.appendParam("pic_cnt", creationData.getEditorData().getPackData().size());
        eventMapBuilderNewBuilder.appendParam("pic_location", i + 1);
        return eventMapBuilderNewBuilder;
    }

    public static void LJ(VideoPublishEditModel model, int i, String originalRatio) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(originalRatio, "originalRatio");
        CreativeMonitorExperiment.LJII("close_photo_cut", new ALambdaS18S1101000_16(model, i, originalRatio, 0));
    }

    public static void LJFF(CreationData model, int i, String originalRatio) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(originalRatio, "originalRatio");
        CreativeMonitorExperiment.LJII("close_photo_cut", new ALambdaS18S1101000_16(model, i, originalRatio, 1));
    }

    public static void LIZJ(int i, String photoRatio, VideoPublishEditModel model, int i2) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(photoRatio, "photoRatio");
        CreativeMonitorExperiment.LJII("click_cut_ratio", new ALambdaS4S1102000_16(model, i, photoRatio, i2, 0));
    }

    public static void LIZLLL(int i, String photoRatio, CreationData model, int i2) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(photoRatio, "photoRatio");
        CreativeMonitorExperiment.LJII("click_cut_ratio", new ALambdaS4S1102000_16(model, i, photoRatio, i2, 1));
    }

    public static void LJIIJ(VideoPublishEditModel model, int i, String photoRatio, String pinchType) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(photoRatio, "photoRatio");
        Intrinsics.checkNotNullParameter(pinchType, "pinchType");
        CreativeMonitorExperiment.LJII("pinch_photo_cut", new ALambdaS5S2101000_16(model, i, photoRatio, pinchType, 0));
    }

    public static void LJIIJJI(CreationData model, int i, String photoRatio, String pinchType) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(photoRatio, "photoRatio");
        Intrinsics.checkNotNullParameter(pinchType, "pinchType");
        CreativeMonitorExperiment.LJII("pinch_photo_cut", new ALambdaS5S2101000_16(model, i, photoRatio, pinchType, 1));
    }

    public static void LJIIL(int i, VideoPublishEditModel model, String photoRatio, int i2, String originalRatio, int i3) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(photoRatio, "photoRatio");
        Intrinsics.checkNotNullParameter(originalRatio, "originalRatio");
        CreativeMonitorExperiment.LJII("save_photo_cut", new ALambdaS0S2103000_16(model, i, i2, photoRatio, originalRatio, i3, 0));
    }

    public static void LJIILIIL(CreationData model, int i, int i2, String photoRatio, String originalRatio, int i3) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(photoRatio, "photoRatio");
        Intrinsics.checkNotNullParameter(originalRatio, "originalRatio");
        CreativeMonitorExperiment.LJII("save_photo_cut", new ALambdaS0S2103000_16(model, i, i2, photoRatio, originalRatio, i3, 1));
    }
}
