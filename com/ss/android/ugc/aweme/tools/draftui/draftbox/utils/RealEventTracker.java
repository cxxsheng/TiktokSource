package com.ss.android.ugc.aweme.tools.draftui.draftbox.utils;

import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class RealEventTracker {
    public final String LIZ;
    public final Map<String, String> LIZIZ;

    public final void LIZ() {
        CreativeMonitorExperiment.LJII(this.LIZ, new ALambdaS893S0100000_9(this, 756));
    }

    public RealEventTracker(String eventName, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = eventName;
        this.LIZIZ = params;
    }
}
