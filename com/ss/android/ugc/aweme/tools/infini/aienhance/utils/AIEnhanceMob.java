package com.ss.android.ugc.aweme.tools.infini.aienhance.utils;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS114S0101000_9;
import kotlin.jvm.internal.ALambdaS28S0102000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIEnhanceMob {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(CreationData creationData, int i) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("cancel_quality_improve", new ALambdaS114S0101000_9(i, creationData, 18));
    }

    public static void LIZJ(CreationData creationData, int i) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("quality_improve_compare", new ALambdaS114S0101000_9(i, creationData, 19));
    }

    public static void LIZLLL(CreationData creationData, int i) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("save_quality_improve", new ALambdaS114S0101000_9(i, creationData, 20));
    }

    public static void LIZ(CreationData creationData, int i, int i2) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("adjust_quality_improve", new ALambdaS28S0102000_9(i, i2, creationData, 4));
    }
}
