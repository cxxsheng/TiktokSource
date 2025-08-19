package com.ss.android.ugc.aweme.services;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.port.in.ICommerceMediaService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public final class AVCommerceMediaServiceImpl implements ICommerceMediaService {
    public static volatile AVCommerceMediaServiceImpl singletonServiceImplInstanceOfSPI;
    public final Lazy serviceProxy$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(494));

    public static AVCommerceMediaServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (AVCommerceMediaServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new AVCommerceMediaServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    private final ICommerceMediaService getServiceProxy() {
        return (ICommerceMediaService) this.serviceProxy$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.port.in.ICommerceMediaService
    public boolean isCommerceChallenge() {
        return getServiceProxy().isCommerceChallenge();
    }

    @Override // com.ss.android.ugc.aweme.port.in.ICommerceMediaService
    public boolean isCommerceUser() {
        return getServiceProxy().isCommerceUser();
    }

    @Override // com.ss.android.ugc.aweme.port.in.ICommerceMediaService
    public boolean isFromTCMUploadShootWay() {
        return getServiceProxy().isFromTCMUploadShootWay();
    }

    @Override // com.ss.android.ugc.aweme.port.in.ICommerceMediaService
    public boolean shouldUseCommerceMusic() {
        return getServiceProxy().shouldUseCommerceMusic();
    }

    public static ICommerceMediaService createICommerceMediaServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommerceMediaService.class, z);
        if (serviceFromMap != null) {
            return (ICommerceMediaService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.port.in.ICommerceMediaService
    public boolean isNotCommerceMusic(Music music) {
        return getServiceProxy().isNotCommerceMusic(music);
    }

    @Override // com.ss.android.ugc.aweme.port.in.ICommerceMediaService
    public boolean shouldFilterMusic(Music music) {
        return getServiceProxy().shouldFilterMusic(music);
    }
}
