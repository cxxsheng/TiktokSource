package com.bytedance.minigame.merge.cpapi.impl.handler.im;

import com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.JoinChatGroupCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.im.ImService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsJoinChatGroupApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class JoinChatGroupApiHandler extends AbsJoinChatGroupApiHandler implements HostService.HostAppLoginListener {
    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
    public void onLoginUnSupport() {
        callbackLoginFailed();
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
    public void onLoginWhenBackground() {
        callbackLoginFailed();
    }

    private final void handleApiUserLoggedIn() {
        if (!((ImService) getContext().getService(ImService.class)).joinChatGroup(new JoinChatGroupCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.im.JoinChatGroupApiHandler$handleApiUserLoggedIn$joinGroupResult$1
            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.JoinChatGroupCallback
            public void onFailed() {
                this.this$0.callbackJoinChatGroupFailed();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.JoinChatGroupCallback
            public void onSucceed() {
                this.this$0.callbackOk();
            }
        })) {
            callbackFeatureNotSupport();
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
    public void onLoginFail(String failReason) {
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        callbackLoginFailed();
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
    public void onLoginSuccess(BdpUserInfo userInfo) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        handleApiUserLoggedIn();
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        HostService hostService = (HostService) getContext().getService(HostService.class);
        if (!((HostInfoService) getContext().getService(HostInfoService.class)).getHostAppUserInfo().isLogin()) {
            hostService.loginHostApp(this);
        } else {
            handleApiUserLoggedIn();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JoinChatGroupApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
