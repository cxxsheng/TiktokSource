package com.ss.android.ugc.aweme.album.performance;

import X.C0QQO;
import X.C1868270ybm;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.ttm.player.MediaPlayer;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S0202100_16;
import kotlin.jvm.internal.ALambdaS7S0202000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ImageThumbnailMob {
    public static boolean LIZJ;
    public static long LIZLLL;
    public static final ImageThumbnailMob LIZ = new ImageThumbnailMob();
    public static final CopyOnWriteArrayList<Long> LIZIZ = new CopyOnWriteArrayList<>();
    public static boolean LJ = true;
    public static boolean LJFF = true;

    public static void LIZJ(AvAlbumModel avAlbumModel) {
        if (LJ) {
            PerfStepMonitor.LIZ.path("creative_tools_pref_path_album_first_frame", new ALambdaS900S0100000_16(avAlbumModel, 148));
        }
    }

    @JvmStatic
    public static final void LIZIZ(AvAlbumModel avAlbumModel) {
        ImageThumbnailMob imageThumbnailMob = LIZ;
        imageThumbnailMob.getClass();
        CopyOnWriteArrayList<Long> copyOnWriteArrayList = LIZIZ;
        if (!copyOnWriteArrayList.isEmpty()) {
            final double dAverageOfLong = CollectionsKt___CollectionsKt.averageOfLong(copyOnWriteArrayList);
            CreativeMonitorExperiment.LJII("tool_performance_fetch_thumbnail", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.album.performance.ImageThumbnailMob$mobFetchThumbnailTime$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    Object objValueOf;
                    long jLongValue;
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    if (Double.isNaN(dAverageOfLong)) {
                        objValueOf = -1;
                    } else {
                        objValueOf = Double.valueOf(dAverageOfLong);
                    }
                    creativeMobEvent.appendParam("ave_duration", objValueOf);
                    Long l = (Long) CollectionsKt___CollectionsKt.maxOrNull((Iterable) ImageThumbnailMob.LIZIZ);
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = -1;
                    }
                    creativeMobEvent.appendParam("max_duration", jLongValue);
                    return Unit.INSTANCE;
                }
            });
        }
        imageThumbnailMob.getClass();
        if (LJ && !LIZJ && LIZLLL > 0) {
            C1868270ybm.LIZJ.LJFF("ImageThumbnailMob", "checkHasMobFirstFrame error!");
            CreativeMonitorExperiment.LJII("event_album_first_frame_error", new ALambdaS900S0100000_16(avAlbumModel, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        }
        copyOnWriteArrayList.clear();
        LIZJ = false;
        LIZLLL = 0L;
        LJ = true;
    }

    public static void LIZ(IPerfStepMonitor.IBuilder iBuilder, AvAlbumModel avAlbumModel) {
        Intrinsics.checkNotNullParameter(iBuilder, "<this>");
        if (avAlbumModel == null) {
            return;
        }
        String str = avAlbumModel.c;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        iBuilder.param("shoot_way", str);
        String str3 = avAlbumModel.g;
        if (str3 == null) {
            str3 = "";
        }
        iBuilder.param("content_source", str3);
        String str4 = avAlbumModel.h;
        if (str4 == null) {
            str4 = "";
        }
        iBuilder.param("content_type", str4);
        String str5 = avAlbumModel.d;
        if (str5 == null) {
            str5 = "";
        }
        iBuilder.param("enter_from", str5);
        String str6 = avAlbumModel.h;
        if (str6 == null) {
            str6 = "";
        }
        iBuilder.param("content_type", str6);
        String str7 = avAlbumModel.g;
        if (str7 == null) {
            str7 = "";
        }
        iBuilder.param("content_source", str7);
        iBuilder.param("choose_scene", avAlbumModel.a);
        iBuilder.param("in_white_list_case", C0QQO.LIZIZ(avAlbumModel.a));
        String str8 = avAlbumModel.j;
        if (str8 != null) {
            str2 = str8;
        }
        iBuilder.param("enter_method_album", str2);
    }

    @JvmStatic
    public static final void LIZLLL(long j, int i, int i2, AvAlbumModel avAlbumModel) {
        boolean z;
        Long lValueOf = Long.valueOf(j);
        if (lValueOf.longValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            LIZIZ.add(Long.valueOf(lValueOf.longValue()));
        }
        ImageThumbnailMob imageThumbnailMob = LIZ;
        imageThumbnailMob.getClass();
        if (!LIZJ && LIZLLL != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (LJ) {
                PerfStepMonitor.LIZ.path("creative_tools_pref_path_album_first_frame", new ALambdaS7S0202000_16(imageThumbnailMob, avAlbumModel, i, i2, 1));
            }
            if (LJ) {
                AVPerformance.a.end(new AlbumPerfMonitor(avAlbumModel), "ImageThumbMob#mobImageLoadedTime");
            }
            CreativeMonitorExperiment.LJII("tool_performance_loaded_thumbnail_time", new ALambdaS0S0202100_16(jCurrentTimeMillis, imageThumbnailMob, i, i2, avAlbumModel, 1));
            LIZJ = true;
        }
    }
}
