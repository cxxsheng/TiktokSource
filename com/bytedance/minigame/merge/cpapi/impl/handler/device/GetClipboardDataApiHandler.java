package com.bytedance.minigame.merge.cpapi.impl.handler.device;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.SimpleDataFetchListenerWrapper;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.IClipboardManager;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetClipboardDataApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GetClipboardDataApiHandler extends AbsGetClipboardDataApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        IClipboardManager.DefaultImpls.getClipboardData$default(((DeviceServiceCn) getContext().getService(DeviceServiceCn.class)).getClipboardManager(), new SimpleDataFetchListenerWrapper<String>() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.device.GetClipboardDataApiHandler.handleApi.1
            {
                super(GetClipboardDataApiHandler.this);
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
            public void onSuccess(String str) {
                GetClipboardDataApiHandler getClipboardDataApiHandler = GetClipboardDataApiHandler.this;
                AbsGetClipboardDataApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetClipboardDataApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.data(str);
                getClipboardDataApiHandler.callbackOk(callbackParamBuilderCreate.build());
            }
        }, null, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetClipboardDataApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
