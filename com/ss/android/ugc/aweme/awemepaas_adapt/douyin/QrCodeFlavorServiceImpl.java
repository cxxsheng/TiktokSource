package com.ss.android.ugc.aweme.awemepaas_adapt.douyin;

import com.ss.android.ugc.aweme.awemepaas_adapt.service.IQrCodeFlavorService;

/* loaded from: classes12.dex */
public final class QrCodeFlavorServiceImpl implements IQrCodeFlavorService {
    public static volatile QrCodeFlavorServiceImpl LIZ;

    public static QrCodeFlavorServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (QrCodeFlavorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new QrCodeFlavorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IQrCodeFlavorService
    public final boolean btnChangeStyleVisible() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IQrCodeFlavorService
    public final Integer getDouyinSloganResId() {
        return null;
    }
}
