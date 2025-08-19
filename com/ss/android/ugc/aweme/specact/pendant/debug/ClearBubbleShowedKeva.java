package com.ss.android.ugc.aweme.specact.pendant.debug;

import com.ss.android.ugc.aweme.specact.pendant.sync.UgDebugButtonViewProvider;

/* loaded from: classes12.dex */
public final class ClearBubbleShowedKeva implements UgDebugButtonViewProvider {
    public static volatile ClearBubbleShowedKeva LIZ;

    public static ClearBubbleShowedKeva LIZ() {
        if (LIZ == null) {
            synchronized (ClearBubbleShowedKeva.class) {
                if (LIZ == null) {
                    LIZ = new ClearBubbleShowedKeva();
                }
            }
        }
        return LIZ;
    }
}
