package com.bytedance.android.xr.awemepaas_adapt;

/* loaded from: classes12.dex */
public final class DefaultIMXrtcFlavorService implements IIMXrtcFlavorService {
    public static volatile DefaultIMXrtcFlavorService LIZ;

    public static DefaultIMXrtcFlavorService LIZJ() {
        if (LIZ == null) {
            synchronized (DefaultIMXrtcFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultIMXrtcFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.xr.awemepaas_adapt.IIMXrtcFlavorService
    public final void LIZ() {
    }

    @Override // com.bytedance.android.xr.awemepaas_adapt.IIMXrtcFlavorService
    public final void LIZIZ() {
    }
}
