package com.bytedance.minigame.merge.cpapi.impl.handler.host;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOpenCustomerServiceApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class OpenCustomerServiceApiHandler extends AbsOpenCustomerServiceApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((HostRelatedService) getContext().getService(HostRelatedService.class)).openCustomerService(new HostRelatedService.OpenCustomerServiceCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.host.OpenCustomerServiceApiHandler.handleApi.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.OpenCustomerServiceCallback
            public void hostNotSupport() {
                OpenCustomerServiceApiHandler.this.callbackFeatureNotSupport();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.OpenCustomerServiceCallback
            public void onLoginFail() {
                OpenCustomerServiceApiHandler.this.callbackOnLoginFail();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.OpenCustomerServiceCallback
            public void onLoginUnSupport() {
                OpenCustomerServiceApiHandler.this.callbackOnLoginUnSupport();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.OpenCustomerServiceCallback
            public void onLoginWhenBackground() {
                OpenCustomerServiceApiHandler.this.callbackOnLoginWhenBackground();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.OpenCustomerServiceCallback
            public void onSuccess() {
                OpenCustomerServiceApiHandler.this.callbackOk();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.OpenCustomerServiceCallback
            public void onFailure(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                OpenCustomerServiceApiHandler.this.callbackOpenCustomerServiceFail(msg);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenCustomerServiceApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
