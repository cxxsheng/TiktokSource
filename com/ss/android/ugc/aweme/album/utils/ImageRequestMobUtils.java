package com.ss.android.ugc.aweme.album.utils;

import X.C2384081IEh;
import X.C2384091IEi;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS21S0000100_16;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ImageRequestMobUtils {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(long j) {
        CreativeMonitorExperiment.LJII("tool_performance_operation_cost_time", new ALambdaS21S0000100_16(j, 0));
    }

    @JvmStatic
    public static final void LIZIZ(C2384091IEi firstScreenRenderMobInfo) {
        Intrinsics.checkNotNullParameter(firstScreenRenderMobInfo, "firstScreenRenderMobInfo");
        CreativeMonitorExperiment.LJII("album_first_screen_bitmap_loaded", new ALambdaS936S0100000_52(firstScreenRenderMobInfo, 113));
    }

    @JvmStatic
    public static final void LIZJ(C2384081IEh singleRequestMobInfo) {
        Intrinsics.checkNotNullParameter(singleRequestMobInfo, "singleRequestMobInfo");
        CreativeMonitorExperiment.LJII("album_first_screen_bitmap_request", new ALambdaS936S0100000_52(singleRequestMobInfo, 114));
    }
}
