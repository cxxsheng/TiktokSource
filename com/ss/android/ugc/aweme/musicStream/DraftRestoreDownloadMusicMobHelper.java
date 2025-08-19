package com.ss.android.ugc.aweme.musicStream;

import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS23S2000000_16;
import kotlin.jvm.internal.ALambdaS3S2010000_16;
import kotlin.jvm.internal.ALambdaS7S1010000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class DraftRestoreDownloadMusicMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String musicId, String str) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        CreativeMonitorExperiment.LJII("draft_restore_download_music", new ALambdaS23S2000000_16(musicId, str, 1));
    }

    public static void LIZJ(String musicId, boolean z) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        CreativeMonitorExperiment.LJII("draft_restore_download_music", new ALambdaS7S1010000_16(z, musicId, 1));
    }

    public static void LIZLLL(String musicId, boolean z) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        CreativeMonitorExperiment.LJII("draft_restore_download_music", new ALambdaS7S1010000_16(z, musicId, 2));
    }

    public static void LIZIZ(String musicId, String str, boolean z) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        CreativeMonitorExperiment.LJII("draft_restore_download_music", new ALambdaS3S2010000_16(z, musicId, str, 0));
    }
}
