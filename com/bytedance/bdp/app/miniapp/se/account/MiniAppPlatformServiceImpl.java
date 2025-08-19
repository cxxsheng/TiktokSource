package com.bytedance.bdp.app.miniapp.se.account;

import X.C277680Anj;
import X.C478450Iim;
import X.C486970IwW;
import X.C487430IxG;
import X.InterfaceC478490Iiq;
import X.InterfaceC478500Iir;
import X.InterfaceC486940IwT;
import X.InterfaceC487050Iwe;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$ResultType;
import com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudRequester;
import com.bytedance.bdp.app.miniapp.se.contextservice.platform.PlatformService;
import com.bytedance.bdp.app.miniapp.se.contextservice.platform.entity.LoginError;
import com.bytedance.bdp.app.miniapp.se.contextservice.platform.entity.LoginPlatformResult;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppPlatformServiceImpl extends PlatformService {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppPlatformServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.platform.PlatformService
    public String getPlatformSession(String str) {
        String appId = ((SandboxAppService) getAppContext().getService(SandboxAppService.class)).getAppId();
        if (appId == null) {
            appId = "";
        }
        return InnerHostProcessBridge.getPlatformSession(appId);
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.platform.PlatformService
    public Long getPlatformSessionExpiredTime(String str) {
        String appId = ((SandboxAppService) getAppContext().getService(SandboxAppService.class)).getAppId();
        if (!TextUtils.isEmpty(appId) && appId != null) {
            return InnerHostProcessBridge.getPlatformSessionExpiredTime(appId);
        }
        return null;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        super.stateChanged(source, event);
        int i = C277680Anj.LIZ[event.ordinal()];
        if (i != 1) {
            if (i == 2 && !AwemeCloudRequester.LIZJ.isEmpty()) {
                C487430IxG.LIZ(AwemeCloudConstant$ResultType.LifecycleDestroy, "task lifecycle already destroy", null, null, 12);
                return;
            }
            return;
        }
        Lazy<JSONObject> lazy = UserInfoRequester.LIZIZ;
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        if (C478450Iim.LIZ(appContext)) {
            return;
        }
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS842S0100000_11(this, 202));
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.platform.PlatformService
    @Deprecated(message = "this function is deprecated!")
    public void loginPlatform(String str, long j, InterfaceC478500Iir loginListener) {
        Intrinsics.checkNotNullParameter(loginListener, "loginListener");
        UserInfoManager userInfoManager = (UserInfoManager) getAppContext().getService(UserInfoManager.class);
        C486970IwW c486970IwW = new C486970IwW();
        c486970IwW.LIZ = str;
        userInfoManager.loginMiniAppPlatform(j, c486970IwW, false).map(new ALambdaS587S0200000_11(loginListener, this, 60)).start();
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.platform.PlatformService
    public void loginPlatform(boolean z, String str, long j, ExtendDataFetchListener<LoginPlatformResult, LoginError> loginListener) {
        Intrinsics.checkNotNullParameter(loginListener, "loginListener");
        UserInfoManager userInfoManager = (UserInfoManager) getAppContext().getService(UserInfoManager.class);
        C486970IwW c486970IwW = new C486970IwW();
        c486970IwW.LIZ = str;
        userInfoManager.loginMiniAppPlatform(j, c486970IwW, z).map(new ALambdaS587S0200000_11(this, (MiniAppPlatformServiceImpl) loginListener, (ExtendDataFetchListener<LoginPlatformResult, LoginError>) 61)).start();
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.platform.PlatformService
    public void requestLoginPlatform(boolean z, long j, InterfaceC478500Iir platformLoginListener, InterfaceC486940IwT interfaceC486940IwT) {
        Intrinsics.checkNotNullParameter(platformLoginListener, "platformLoginListener");
        ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).requestLoginMiniAppPlatform(z, j, new InterfaceC478490Iiq() { // from class: X.0IwV
            @Override // X.InterfaceC478490Iiq
            public final void onLoginFail() {
                throw null;
            }

            @Override // X.InterfaceC478490Iiq
            public final void LIZ(String session) {
                Intrinsics.checkNotNullParameter(session, "session");
                throw null;
            }
        }, new InterfaceC487050Iwe() { // from class: X.0IwU
            @Override // X.InterfaceC487050Iwe
            public final void LIZJ() {
            }

            @Override // X.InterfaceC487050Iwe
            public final void onLoginFail(String str) {
            }

            @Override // X.InterfaceC487050Iwe
            public final void onLoginSuccess(BdpUserInfo userInfo) {
                Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            }

            @Override // X.InterfaceC487050Iwe
            public final void onLoginUnSupport() {
            }

            @Override // X.InterfaceC487050Iwe
            public final void onLoginWhenBackground() {
            }
        });
    }
}
