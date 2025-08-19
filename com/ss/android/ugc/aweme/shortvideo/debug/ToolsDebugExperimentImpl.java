package com.ss.android.ugc.aweme.shortvideo.debug;

import com.ss.android.ugc.aweme.env.ToolsDebugExperiment;

/* loaded from: classes12.dex */
public final class ToolsDebugExperimentImpl implements ToolsDebugExperiment {
    public static volatile ToolsDebugExperimentImpl LIZ;

    public static ToolsDebugExperimentImpl LIZ() {
        if (LIZ == null) {
            synchronized (ToolsDebugExperimentImpl.class) {
                if (LIZ == null) {
                    LIZ = new ToolsDebugExperimentImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.env.ToolsDebugExperiment
    public final boolean isDebug() {
        return false;
    }
}
