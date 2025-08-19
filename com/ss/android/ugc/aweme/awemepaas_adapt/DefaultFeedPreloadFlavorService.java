package com.ss.android.ugc.aweme.awemepaas_adapt;

import X.C00D0;
import X.C997103oM;
import com.ss.android.ugc.aweme.experiment.PushBootUploadLogExp;

/* loaded from: classes21.dex */
public final class DefaultFeedPreloadFlavorService implements IFeedPreloadFlavorService {
    public static volatile DefaultFeedPreloadFlavorService LIZ;

    public static DefaultFeedPreloadFlavorService LIZIZ() {
        if (LIZ == null) {
            synchronized (DefaultFeedPreloadFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultFeedPreloadFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IFeedPreloadFlavorService
    public final void request() {
        if (!((Boolean) PushBootUploadLogExp.LIZ.getValue()).booleanValue()) {
            C997103oM.LIZ.LJ = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IFeedPreloadFlavorService
    public final boolean LIZ(boolean z, boolean z2) {
        if (!z) {
            if (!z2 && !C00D0.LIZ) {
                return true;
            }
            return false;
        }
        return true;
    }
}
