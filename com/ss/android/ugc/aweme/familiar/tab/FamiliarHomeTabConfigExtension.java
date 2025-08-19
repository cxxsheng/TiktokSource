package com.ss.android.ugc.aweme.familiar.tab;

import X.C2253921D3r;
import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class FamiliarHomeTabConfigExtension implements IHomeTabConfigExtension {
    public static volatile FamiliarHomeTabConfigExtension LIZ;

    public static FamiliarHomeTabConfigExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (FamiliarHomeTabConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new FamiliarHomeTabConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<C2253921D3r> LIZ() {
        return C2253921D3r.class;
    }
}
