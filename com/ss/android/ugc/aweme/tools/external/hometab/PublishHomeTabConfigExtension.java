package com.ss.android.ugc.aweme.tools.external.hometab;

import X.C1340610ksi;
import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class PublishHomeTabConfigExtension implements IHomeTabConfigExtension {
    public static volatile PublishHomeTabConfigExtension LIZ;

    public static PublishHomeTabConfigExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (PublishHomeTabConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new PublishHomeTabConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<C1340610ksi> LIZ() {
        return C1340610ksi.class;
    }
}
