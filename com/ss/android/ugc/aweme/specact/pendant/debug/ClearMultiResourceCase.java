package com.ss.android.ugc.aweme.specact.pendant.debug;

import com.ss.android.ugc.aweme.specact.pendant.sync.UgDebugButtonViewProvider;

/* loaded from: classes12.dex */
public final class ClearMultiResourceCase implements UgDebugButtonViewProvider {
    public static volatile ClearMultiResourceCase LIZ;

    public static ClearMultiResourceCase LIZ() {
        if (LIZ == null) {
            synchronized (ClearMultiResourceCase.class) {
                if (LIZ == null) {
                    LIZ = new ClearMultiResourceCase();
                }
            }
        }
        return LIZ;
    }
}
