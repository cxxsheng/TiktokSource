package com.ss.android.ugc.aweme.album.ui.mixed;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS114S0101000_9;
import kotlin.jvm.internal.ALambdaS98S1200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class VideoImageMixedMobEventHelper {
    public static String LIZ;
    public static String LIZIZ;

    public static Map LIZLLL() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_way", LIZIZ);
        eventMapBuilderNewBuilder.appendParam("creation_id", LIZ);
        eventMapBuilderNewBuilder.appendParam("enter_from", "album_page");
        return eventMapBuilderNewBuilder.builder();
    }

    public static EventMapBuilder LIZ(Boolean bool) {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_way", LIZIZ);
        eventMapBuilderNewBuilder.appendParam("creation_id", LIZ);
        eventMapBuilderNewBuilder.appendParam("content_source", "upload");
        eventMapBuilderNewBuilder.appendParam("enter_from", "album_panel");
        if (bool != null) {
            if (bool.booleanValue()) {
                str = UGCMonitor.TYPE_VIDEO;
            } else {
                str = UGCMonitor.TYPE_PHOTO;
            }
            eventMapBuilderNewBuilder.appendParam("content_type", str);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        return eventMapBuilderNewBuilder;
    }

    @JvmStatic
    public static final void LIZJ(ShortVideoContext shortVideoContext, int i) {
        CreativeMonitorExperiment.LJII("delete_photo", new ALambdaS114S0101000_9(shortVideoContext, i, 1));
    }

    public static void LIZIZ(Boolean bool, String str, AvAlbumModel avAlbumModel) {
        CreativeMonitorExperiment.LJII("edit_clip_delete", new ALambdaS98S1200000_16(bool, str, avAlbumModel, 4));
    }
}
