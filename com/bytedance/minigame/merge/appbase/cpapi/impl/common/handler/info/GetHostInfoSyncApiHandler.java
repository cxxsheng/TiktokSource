package com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.info;

import android.os.Build;
import com.byted.mgl.minigame.merge.util.GameHostAppInfoUtil;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService;
import com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo;
import com.bytedance.bdp.appbase.service.protocol.device.RegularDeviceInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostAppUserInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.appbase.service.protocol.host.RegularHostAppInfo;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.cpapi.apt.api.cpapi.handler.AbsGetHostInfoSyncApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class GetHostInfoSyncApiHandler extends AbsGetHostInfoSyncApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        HostInfoService hostInfoService = (HostInfoService) getContext().getService(HostInfoService.class);
        DeviceInfoService deviceInfoService = (DeviceInfoService) getContext().getService(DeviceInfoService.class);
        RegularHostAppInfo regularHostAppInfo = hostInfoService.getRegularHostAppInfo();
        HostAppUserInfo hostAppUserInfo = hostInfoService.getHostAppUserInfo();
        RegularDeviceInfo regularDeviceInfo = deviceInfoService.getRegularDeviceInfo();
        RealtimeDeviceInfo realtimeDeviceInfo = deviceInfoService.getRealtimeDeviceInfo();
        AbsGetHostInfoSyncApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetHostInfoSyncApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.aid(regularHostAppInfo.getAppId());
        callbackParamBuilderCreate.channel(regularHostAppInfo.getChannel());
        callbackParamBuilderCreate.version(regularHostAppInfo.getVersionCode());
        callbackParamBuilderCreate.updateVersion(regularHostAppInfo.getUpdateVersionCode());
        callbackParamBuilderCreate.uid(hostAppUserInfo.getUserId());
        callbackParamBuilderCreate.isLogin(Boolean.valueOf(hostAppUserInfo.isLogin()));
        callbackParamBuilderCreate.did(realtimeDeviceInfo.getDeviceId());
        callbackParamBuilderCreate.osVersion(regularDeviceInfo.getOsVersion());
        String sessionId = hostAppUserInfo.getSessionId();
        if (sessionId == null) {
            sessionId = "";
        }
        callbackParamBuilderCreate.hostSession(sessionId);
        callbackParamBuilderCreate.devicePlatform(regularDeviceInfo.getOsName());
        callbackParamBuilderCreate.deviceType(Build.MODEL);
        callbackParamBuilderCreate.deviceBrand(Build.BRAND);
        callbackParamBuilderCreate.iid(GameHostAppInfoUtil.INSTANCE.getInstallId());
        callbackParamBuilderCreate.versionName(HostAppInfoUtil.getHostInfo().getVersionName());
        return buildOkResult(callbackParamBuilderCreate.build());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetHostInfoSyncApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
