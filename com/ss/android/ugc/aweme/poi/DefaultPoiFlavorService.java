package com.ss.android.ugc.aweme.poi;

/* loaded from: classes12.dex */
public final class DefaultPoiFlavorService implements PoiFlavorService {
    public static volatile DefaultPoiFlavorService LIZ;

    public static DefaultPoiFlavorService LIZIZ() {
        if (LIZ == null) {
            synchronized (DefaultPoiFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultPoiFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.poi.PoiFlavorService
    public final void LIZ() {
    }
}
