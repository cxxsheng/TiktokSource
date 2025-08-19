package com.ss.android.ugc.aweme.shortvideo.mob;

import X.C530450KkS;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS68S1000000_17;

/* loaded from: classes10.dex */
public final class CoverMobKt {
    public static final void LIZIZ() {
        ToolsLogUtil.i(C530450KkS.LIZIZ, "cover_task", "destroyed in onDestroy");
        CreativeMonitorExperiment.LJII("cover_in_publish_page", AFLambdaS373S0000000_17.get$arr$(47));
    }

    public static final void LIZJ() {
        ToolsLogUtil.i(C530450KkS.LIZIZ, "cover_task", "destroyed in Done");
        CreativeMonitorExperiment.LJII("cover_in_publish_page", AFLambdaS373S0000000_17.get$arr$(48));
    }

    public static final void LIZLLL() {
        ToolsLogUtil.i(C530450KkS.LIZIZ, "cover_task", "create observer");
        CreativeMonitorExperiment.LJII("cover_in_publish_page", AFLambdaS373S0000000_17.get$arr$(49));
    }

    public static final void LJ() {
        ToolsLogUtil.i(C530450KkS.LIZIZ, "cover_task", "editor prepared");
        CreativeMonitorExperiment.LJII("cover_in_publish_page", AFLambdaS373S0000000_17.get$arr$(50));
    }

    public static final void LJFF() {
        ToolsLogUtil.i(C530450KkS.LIZIZ, "cover_task", "seek done");
        CreativeMonitorExperiment.LJII("cover_in_publish_page", AFLambdaS373S0000000_17.get$arr$(51));
    }

    public static final void LIZ(String str) {
        String strRelease;
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        if (str == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cover path: ");
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "cover error";
        }
        ToolsLogUtil.i(c530450KkS, "cover_task", strRelease);
        CreativeMonitorExperiment.LJII("cover_in_publish_page", new ALambdaS68S1000000_17(str, 5));
    }
}
