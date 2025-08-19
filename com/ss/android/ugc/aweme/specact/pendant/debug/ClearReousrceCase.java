package com.ss.android.ugc.aweme.specact.pendant.debug;

import com.ss.android.ugc.aweme.specact.pendant.sync.UgDebugButtonViewProvider;

/* loaded from: classes12.dex */
public final class ClearReousrceCase implements UgDebugButtonViewProvider {
    public static volatile ClearReousrceCase LIZ;

    public static ClearReousrceCase LIZ() {
        if (LIZ == null) {
            synchronized (ClearReousrceCase.class) {
                if (LIZ == null) {
                    LIZ = new ClearReousrceCase();
                }
            }
        }
        return LIZ;
    }
}
