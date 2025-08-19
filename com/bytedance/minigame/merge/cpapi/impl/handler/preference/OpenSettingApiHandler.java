package com.bytedance.minigame.merge.cpapi.impl.handler.preference;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.preference.PreferenceService;
import com.bytedance.bdp.appbase.service.protocol.preference.ResultCallback;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOpenSettingApiHandler;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class OpenSettingApiHandler extends AbsOpenSettingApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((PreferenceService) getContext().getService(PreferenceService.class)).openSetting(false, new ResultCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.preference.OpenSettingApiHandler.handleApi.1
            @Override // com.bytedance.bdp.appbase.service.protocol.preference.ResultCallback
            public void onFailed(String extraMsg) {
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                OpenSettingApiHandler.this.callbackInternalError(extraMsg);
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.preference.ResultCallback
            public void onSucceed(JSONObject result) {
                Intrinsics.checkNotNullParameter(result, "result");
                OpenSettingApiHandler openSettingApiHandler = OpenSettingApiHandler.this;
                AbsOpenSettingApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsOpenSettingApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.authSetting(result);
                openSettingApiHandler.callbackOk(callbackParamBuilderCreate.build());
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenSettingApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
