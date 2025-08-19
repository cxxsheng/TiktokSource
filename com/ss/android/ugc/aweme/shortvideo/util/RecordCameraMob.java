package com.ss.android.ugc.aweme.shortvideo.util;

import com.bytedance.creativex.recorder.camera.api.CameraChangedLogEvent;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS44S0210000_16;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordCameraMob {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        CreativeMonitorExperiment.LJII("tool_performance_EV", new ALambdaS896S0100000_12(shortVideoContext, 824));
    }

    public static void LIZ(ShortVideoContext shortVideoContext, Pair pair) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(pair, "pair");
        CreativeMonitorExperiment.LJII("camera_focus_consume", new ALambdaS482S0200000_9(shortVideoContext, (ShortVideoContext) pair, (Pair<Integer, Integer>) 118));
    }

    public static void LIZIZ(ShortVideoContext shortVideoContext, CameraChangedLogEvent event, boolean z) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(event, "event");
        CreativeMonitorExperiment.LJII("flip_camera", new ALambdaS44S0210000_16(shortVideoContext, event, z, 13));
    }
}
