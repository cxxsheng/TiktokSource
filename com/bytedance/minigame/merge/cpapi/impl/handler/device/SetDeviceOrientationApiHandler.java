package com.bytedance.minigame.merge.cpapi.impl.handler.device;

import X.AbstractC496580JSr;
import X.C496590JSs;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.minigame.merge.miniapp.fold.service.IMglFoldScreenService;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastService;
import com.minigame.merge.miniapp.mix.UnityPluginLoadingService;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SetDeviceOrientationApiHandler extends AbstractC496580JSr {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetDeviceOrientationApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC496580JSr
    public void handleApi(C496590JSs paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (((MiniGameLiveCastService) getContext().getService(MiniGameLiveCastService.class)).isLiveAnchor()) {
            callbackCannotSetDeviceOrientationInLive();
            return;
        }
        if (((MiniAppStatusService) getContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle()) {
            callbackCannotSetDeviceOrientationXScreen();
            return;
        }
        if (((FeedDirectPlayCardService) getContext().getService(FeedDirectPlayCardService.class)).launchFromFeedDirectPlay()) {
            callbackCannotSetDeviceOrientationDirectPlay();
            return;
        }
        if (!((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).isPad() && !((IMglFoldScreenService) BdpManager.getInst().getService(IMglFoldScreenService.class)).isFoldDevice()) {
            if (((UnityPluginLoadingService) getContext().getService(UnityPluginLoadingService.class)).isLoading()) {
                callbackSetDeviceOrientationFail();
                return;
            } else {
                ((ScreenOrientationService) getContext().getService(ScreenOrientationService.class)).setScreenOrientation(Intrinsics.areEqual(paramParser.LIZIZ, "landscape"), new ALambdaS895S0100000_11(this, 47));
                return;
            }
        }
        callbackCannotSetDeviceOrientationInCurrentDeviceModel();
    }
}
