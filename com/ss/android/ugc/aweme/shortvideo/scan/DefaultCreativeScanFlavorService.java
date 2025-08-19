package com.ss.android.ugc.aweme.shortvideo.scan;

/* loaded from: classes12.dex */
public final class DefaultCreativeScanFlavorService implements ICreativeScanFlavorService {
    public static volatile DefaultCreativeScanFlavorService LIZ;

    public static DefaultCreativeScanFlavorService LIZ() {
        if (LIZ == null) {
            synchronized (DefaultCreativeScanFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultCreativeScanFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.scan.ICreativeScanFlavorService
    public final void getRecordPermissionGuideTitleResId() {
    }
}
