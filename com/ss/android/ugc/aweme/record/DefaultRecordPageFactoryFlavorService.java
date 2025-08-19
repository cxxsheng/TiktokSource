package com.ss.android.ugc.aweme.record;

/* loaded from: classes12.dex */
public final class DefaultRecordPageFactoryFlavorService implements ISolidRecordPageFactoryFlavorService {
    public static volatile DefaultRecordPageFactoryFlavorService LIZ;

    public static DefaultRecordPageFactoryFlavorService LIZIZ() {
        if (LIZ == null) {
            synchronized (DefaultRecordPageFactoryFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultRecordPageFactoryFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.record.ISolidRecordPageFactoryFlavorService
    public final void LIZ() {
    }
}
