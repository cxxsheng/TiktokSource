package com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint;

import X.C676810QZw;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS18S1101000_16;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS2S0310100_16;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public final class StickPointMobEventHelper {
    public static String LIZ;
    public static String LIZIZ;
    public static String LIZJ;
    public static String LIZLLL = "";
    public static String LJ = "";
    public static String LJFF;

    public static void LIZLLL() {
        CreativeMonitorExperiment.LJII("click_upload_entrance", AFLambdaS371S0000000_16.get$arr$(191));
    }

    public static void LJ() {
        CreativeMonitorExperiment.LJII("click_clip_entrance", AFLambdaS358S0000000_6.get$arr$(293));
    }

    public static void LJIILJJIL() {
        CreativeMonitorExperiment.LJII("apply_smart_sync", AFLambdaS358S0000000_6.get$arr$(294));
    }

    public static EventMapBuilder LIZ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_way", LIZ);
        eventMapBuilderNewBuilder.appendParam("creation_id", LIZIZ);
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_sync_page");
        return eventMapBuilderNewBuilder;
    }

    public static void LIZJ(boolean z) {
        CreativeMonitorExperiment.LJII("change_sync_mode", new ALambdaS26S0010000_16(z, 29));
    }

    public static void LJIIIZ(AVMusic aVMusic) {
        if (aVMusic == null) {
            return;
        }
        CreativeMonitorExperiment.LJII("change_music", new ALambdaS900S0100000_16(aVMusic, 431));
    }

    public static String LIZIZ(boolean z) {
        if (z) {
            return "sound_sync";
        }
        String str = LJFF;
        if (str != null) {
            Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        }
        return UGCMonitor.TYPE_VIDEO;
    }

    public static void LJFF(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("enter_music_tab", new ALambdaS67S1000000_16(tabName, 9));
    }

    public static void LJI(List list) {
        if (C676810QZw.LIZ(list)) {
            return;
        }
        CreativeMonitorExperiment.LJII("enter_clip_edit_page", new ALambdaS900S0100000_16(list, (List<String>) 430));
    }

    public static EventMapBuilder LJIILLIIL(boolean z) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_way", LIZ);
        eventMapBuilderNewBuilder.appendParam("creation_id", LIZIZ);
        eventMapBuilderNewBuilder.appendParam("content_source", "upload");
        eventMapBuilderNewBuilder.appendParam("content_type", LIZIZ(z));
        return eventMapBuilderNewBuilder;
    }

    public static void LJII(List list) {
        if (C676810QZw.LIZ(list)) {
            return;
        }
        Ref.LongRef longRef = new Ref.LongRef();
        Ref.IntRef intRef = new Ref.IntRef();
        Intrinsics.checkNotNull(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            VideoSegment videoSegment = (VideoSegment) it.next();
            longRef.element += videoSegment.c;
            if (videoSegment.B) {
                intRef.element++;
            }
        }
        if (!Intrinsics.areEqual("comment_reply", LIZ)) {
            LIZLLL = "";
            LJ = "";
        }
        CreativeMonitorExperiment.LJII("enter_clip_edit_page", new ALambdaS239S0300000_16(longRef, (Ref.LongRef) list, (List<? extends VideoSegment>) intRef, (Ref.IntRef) 174));
    }

    public static void LJIILL(final int i, final String fastImportErrorDesc, final boolean z) {
        Intrinsics.checkNotNullParameter(fastImportErrorDesc, "fastImportErrorDesc");
        CreativeMonitorExperiment.LJII("single_fast_import_cover_rate", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMobEventHelper$mobUploadFastImportCover$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("fast_import", z ? 1 : 0);
                creativeMobEvent.appendParam("clip_mode", i);
                creativeMobEvent.appendParam("fast_import_fail", fastImportErrorDesc);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIIJ(AVMusic aVMusic, int i, String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        if (aVMusic == null) {
            return;
        }
        CreativeMonitorExperiment.LJII("select_music", new ALambdaS18S1101000_16(aVMusic, i, tabName, 4));
    }

    public static void LJIIIIZZ(String str, List list, boolean z) {
        if (C676810QZw.LIZ(list)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            VideoSegment videoSegment = (VideoSegment) it.next();
            if (!videoSegment.j) {
                arrayList.add(videoSegment);
            }
        }
        Ref.LongRef longRef = new Ref.LongRef();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            longRef.element += ((VideoSegment) it2.next()).c;
        }
        CreativeMonitorExperiment.LJII(str, new ALambdaS86S0110000_16(z, longRef, 13));
    }

    public static void LJIIJJI(long j, List list, boolean z) {
        if (C676810QZw.LIZ(list)) {
            return;
        }
        Ref.LongRef longRef = new Ref.LongRef();
        Ref.IntRef intRef = new Ref.IntRef();
        Intrinsics.checkNotNull(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            VideoSegment videoSegment = (VideoSegment) it.next();
            longRef.element += videoSegment.c;
            if (videoSegment.B) {
                intRef.element++;
            }
        }
        CreativeMonitorExperiment.LJII("edit_upload_next", new ALambdaS2S0310100_16(longRef, (Ref.LongRef) j, (long) z, (boolean) list, (List<? extends VideoSegment>) intRef, (Ref.IntRef) 2));
    }

    public static void LJIIL(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        if (z2) {
            CreativeMonitorExperiment.LJII("edit_clip", new ALambdaS26S0010000_16(z, 30));
            return;
        }
        if (z5) {
            CreativeMonitorExperiment.LJII("edit_clip_delete", new ALambdaS26S0010000_16(z, 31));
            return;
        }
        if (z3) {
            CreativeMonitorExperiment.LJII("edit_clip_complete", new ALambdaS26S0010000_16(z, 32));
        } else if (z4) {
            CreativeMonitorExperiment.LJII("edit_clip_cancel", new ALambdaS26S0010000_16(z, 33));
        } else if (z6) {
            CreativeMonitorExperiment.LJII("edit_clips_order", new ALambdaS26S0010000_16(z, 34));
        }
    }

    public static void LJIILIIL(final AVMusic aVMusic, final List list, final boolean z, final boolean z2, final String musicFrom, long j, final boolean z3) {
        long j2 = j;
        Intrinsics.checkNotNullParameter(musicFrom, "musicFrom");
        if (aVMusic != null && !C676810QZw.LIZ(list)) {
            final Ref.LongRef longRef = new Ref.LongRef();
            final Ref.IntRef intRef = new Ref.IntRef();
            final Ref.LongRef longRef2 = new Ref.LongRef();
            if (z2) {
                j2 = 0;
            }
            longRef2.element = j2;
            Intrinsics.checkNotNull(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                VideoSegment videoSegment = (VideoSegment) it.next();
                longRef.element += videoSegment.c;
                if (videoSegment.B) {
                    intRef.element++;
                }
                if (z2) {
                    longRef2.element += (long) ((videoSegment.LJ() - videoSegment.LJIIIIZZ()) / videoSegment.LJII());
                }
            }
            CreativeMonitorExperiment.LJII("edit_upload_next", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMobEventHelper$mobStartCompile$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    String str;
                    String str2;
                    String str3;
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    EventMapBuilder eventMapBuilderLIZ = StickPointMobEventHelper.LIZ();
                    eventMapBuilderLIZ.appendParam("music_id", aVMusic.getMusicId());
                    eventMapBuilderLIZ.appendParam("music_selected_from", musicFrom);
                    if (z2) {
                        str = "sync_on";
                    } else {
                        str = "sync_off";
                    }
                    eventMapBuilderLIZ.appendParam("sync_mode", str);
                    eventMapBuilderLIZ.appendParam("content_duration_ms", longRef.element);
                    eventMapBuilderLIZ.appendParam("edit_duration", longRef2.element);
                    eventMapBuilderLIZ.appendParam("is_edit", z3 ? 1 : 0);
                    if (z2) {
                        str2 = "multi_sync";
                    } else {
                        str2 = "multi_normal";
                    }
                    eventMapBuilderLIZ.appendParam("edit_type", str2);
                    eventMapBuilderLIZ.appendParam("video_cnt", list.size() - intRef.element);
                    eventMapBuilderLIZ.appendParam("pic_cnt", intRef.element);
                    int i = 1;
                    if (list.size() <= 1) {
                        i = 0;
                    }
                    eventMapBuilderLIZ.appendParam("is_multi_content", i);
                    if (z) {
                        str3 = "on";
                    } else {
                        str3 = "off";
                    }
                    eventMapBuilderLIZ.appendParam("smart_sync", str3);
                    creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
