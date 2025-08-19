package com.ss.android.ugc.aweme.services;

import com.ss.android.ugc.aweme.commercialize.service.CommerceMediaServiceImpl;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.port.in.ICommerceMediaService;

/* loaded from: classes22.dex */
public final class AVCommerceMediaServiceImplDiff {
    public static final AVCommerceMediaServiceImplDiff INSTANCE = new AVCommerceMediaServiceImplDiff();

    public final ICommerceMediaService getICommerceMediaServiceInstance() {
        final com.ss.android.ugc.aweme.commercialize.media.api.service.ICommerceMediaService iCommerceMediaServiceLIZJ = CommerceMediaServiceImpl.LIZJ();
        return new ICommerceMediaService() { // from class: com.ss.android.ugc.aweme.services.AVCommerceMediaServiceImplDiff.getICommerceMediaServiceInstance.1
            @Override // com.ss.android.ugc.aweme.port.in.ICommerceMediaService
            public boolean isCommerceChallenge() {
                iCommerceMediaServiceLIZJ.isCommerceChallenge();
                return false;
            }

            @Override // com.ss.android.ugc.aweme.port.in.ICommerceMediaService
            public boolean isCommerceUser() {
                iCommerceMediaServiceLIZJ.isCommerceUser();
                return false;
            }

            @Override // com.ss.android.ugc.aweme.port.in.ICommerceMediaService
            public boolean isFromTCMUploadShootWay() {
                iCommerceMediaServiceLIZJ.isFromTCMUploadShootWay();
                return false;
            }

            @Override // com.ss.android.ugc.aweme.port.in.ICommerceMediaService
            public boolean shouldUseCommerceMusic() {
                iCommerceMediaServiceLIZJ.shouldUseCommerceMusic();
                return false;
            }

            @Override // com.ss.android.ugc.aweme.port.in.ICommerceMediaService
            public boolean isNotCommerceMusic(Music music) {
                iCommerceMediaServiceLIZJ.LIZ();
                return false;
            }

            @Override // com.ss.android.ugc.aweme.port.in.ICommerceMediaService
            public boolean shouldFilterMusic(Music music) {
                iCommerceMediaServiceLIZJ.LIZIZ();
                return false;
            }
        };
    }
}
