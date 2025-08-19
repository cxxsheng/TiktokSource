package com.ss.android.ugc.aweme.simkit.config.simkit;

import X.C13NR;
import X.C13O7;
import X.C13O8;
import X.C13OA;
import X.C20041013Mv;
import X.InterfaceC20040613Mr;
import X.InterfaceC20041313My;
import X.InterfaceC20042113Ng;
import com.ss.android.ugc.aweme.simkit.api.ICommonConfig;
import com.ss.android.ugc.aweme.simkit.model.bitrateselect.RateSettingsResponse;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.List;

/* loaded from: classes50.dex */
public class DefaultCommonConfig implements ICommonConfig {
    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public final /* synthetic */ boolean enableSurfaceView(String str) {
        return ICommonConfig.CC.$default$enableSurfaceView(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public final /* synthetic */ C13O7 getAutoBitrateSetStrategy() {
        return ICommonConfig.CC.$default$getAutoBitrateSetStrategy(this);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public final /* synthetic */ int getBitrateBusinessType() {
        return ICommonConfig.CC.$default$getBitrateBusinessType(this);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public final /* synthetic */ double getBitrateSwitchThreshold() {
        return ICommonConfig.CC.$default$getBitrateSwitchThreshold(this);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public final /* synthetic */ C13O8 getCommonParamsProcessor() {
        return ICommonConfig.CC.$default$getCommonParamsProcessor(this);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public final /* synthetic */ int getDefaultCDNTimeoutTime() {
        return ICommonConfig.CC.$default$getDefaultCDNTimeoutTime(this);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public final /* synthetic */ RateSettingsResponse getDefaultRateSettingsResponse() {
        return ICommonConfig.CC.$default$getDefaultRateSettingsResponse(this);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public final /* synthetic */ InterfaceC20041313My getForceSuperResolutionListener() {
        return ICommonConfig.CC.$default$getForceSuperResolutionListener(this);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public final /* synthetic */ int getLastNetworkSpeed() {
        return ICommonConfig.CC.$default$getLastNetworkSpeed(this);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public final /* synthetic */ int getPreloaderType() {
        return ICommonConfig.CC.$default$getPreloaderType(this);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public final /* synthetic */ RateSettingsResponse getRateSettingsResponse() {
        return ICommonConfig.CC.$default$getRateSettingsResponse(this);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public final /* synthetic */ C13NR getSharpenStrategy() {
        return ICommonConfig.CC.$default$getSharpenStrategy(this);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public final /* synthetic */ double getSpeedInBitPerSec() {
        return ICommonConfig.CC.$default$getSpeedInBitPerSec(this);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public final /* synthetic */ float getSrTimeParam() {
        return ICommonConfig.CC.$default$getSrTimeParam(this);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public final /* synthetic */ InterfaceC20040613Mr getSuperResolutionStrategy() {
        return ICommonConfig.CC.$default$getSuperResolutionStrategy(this);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public final /* synthetic */ C20041013Mv getSuperResolutionStrategyConfigV2() {
        return ICommonConfig.CC.$default$getSuperResolutionStrategyConfigV2(this);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public final /* synthetic */ InterfaceC20042113Ng getVideoUrlHookHook() {
        return ICommonConfig.CC.$default$getVideoUrlHookHook(this);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public final /* synthetic */ List getVideoUrlHooks() {
        return ICommonConfig.CC.$default$getVideoUrlHooks(this);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public final /* synthetic */ List getVideoUrlHooks(SimVideoUrlModel simVideoUrlModel, C13OA c13oa) {
        return getVideoUrlHooks();
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public final /* synthetic */ Boolean isFirstColdBoot() {
        return Boolean.FALSE;
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public final /* synthetic */ boolean isUseLastNetworkSpeed() {
        return ICommonConfig.CC.$default$isUseLastNetworkSpeed(this);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public final /* synthetic */ boolean onPreGetProperBitrate(SimVideoUrlModel simVideoUrlModel) {
        return ICommonConfig.CC.$default$onPreGetProperBitrate(this, simVideoUrlModel);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public final /* synthetic */ void setInitialSpeed(double d) {
        ICommonConfig.CC.$default$setInitialSpeed(this, d);
    }
}
