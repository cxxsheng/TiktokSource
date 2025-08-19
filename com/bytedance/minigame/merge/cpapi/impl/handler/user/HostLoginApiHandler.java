package com.bytedance.minigame.merge.cpapi.impl.handler.user;

import com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsHostLoginApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class HostLoginApiHandler extends AbsHostLoginApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((HostService) getContext().getService(HostService.class)).loginHostApp(new HostService.HostAppLoginListener() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.user.HostLoginApiHandler.handleApi.1
            @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
            public void onLoginUnSupport() {
                HostLoginApiHandler.this.callbackFeatureNotSupport();
            }

            @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
            public void onLoginWhenBackground() {
                HostLoginApiHandler.this.callbackAppInBackground();
            }

            @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
            public void onLoginFail(String failReason) {
                Intrinsics.checkNotNullParameter(failReason, "failReason");
                HostLoginApiHandler.this.callbackLoginFail(failReason);
            }

            @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
            public void onLoginSuccess(BdpUserInfo userInfo) {
                Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                HostLoginApiHandler.this.callbackOk();
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HostLoginApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
