package com.ss.android.ugc.aweme.awemepaas_adapt;

import com.ss.android.ugc.aweme.lego.WorkType;

/* loaded from: classes7.dex */
public final class DefaultHunterFlavorService implements IHunterFlavorService {
    public static volatile DefaultHunterFlavorService LIZ;

    public static DefaultHunterFlavorService LIZIZ() {
        if (LIZ == null) {
            synchronized (DefaultHunterFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultHunterFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHunterFlavorService
    public final WorkType LIZ() {
        return WorkType.BACKGROUND;
    }
}
