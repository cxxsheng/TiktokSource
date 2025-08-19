package com.ss.android.ugc.aweme.awemepaas_adapt;

/* loaded from: classes12.dex */
public final class DefaultNoticeCommonFlavorService implements INoticeCommonFlavorService {
    public static volatile DefaultNoticeCommonFlavorService LIZ;

    public static DefaultNoticeCommonFlavorService LIZIZ() {
        if (LIZ == null) {
            synchronized (DefaultNoticeCommonFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultNoticeCommonFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.INoticeCommonFlavorService
    public final void LIZ() {
    }
}
