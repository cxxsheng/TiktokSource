package com.ss.android.ugc.aweme.ecommerce.util;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS15S3100000_52;
import kotlin.jvm.internal.ALambdaS176S1100000_52;
import kotlin.jvm.internal.ALambdaS61S2100000_52;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class ECommerceMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(ECommerceTrackData trackData) {
        Intrinsics.checkNotNullParameter(trackData, "trackData");
        CreativeMonitorExperiment.LJII("comment_pic_violation_click", new ALambdaS936S0100000_52(trackData, 135));
    }

    public static void LIZJ(ECommerceTrackData trackData) {
        Intrinsics.checkNotNullParameter(trackData, "trackData");
        CreativeMonitorExperiment.LJII("comment_pic_violation_show", new ALambdaS936S0100000_52(trackData, 136));
    }

    public static void LJIIIIZZ(ECommerceTrackData trackData) {
        Intrinsics.checkNotNullParameter(trackData, "trackData");
        CreativeMonitorExperiment.LJII("ecom_enter_video_edit_page", new ALambdaS936S0100000_52(trackData, 137));
    }

    public static void LJIILL(ECommerceTrackData trackData) {
        Intrinsics.checkNotNullParameter(trackData, "trackData");
        CreativeMonitorExperiment.LJII("ecom_video_edit_page_back", new ALambdaS936S0100000_52(trackData, 138));
    }

    public static void LJIILLIIL(ECommerceTrackData trackData) {
        Intrinsics.checkNotNullParameter(trackData, "trackData");
        CreativeMonitorExperiment.LJII("ecom_video_edit_page_next", new ALambdaS936S0100000_52(trackData, 139));
    }

    public static void LJII(ECommerceTrackData trackData, String tabName) {
        Intrinsics.checkNotNullParameter(trackData, "trackData");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("ecom_enter_album_page", new ALambdaS176S1100000_52(trackData, tabName, 8));
    }

    public static void LJIIJJI(ECommerceTrackData trackData, String tabName) {
        Intrinsics.checkNotNullParameter(trackData, "trackData");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("ecom_record_video", new ALambdaS176S1100000_52(trackData, tabName, 9));
    }

    public static void LJIIL(ECommerceTrackData trackData, String tabName) {
        Intrinsics.checkNotNullParameter(trackData, "trackData");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("ecom_shoot", new ALambdaS176S1100000_52(trackData, tabName, 10));
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, ECommerceTrackData trackData) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(trackData, "trackData");
        eventMapBuilder.appendParam("EVENT_ORIGIN_FEATURE", trackData.b);
        eventMapBuilder.appendParam("previous_page", trackData.c);
        eventMapBuilder.appendParam("enter_from", trackData.d);
        eventMapBuilder.appendParam("page_name", trackData.e);
        eventMapBuilder.appendParam("order_id", trackData.f);
    }

    public static void LIZLLL(ECommerceTrackData trackData, String toStatus, String tabName) {
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        Intrinsics.checkNotNullParameter(trackData, "trackData");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("ecom_change_record_mode", new ALambdaS176S1100000_52(trackData, toStatus, 7));
    }

    public static void LJFF(ECommerceTrackData trackData, String albumTabName, String tabName) {
        Intrinsics.checkNotNullParameter(albumTabName, "albumTabName");
        Intrinsics.checkNotNullParameter(trackData, "trackData");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("ecom_click_upload_tab", new ALambdaS61S2100000_52(trackData, tabName, albumTabName, 0));
    }

    public static void LJIIIZ(ECommerceTrackData trackData, String toStatus, String tabName) {
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        Intrinsics.checkNotNullParameter(trackData, "trackData");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("ecom_flip_camera", new ALambdaS61S2100000_52(trackData, tabName, toStatus, 1));
    }

    public static void LJIIJ(ECommerceTrackData trackData, String toStatus, String tabName) {
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        Intrinsics.checkNotNullParameter(trackData, "trackData");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("ecom_light", new ALambdaS61S2100000_52(trackData, tabName, toStatus, 2));
    }

    public static void LJIILIIL(ECommerceTrackData trackData, String albumTabName, String tabName) {
        Intrinsics.checkNotNullParameter(albumTabName, "albumTabName");
        Intrinsics.checkNotNullParameter(trackData, "trackData");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("ecom_video_album_page_back", new ALambdaS61S2100000_52(trackData, albumTabName, tabName, 3));
    }

    public static void LJ(ECommerceTrackData trackData, String albumTabName, String contentType, String tabName) {
        Intrinsics.checkNotNullParameter(albumTabName, "albumTabName");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(trackData, "trackData");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("ecom_choose_upload_content", new ALambdaS15S3100000_52(trackData, albumTabName, contentType, tabName, 0));
    }

    public static void LJI(ECommerceTrackData trackData, String albumTabName, String contentType, String tabName) {
        Intrinsics.checkNotNullParameter(albumTabName, "albumTabName");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(trackData, "trackData");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("ecom_edit_clip_delete", new ALambdaS15S3100000_52(trackData, albumTabName, contentType, tabName, 1));
    }

    public static void LJIILJJIL(final ECommerceTrackData trackData, final String albumTabName, final String tabName, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(albumTabName, "albumTabName");
        Intrinsics.checkNotNullParameter(trackData, "trackData");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("ecom_video_album_page_next", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.ecommerce.util.ECommerceMobHelper$sendEcomVideoAlbumPageNextEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                ECommerceMobHelper.LIZ(creativeMobEvent, trackData);
                creativeMobEvent.appendParam("album_tab_name", albumTabName);
                creativeMobEvent.appendParam("tab_name", tabName);
                creativeMobEvent.appendParam("video_num", i);
                creativeMobEvent.appendParam("photo_num", i2);
                return Unit.INSTANCE;
            }
        });
    }
}
