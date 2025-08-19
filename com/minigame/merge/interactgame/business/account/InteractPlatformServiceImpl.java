package com.minigame.merge.interactgame.business.account;

import X.C277640Anf;
import X.C483500Iqv;
import X.C487440IxH;
import X.InterfaceC486890IwO;
import X.InterfaceC487020Iwb;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.platform.GetBindPhoneListener;
import com.bytedance.minigame.merge.appbase.service.protocol.platform.HostClientLoginListener;
import com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformLoginListener;
import com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService;
import com.bytedance.minigame.merge.appbase.service.protocol.platform.entity.LoginPlatformResult;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.LoginMiniAppParams;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType;
import com.minigame.merge.interactgame.cloud.AwemeCloudRequester;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.Deprecated;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class InteractPlatformServiceImpl extends PlatformService {
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService
    public void requestGetBindPhoneNumber(boolean z, boolean z2, GetBindPhoneListener getBindPhoneListener) {
        Intrinsics.checkNotNullParameter(getBindPhoneListener, "getBindPhoneListener");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService
    public String getLocalTmpId() {
        String string = LIZIZ().getString("anonymousId", "");
        if (string == null) {
            return "";
        }
        return string;
    }

    public static SharedPreferences LIZ() {
        SharedPreferences sharedPreferences = BdpAppKVUtil.getInstance().getSharedPreferences(HostAppInfoUtil.getHostApplication(), "TmaExpansionSession");
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getInstance().getSharedP…SION_SESSION_SP\n        )");
        return sharedPreferences;
    }

    public static SharedPreferences LIZIZ() {
        SharedPreferences sharedPreferences = BdpAppKVUtil.getInstance().getSharedPreferences(HostAppInfoUtil.getHostApplication(), "tmaUser");
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getInstance()\n          …(), SpConstants.TMP_USER)");
        return sharedPreferences;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractPlatformServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService
    public String getPlatformSession(String str) {
        String appId = ((SandboxAppService) getAppContext().getService(SandboxAppService.class)).getAppId();
        if (appId == null) {
            appId = "";
        }
        return C483500Iqv.LIZIZ(appId);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService
    public void setLocalTmpId(String str) {
        LIZIZ().edit().putString("anonymousId", str).apply();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService
    public Long getPlatformSessionExpiredTime(String str) {
        String appId = ((SandboxAppService) getAppContext().getService(SandboxAppService.class)).getAppId();
        if (!TextUtils.isEmpty(appId) && appId != null) {
            try {
                return C483500Iqv.LIZ().getPlatformSessionExpiredTime(appId);
            } catch (IpcException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.pro3.int30", "gpla1sesexp1ti", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
                BdpLogger.e("InteractHostProcessBridge", "getPlatformSessionExpiredTime ipc fail", e);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService
    public void savePlatformSession(String str, String str2) throws JSONException {
        savePlatformSession(str, str2, -1L);
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        super.stateChanged(source, event);
        int i = C277640Anf.LIZ[event.ordinal()];
        if (i != 1) {
            if (i == 2 && !AwemeCloudRequester.LIZIZ.isEmpty()) {
                C487440IxH.LIZ(AwemeCloudConstant$ResultType.LifecycleDestroy, "task lifecycle already destroy", null, null, 12);
                return;
            }
            return;
        }
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS842S0100000_11(this, 355));
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService
    public void savePlatformSession(String str, String str2, long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("session", str2);
            jSONObject.put("expitedTime", j);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.int4.bu.ac.int109", "sapla1ses", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.e("PlatformService", e);
        }
        LIZ().edit().putString(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService
    public void loginPlatform(String str, long j, SimpleDataFetchListener<LoginPlatformResult> loginListener) {
        Intrinsics.checkNotNullParameter(loginListener, "loginListener");
        UserInfoManager userInfoManager = (UserInfoManager) getAppContext().getService(UserInfoManager.class);
        LoginMiniAppParams loginMiniAppParams = new LoginMiniAppParams();
        loginMiniAppParams.headerXTmaHostSessionid = str;
        userInfoManager.loginMiniAppPlatform(j, loginMiniAppParams).map(new ALambdaS587S0200000_11((SimpleDataFetchListener) loginListener, (SimpleDataFetchListener<LoginPlatformResult>) this, (InteractPlatformServiceImpl) 153)).start();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService
    @Deprecated(message = "this function is deprecated!")
    public void loginPlatform(String str, long j, PlatformLoginListener loginListener) {
        Intrinsics.checkNotNullParameter(loginListener, "loginListener");
        UserInfoManager userInfoManager = (UserInfoManager) getAppContext().getService(UserInfoManager.class);
        LoginMiniAppParams loginMiniAppParams = new LoginMiniAppParams();
        loginMiniAppParams.headerXTmaHostSessionid = str;
        userInfoManager.loginMiniAppPlatform(j, loginMiniAppParams).map(new ALambdaS948S0100000_11(loginListener, 327)).start();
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
        userInfoManager.loginMiniAppPlatform(j, loginMiniAppParams).map(new ALambdaS948S0100000_11(loginListener, 328)).start();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService
    public void requestLoginPlatform(boolean z, long j, final PlatformLoginListener platformLoginListener, final HostClientLoginListener hostClientLoginListener) {
        Intrinsics.checkNotNullParameter(platformLoginListener, "platformLoginListener");
        ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).requestLoginMiniAppPlatform(z, j, new InterfaceC486890IwO() { // from class: X.0IwP
            @Override // X.InterfaceC486890IwO
            public final void onLoginFail(String str) {
                platformLoginListener.onLoginFail(str);
            }

            @Override // X.InterfaceC486890IwO
            public final void onLoginSuccess(String session, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(session, "session");
                platformLoginListener.onLoginSuccess(session, jSONObject);
            }
        }, new InterfaceC487020Iwb() { // from class: X.0IwR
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
