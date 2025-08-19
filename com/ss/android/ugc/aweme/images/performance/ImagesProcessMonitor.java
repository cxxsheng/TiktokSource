package com.ss.android.ugc.aweme.images.performance;

import X.C1776250wDM;
import X.C1G59;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.ALambdaS7S1010000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ImagesProcessMonitor {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String fileExt) {
        Intrinsics.checkNotNullParameter(fileExt, "fileExt");
        CreativeMonitorExperiment.LJII("images_edit_process_files_ext", new ALambdaS67S1000000_16(fileExt, 5));
    }

    public static void LIZ(long j, String str) {
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("images_edit_pre_process_time_cost: sceneId:");
        sb.append(str);
        sb.append(", time cost :");
        sb.append(j);
        C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb));
    }

    public static void LIZLLL(String fileExt, boolean z) {
        Intrinsics.checkNotNullParameter(fileExt, "fileExt");
        CreativeMonitorExperiment.LJII("images_edit_process_lighten_decode_success", new ALambdaS7S1010000_16(z, fileExt, 0));
    }

    public static void LJ(final int i, final long j, final String sceneId, final boolean z) {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        LIZ(j, sceneId);
        CreativeMonitorExperiment.LJII(sceneId, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.images.performance.ImagesProcessMonitor$mobTimeCost$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("scene_time", j);
                if (Intrinsics.areEqual(sceneId, "images_edit_process_music_download")) {
                    creativeMobEvent.appendParam("music_download_success", z ? 1 : 0);
                }
                creativeMobEvent.appendParam("pic_cnt", i);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZJ(final String sceneId, final long j, int i, String str, String str2, int i2) {
        final int i3;
        final String originImgPixel = str;
        final int i4 = i;
        if ((i2 & 4) != 0) {
            i4 = -1;
        }
        if ((i2 & 8) != 0) {
            i3 = -1;
        } else {
            i3 = 0;
        }
        final String renderImgPixel = "";
        if ((i2 & 16) != 0) {
            originImgPixel = "";
        }
        if ((i2 & 32) == 0) {
            renderImgPixel = str2;
        }
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        Intrinsics.checkNotNullParameter(originImgPixel, "originImgPixel");
        Intrinsics.checkNotNullParameter(renderImgPixel, "renderImgPixel");
        LIZ(j, sceneId);
        CreativeMonitorExperiment.LJII(sceneId, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.images.performance.ImagesProcessMonitor$mobImgRenderTimeCost$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("scene_time", j);
                if (Intrinsics.areEqual(sceneId, "images_edit_process_ve_rendering")) {
                    creativeMobEvent.appendParam("render_way", i4);
                }
                if (Intrinsics.areEqual(sceneId, "images_edit_process_ve_rendering") || Intrinsics.areEqual(sceneId, "images_edit_process_client_rendering")) {
                    creativeMobEvent.appendParam("origin_img_pixel", originImgPixel);
                }
                if (Intrinsics.areEqual(sceneId, "images_edit_process_ve_rendering") || Intrinsics.areEqual(sceneId, "images_edit_process_client_rendering")) {
                    creativeMobEvent.appendParam("render_img_pixel", renderImgPixel);
                }
                int i5 = i3;
                if (i5 > 0) {
                    creativeMobEvent.appendParam("pic_cnt", i5);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
