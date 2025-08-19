package com.ss.android.ugc.aweme.specact.pendant.debug;

import com.ss.android.ugc.aweme.specact.pendant.sync.UgDebugButtonViewProvider;

/* loaded from: classes12.dex */
public final class ClearActivityButtonKeva implements UgDebugButtonViewProvider {
    public static volatile ClearActivityButtonKeva LIZ;

    public static ClearActivityButtonKeva LIZ() {
        if (LIZ == null) {
            synchronized (ClearActivityButtonKeva.class) {
                if (LIZ == null) {
                    LIZ = new ClearActivityButtonKeva();
                }
            }
        }
        return LIZ;
    }
}
