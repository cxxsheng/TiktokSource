package com.minigame.merge.miniapp.business.account;

import X.C0J6U;
import X.C483820IrR;
import X.InterfaceC486890IwO;
import X.InterfaceC487020Iwb;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.platform.GetBindPhoneListener;
import com.bytedance.minigame.merge.appbase.service.protocol.platform.HostClientLoginListener;
import com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformLoginListener;
import com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService;
import com.bytedance.minigame.merge.appbase.service.protocol.platform.entity.LoginPlatformResult;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.LoginMiniAppParams;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import kotlin.Deprecated;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppPlatformServiceImpl extends PlatformService {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppPlatformServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService
    public String getPlatformSession(String str) {
        String appId = ((SandboxAppService) getAppContext().getService(SandboxAppService.class)).getAppId();
        if (appId == null) {
            appId = "";
        }
        return C483820IrR.LIZJ(appId);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService
    public Long getPlatformSessionExpiredTime(String str) {
        String appId = ((SandboxAppService) getAppContext().getService(SandboxAppService.class)).getAppId();
        Long platformSessionExpiredTime = null;
        if (!TextUtils.isEmpty(appId) && appId != null) {
            try {
                platformSessionExpiredTime = C483820IrR.LIZIZ().getPlatformSessionExpiredTime(appId);
                return platformSessionExpiredTime;
            } catch (IpcException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.pro3.br.inn2", "gpla1sesexp1ti", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
                BdpLogger.e("InnerHostProcessBridge", "getPlatformSessionExpiredTime ipc fail", e);
            }
        }
        return platformSessionExpiredTime;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService
    public void requestGetBindPhoneNumber(boolean z, boolean z2, GetBindPhoneListener getBindPhoneListener) {
        Intrinsics.checkNotNullParameter(getBindPhoneListener, "getBindPhoneListener");
        throw new RuntimeException("use context.getService(AccountService::class.java).getPhoneNumberManager().getBindPhoneNumber() instead");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService
    @Deprecated(message = "this function is deprecated!")
    public void loginPlatform(String str, long j, PlatformLoginListener loginListener) {
        Intrinsics.checkNotNullParameter(loginListener, "loginListener");
        UserInfoManager userInfoManager = (UserInfoManager) getAppContext().getService(UserInfoManager.class);
        LoginMiniAppParams loginMiniAppParams = new LoginMiniAppParams();
        loginMiniAppParams.headerXTmaHostSessionid = str;
        userInfoManager.loginMiniAppPlatform(j, loginMiniAppParams).map(new ALambdaS948S0100000_11(loginListener, 332)).start();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService
    public void loginPlatform(String str, long j, SimpleDataFetchListener<LoginPlatformResult> loginListener) {
        Intrinsics.checkNotNullParameter(loginListener, "loginListener");
        UserInfoManager userInfoManager = (UserInfoManager) getAppContext().getService(UserInfoManager.class);
        LoginMiniAppParams loginMiniAppParams = new LoginMiniAppParams();
        loginMiniAppParams.headerXTmaHostSessionid = str;
        userInfoManager.loginMiniAppPlatform(j, loginMiniAppParams).map(new ALambdaS948S0100000_11(loginListener, (SimpleDataFetchListener<C0J6U>) 334)).start();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService
    public /* bridge */ /* synthetic */ void loginPlatform(String str, Boolean bool, long j, PlatformLoginListener platformLoginListener) {
        loginPlatform(str, bool.booleanValue(), j, platformLoginListener);
    }

    public void loginPlatform(String str, boolean z, long j, PlatformLoginListener loginListener) {
        Intrinsics.checkNotNullParameter(loginListener, "loginListener");
        UserInfoManager userInfoManager = (UserInfoManager) getAppContext().getService(UserInfoManager.class);
        LoginMiniAppParams loginMiniAppParams = new LoginMiniAppParams();
        loginMiniAppParams.headerXTmaHostSessionid = str;
        loginMiniAppParams.isPhoneAuth = Boolean.valueOf(z);
        userInfoManager.loginMiniAppPlatform(j, loginMiniAppParams).map(new ALambdaS948S0100000_11(loginListener, 333)).start();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService
    public void requestLoginPlatform(boolean z, long j, final PlatformLoginListener platformLoginListener, final HostClientLoginListener hostClientLoginListener) {
        Intrinsics.checkNotNullParameter(platformLoginListener, "platformLoginListener");
        ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).requestLoginMiniAppPlatform(z, j, new InterfaceC486890IwO() { // from class: X.0IwQ
            @Override // X.InterfaceC486890IwO
            public final void onLoginFail(String str) {
                platformLoginListener.onLoginFail(str);
            }

            @Override // X.InterfaceC486890IwO
            public final void onLoginSuccess(String session, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(session, "session");
                platformLoginListener.onLoginSuccess(session, jSONObject);
            }
        }, new InterfaceC487020Iwb() { // from class: X.0IwS
            @Override // X.InterfaceC487020Iwb
            public final void onTriggerHostClientLogin(String str) {
            }

            @Override // X.InterfaceC487020Iwb
            public final void onLoginUnSupport() {
                HostClientLoginListener hostClientLoginListener2 = hostClientLoginListener;
                if (hostClientLoginListener2 != null) {
                    hostClientLoginListener2.onLoginFail();
                }
            }

            @Override // X.InterfaceC487020Iwb
            public final void onLoginWhenBackground() {
                HostClientLoginListener hostClientLoginListener2 = hostClientLoginListener;
                if (hostClientLoginListener2 != null) {
                    hostClientLoginListener2.onLoginWhenBackground();
                }
            }

            @Override // X.InterfaceC487020Iwb
            public final void onLoginFail(String str) {
                HostClientLoginListener hostClientLoginListener2 = hostClientLoginListener;
                if (hostClientLoginListener2 != null) {
                    hostClientLoginListener2.onLoginFail();
                }
            }

            @Override // X.InterfaceC487020Iwb
            public final void onLoginSuccess(BdpUserInfo userInfo) {
                Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                HostClientLoginListener hostClientLoginListener2 = hostClientLoginListener;
                if (hostClientLoginListener2 != null) {
                    hostClientLoginListener2.onLoginSuccess();
                }
            }
        });
    }
}
