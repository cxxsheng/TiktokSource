package com.ss.android.ugc.aweme.ecommerce;

/* loaded from: classes12.dex */
public final class DefaultECRecordFlavorServiceImpl implements IECRecordFlavorService {
    public static volatile DefaultECRecordFlavorServiceImpl LIZ;

    public static DefaultECRecordFlavorServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (DefaultECRecordFlavorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DefaultECRecordFlavorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ecommerce.IECRecordFlavorService
    public final void getRecordPermissionGuideTitleResId() {
    }
}
