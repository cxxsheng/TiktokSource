package com.ss.android.ugc.aweme.specact.pendant.debug;

import com.ss.android.ugc.aweme.specact.pendant.sync.UgDebugButtonViewProvider;

/* loaded from: classes12.dex */
public final class ClearActivityVideoTask implements UgDebugButtonViewProvider {
    public static volatile ClearActivityVideoTask LIZ;

    public static ClearActivityVideoTask LIZ() {
        if (LIZ == null) {
            synchronized (ClearActivityVideoTask.class) {
                if (LIZ == null) {
                    LIZ = new ClearActivityVideoTask();
                }
            }
        }
        return LIZ;
    }
}
