package com.ss.android.ugc.aweme.sticker.mob;

import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS2S0020000_36;
import kotlin.jvm.internal.ALambdaS3S1020000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class PublishTextCoverMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(boolean z) {
        CreativeMonitorExperiment.LJII("download_template", new ALambdaS2S0020000_36(z, true, 1));
    }

    public static void LIZ(boolean z, boolean z2) {
        CreativeMonitorExperiment.LJII("download_recommend_title", new ALambdaS2S0020000_36(z, z2, 0));
    }

    public static void LIZJ(String key, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(key, "key");
        CreativeMonitorExperiment.LJII("download_text_font", new ALambdaS3S1020000_36(z, key, z2, 0));
    }

    public static void LIZLLL(String templateName, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(templateName, "templateName");
        CreativeMonitorExperiment.LJII("download_text_template", new ALambdaS3S1020000_36(z, templateName, z2, 1));
    }
}
