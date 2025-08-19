package com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint;

import X.C708640RkB;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS0S2130100_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class StickPointMobUtilsKt {
    public static final void LIZJ(String musicId, String url, boolean z, long j, boolean z2, C708640RkB c708640RkB) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(url, "url");
        CreativeMonitorExperiment.LJII("music_panel_download_music_edit_page_stream", new ALambdaS0S2130100_16(musicId, url, z, j, z2, false, c708640RkB, 1));
    }

    public static final void LIZIZ(String str, String url, boolean z, long j, boolean z2, C708640RkB c708640RkB) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (z) {
            LIZ(String.valueOf(str), url, z2, System.currentTimeMillis() - j, false, false, c708640RkB);
        } else {
            LIZJ(String.valueOf(str), url, z2, System.currentTimeMillis() - j, false, c708640RkB);
        }
    }

    public static final void LIZ(String musicId, String url, boolean z, long j, boolean z2, boolean z3, C708640RkB c708640RkB) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(url, "url");
        CreativeMonitorExperiment.LJII("music_panel_download_music_edit_page", new ALambdaS0S2130100_16(musicId, url, z, j, z2, z3, c708640RkB, 0));
    }
}
