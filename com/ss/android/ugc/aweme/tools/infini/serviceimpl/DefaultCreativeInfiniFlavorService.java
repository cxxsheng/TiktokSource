package com.ss.android.ugc.aweme.tools.infini.serviceimpl;

/* loaded from: classes12.dex */
public final class DefaultCreativeInfiniFlavorService implements ICreativeInfiniFlavorService {
    public static volatile DefaultCreativeInfiniFlavorService LIZ;

    public static DefaultCreativeInfiniFlavorService LIZIZ() {
        if (LIZ == null) {
            synchronized (DefaultCreativeInfiniFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultCreativeInfiniFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.serviceimpl.ICreativeInfiniFlavorService
    public final void LIZ() {
    }
}
