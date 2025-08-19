package com.ss.android.ugc.aweme.mate.common;

import X.C035V;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mate.experiment.MateEnableExperiment;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS64S0010000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MateHotSwitchManager {
    public static boolean LIZ;

    public static void LIZ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (!C035V.LIZ()) {
            return;
        }
        if (LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hotSwitch from ");
            sb.append(tag);
            sb.append(", isRunning right now");
            RelationLog.i("MateHotSwitchManager", StringBuilderCache.release(sb));
            return;
        }
        LIZ = true;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("hotSwitch from ");
        sb2.append(tag);
        RelationLog.i("MateHotSwitchManager", StringBuilderCache.release(sb2));
        Map<String, Integer> map = MateEnableExperiment.LIZ;
        boolean zLIZ = MateEnableExperiment.LIZ();
        MateEnableExperiment.LIZJ();
        boolean zLIZ2 = MateEnableExperiment.LIZ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("hotSwitch from ");
        sb3.append(tag);
        sb3.append(", new value:");
        sb3.append(zLIZ2);
        sb3.append(", old value:");
        sb3.append(zLIZ);
        RelationLog.i("MateHotSwitchManager", StringBuilderCache.release(sb3));
        if (zLIZ != zLIZ2) {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS64S0010000_23(zLIZ2, 3));
        }
        LIZ = false;
    }
}
