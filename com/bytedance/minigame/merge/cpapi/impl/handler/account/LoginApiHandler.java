package com.bytedance.minigame.merge.cpapi.impl.handler.account;

import com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostAppUserInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.SimpleDataFetchListenerWrapper;
import com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService;
import com.bytedance.minigame.merge.appbase.service.protocol.platform.entity.LoginPlatformResult;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsLoginApiHandler;
import com.tt.miniapphost.util.TimeMeter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LoginApiHandler extends AbsLoginApiHandler {
    public long mStartTime;

    public final boolean requestLoginMiniAppPlatform(boolean z) {
        String sessionId;
        HostAppUserInfo hostAppUserInfo = ((HostInfoService) getContext().getService(HostInfoService.class)).getHostAppUserInfo();
        if (!hostAppUserInfo.isLogin() && z) {
            return false;
        }
        if (hostAppUserInfo.isLogin()) {
            sessionId = hostAppUserInfo.getSessionId();
        } else {
            sessionId = null;
        }
        ((PlatformService) getContext().getService(PlatformService.class)).loginPlatform(sessionId, this.mStartTime, new SimpleDataFetchListenerWrapper<LoginPlatformResult>() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.account.LoginApiHandler.requestLoginMiniAppPlatform.1
            {
                super(LoginApiHandler.this);
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
            public void onSuccess(LoginPlatformResult data) {
                Intrinsics.checkNotNullParameter(data, "data");
                LoginApiHandler.this.callbackOk(new SandboxJsonObject(data.data));
            }
        });
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsLoginApiHandler
    public void handleApi(final AbsLoginApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        this.mStartTime = TimeMeter.currentMillis();
        new BdpAppEvent.Builder("mp_login", getContext().getAppInfo()).flush();
        Boolean bool = paramParser.force;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.force");
        if (requestLoginMiniAppPlatform(bool.booleanValue())) {
            return;
        }
        ((HostService) getContext().getService(HostService.class)).loginHostApp(new HostService.HostAppLoginListener() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.account.LoginApiHandler.handleApi.1
            @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
            public void onLoginUnSupport() {
                LoginApiHandler.this.callbackFeatureNotSupport();
            }

            @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
            public void onLoginWhenBackground() {
                LoginApiHandler.this.callbackAppInBackground();
            }

            @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
            public void onLoginFail(String failReason) {
                Intrinsics.checkNotNullParameter(failReason, "failReason");
                LoginApiHandler.this.callbackInternalError(failReason);
            }

            @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
            public void onLoginSuccess(BdpUserInfo userInfo) {
                Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                LoginApiHandler loginApiHandler = LoginApiHandler.this;
                Boolean bool2 = paramParser.force;
                Intrinsics.checkNotNullExpressionValue(bool2, "paramParser.force");
                if (!loginApiHandler.requestLoginMiniAppPlatform(bool2.booleanValue())) {
                    LoginApiHandler.this.callbackInternalError("getHostSessionFail");
                }
            }
        });
    }
}
