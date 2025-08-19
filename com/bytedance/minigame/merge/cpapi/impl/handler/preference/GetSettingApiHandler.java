package com.bytedance.minigame.merge.cpapi.impl.handler.preference;

import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.preference.PreferenceService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetSettingApiHandler;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class GetSettingApiHandler extends AbsGetSettingApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).requestServerPermissions(null, getContext().getAppInfo().getAppId(), "api", new ALambdaS520S0200000_48(this, ((PreferenceService) getContext().getService(PreferenceService.class)).getAuthSetting(), 3));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetSettingApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
