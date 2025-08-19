package com.ss.android.ugc.aweme.tools.beauty.service.impl;

import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class BeautyMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ShortVideoContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CreativeMonitorExperiment.LJII("show_beautify_entrance", new ALambdaS900S0100000_16(context, 983));
    }

    public static void LIZIZ(ShortVideoContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CreativeMonitorExperiment.LJII("show_beautify_panel", new ALambdaS141S1100000_16(context, "video_shoot_page", 57));
    }
}
