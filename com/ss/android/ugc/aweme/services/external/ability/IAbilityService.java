package com.ss.android.ugc.aweme.services.external.ability;

import X.InterfaceC675480QUt;
import com.ss.android.ugc.aweme.services.mvtheme.IMvThemeService;
import com.ss.android.ugc.aweme.services.watermark.IWaterMarkService;

/* loaded from: classes5.dex */
public interface IAbilityService {
    IAVMusicService avMusicService();

    IAVUtilsService avUtilsService();

    void cameraMarkPreOpenRoutineOver();

    IAVCameraService cameraService();

    InterfaceC675480QUt creativeVBoostService();

    IAVEffectService effectService();

    IAVInfoService infoService();

    IAVLoaderService libraryLoaderService();

    IMvThemeService mvThemeService();

    IAVProcessService processService();

    IAVTransformService transformService();

    IAVVeSdkService veSdkService();

    IWaterMarkService waterMarkService();
}
