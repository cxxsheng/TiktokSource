package com.ss.android.ugc.aweme.commercialize.service;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.media.api.service.ICommerceMediaService;

/* loaded from: classes2.dex */
public final class CommerceMediaServiceImpl implements ICommerceMediaService {
    public static volatile CommerceMediaServiceImpl LIZ;

    public static CommerceMediaServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (CommerceMediaServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CommerceMediaServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.media.api.service.ICommerceMediaService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.commercialize.media.api.service.ICommerceMediaService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.commercialize.media.api.service.ICommerceMediaService
    public final void isCommerceChallenge() {
    }

    @Override // com.ss.android.ugc.aweme.commercialize.media.api.service.ICommerceMediaService
    public final void isCommerceUser() {
    }

    @Override // com.ss.android.ugc.aweme.commercialize.media.api.service.ICommerceMediaService
    public final void isFromTCMUploadShootWay() {
    }

    @Override // com.ss.android.ugc.aweme.commercialize.media.api.service.ICommerceMediaService
    public final void shouldUseCommerceMusic() {
    }

    public static ICommerceMediaService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommerceMediaService.class, false);
        if (serviceFromMap != null) {
            return (ICommerceMediaService) serviceFromMap;
        }
        return LIZLLL();
    }
}
