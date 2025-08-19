package com.ss.android.ugc.aweme.poi.content.manager;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS17S0000100_12;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PoiEditPageMobHelper {
    public static final void LIZIZ(long j) {
        CreativeMonitorExperiment.LJII("poi_comment_music_download", new ALambdaS17S0000100_12(j, 3));
    }

    public static final void LIZ(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("comment_pic_edit_show", new ALambdaS900S0100000_16(model, 340));
    }

    public static final void LIZJ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        CreativeMonitorExperiment.LJII(eventName, AFLambdaS365S0000000_12.get$arr$(593));
    }

    public static final void LIZLLL(VideoPublishEditModel model, boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("close_video_edit_page", new ALambdaS86S0110000_16(model, z, 8));
    }
}
