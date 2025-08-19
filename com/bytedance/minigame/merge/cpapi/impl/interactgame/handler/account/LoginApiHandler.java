package com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.account;

import X.C0IZ9;
import X.C473260IaP;
import com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService;
import com.bytedance.bdp.appbase.account.AccountHelper;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.SimpleDataFetchListenerWrapper;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService;
import com.bytedance.minigame.merge.appbase.service.protocol.platform.entity.LoginPlatformResult;
import com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsLoginApiHandler;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import com.tt.miniapphost.util.TimeMeter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class LoginApiHandler extends AbsLoginApiHandler {
    public static final Companion Companion = new Companion();
    public long mStartTime;

    public static final class Companion {
    }

    private final void loginPlatform(String str) {
        ((PlatformService) getContext().getService(PlatformService.class)).loginPlatform(str, this.mStartTime, new SimpleDataFetchListenerWrapper<LoginPlatformResult>() { // from class: com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.account.LoginApiHandler.loginPlatform.1
            {
                super(LoginApiHandler.this);
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
            public void onSuccess(LoginPlatformResult data) {
                Intrinsics.checkNotNullParameter(data, "data");
                LoginApiHandler.this.callbackOk(new SandboxJsonObject(data.data));
            }

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.SimpleDataFetchListenerWrapper, com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
            public void onCommonError(DataFetchResult<LoginPlatformResult> operateResult) {
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                if (operateResult.isPlatformServerError()) {
                    LoginApiHandler.this.callbackServiceError(operateResult.getErrMsg(), String.valueOf(operateResult.getNetErrorCode()));
                } else {
                    super.onCommonError(operateResult);
                }
            }
        });
    }

    private final void monitorGetSessionFail(BdpUserInfo bdpUserInfo) {
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("login host success, but get userInfo: ");
        sb.append(bdpUserInfo);
        BdpLogger.e("LoginApiHandler", StringBuilderCache.release(sb));
        BdpAppContext context = getContext();
        if (bdpUserInfo.isLogin) {
            i = 1002;
        } else {
            i = 1001;
        }
        AppBrandMonitor.statusRate(context, null, null, "mp_user_session_id_error", i, new JSONObject());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsLoginApiHandler
    public void handleApi(final AbsLoginApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        this.mStartTime = TimeMeter.currentMillis();
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_login", getContext(), null, null);
        c473260IaPLIZ.LIZ.kv("force", paramParser.force);
        c473260IaPLIZ.LIZ();
        Boolean bool = paramParser.force;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.force");
        if (requestLoginMiniAppPlatform(bool.booleanValue(), null)) {
            return;
        }
        ((ExitReasonService) getContext().getService(ExitReasonService.class)).setExitReason(ExitReason.API, getApiName());
        ((HostService) getContext().getService(HostService.class)).loginHostApp(new HostService.HostAppLoginListener() { // from class: com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.account.LoginApiHandler.handleApi.1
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
                LoginApiHandler.this.callbackHostLoginFail();
            }

            @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
            public void onLoginSuccess(BdpUserInfo userInfo) {
                Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                LoginApiHandler loginApiHandler = LoginApiHandler.this;
                Boolean bool2 = paramParser.force;
                Intrinsics.checkNotNullExpressionValue(bool2, "paramParser.force");
                loginApiHandler.requestLoginMiniAppPlatform(bool2.booleanValue(), userInfo);
            }
        });
    }

    public final boolean requestLoginMiniAppPlatform(boolean z, BdpUserInfo bdpUserInfo) {
        String str;
        String str2;
        String str3;
        if (bdpUserInfo == null) {
            AccountHelper accountHelper = AccountHelper.INSTANCE;
            String appId = getContext().getAppInfo().getAppId();
            if (appId == null) {
                appId = "";
            }
            BdpUserInfo userInfo = accountHelper.getUserInfo(appId);
            if (userInfo.isLogin && ((str3 = userInfo.sessionId) == null || StringsKt__StringsKt.isBlank(str3))) {
                monitorGetSessionFail(userInfo);
            }
            if (z && !userInfo.isLogin && ((str2 = userInfo.sessionId) == null || StringsKt__StringsKt.isBlank(str2))) {
                return false;
            }
            loginPlatform(userInfo.sessionId);
            return true;
        }
        loginPlatform(bdpUserInfo.sessionId);
        if (!bdpUserInfo.isLogin || (str = bdpUserInfo.sessionId) == null || StringsKt__StringsKt.isBlank(str)) {
            monitorGetSessionFail(bdpUserInfo);
        }
        return true;
    }
}
