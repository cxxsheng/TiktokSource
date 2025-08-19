package com.ss.android.ugc.aweme.specact.pendant.debug;

import com.ss.android.ugc.aweme.specact.pendant.sync.UgDebugButtonViewProvider;

/* loaded from: classes12.dex */
public final class StopTimingTask implements UgDebugButtonViewProvider {
    public static volatile StopTimingTask LIZ;

    public static StopTimingTask LIZ() {
        if (LIZ == null) {
            synchronized (StopTimingTask.class) {
                if (LIZ == null) {
                    LIZ = new StopTimingTask();
                }
            }
        }
        return LIZ;
    }
}
