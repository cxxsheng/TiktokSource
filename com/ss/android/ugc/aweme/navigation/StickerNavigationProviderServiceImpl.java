package com.ss.android.ugc.aweme.navigation;

import X.C690340Qvl;
import com.ss.android.ugc.aweme.sticker.service.IStickerNavigatorProviderService;

/* loaded from: classes47.dex */
public final class StickerNavigationProviderServiceImpl implements IStickerNavigatorProviderService {
    public static volatile StickerNavigationProviderServiceImpl LIZ;

    public static StickerNavigationProviderServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (StickerNavigationProviderServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new StickerNavigationProviderServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.sticker.service.IStickerNavigatorProviderService
    public final C690340Qvl LIZ() {
        return new C690340Qvl();
    }
}
