package com.bytedance.bdp.app.miniapp.se.account;

import X.C0J6U;
import X.C477330Igy;
import X.C477340Igz;
import X.C478270IiU;
import X.C478440Iil;
import X.C486970IwW;
import X.C487280Ix1;
import X.InterfaceC478490Iiq;
import X.InterfaceC487050Iwe;
import X.InterfaceC487270Ix0;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoManager;
import com.bytedance.bdp.app.miniapp.se.contextservice.phonenumber.PhoneNumberService;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.account.AccountHelper;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.manager.UserInfoManagerFlavor;
import com.tt.miniapp.mmkv.KVUtil;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import com.tt.miniapphost.process.HostProcessBridge;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS101S0210000_11;
import kotlin.jvm.internal.ALambdaS51S2000000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UserInfoManager extends ContextService<BdpAppContext> {
    public static final C487280Ix1 Companion = new Object() { // from class: X.0Ix1
    };
    public final UserInfoRequester a;
    public final Object b;
    public String sOpenId;

    public final UserInfoRequester getUserInfoRequester() {
        return this.a;
    }

    public final boolean isLogin() {
        return getHostClientUserInfo().isLogin;
    }

    public final String getLocalTmpId() {
        this.a.getClass();
        String string = KVUtil.getSharedPreferences(BdpBaseApp.getApplication(), "tmaUser").getString("anonymousId", "");
        if (string == null) {
            return "";
        }
        return string;
    }

    public final Chain<NetResult<String>> requestOpenIdAsync() {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.lock(this.b);
        Chain<NetResult<String>> chainNullJoin = chainCreate.map(new ALambdaS948S0100000_11(this, 133)).nullJoin(new ALambdaS948S0100000_11(this, 135));
        chainNullJoin.unlock(this.b);
        return chainNullJoin;
    }

    public final UserInfoManagerFlavor.UserInfo getHostClientUserInfo() {
        UserInfoManagerFlavor.UserInfo userInfo;
        Bundle userInfo2 = HostProcessBridge.getUserInfo(getAppContext().getAppInfo().getAppId());
        if (userInfo2 != null) {
            userInfo = new UserInfoManagerFlavor.UserInfo(userInfo2);
        } else {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("msg", "ipc userinfo emtpy");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.ac.use30", "recusicro2emp", "org/json/JSONException", ProfileManager.VERSION);
            }
            AppBrandMonitor.statusRate(getAppContext(), null, null, "mp_userinfo_lost", 20001, jSONObject);
            userInfo = UserInfoManagerFlavor.UserInfo.EMPTY;
            Intrinsics.checkNotNullExpressionValue(userInfo, "{\n            recordUser….UserInfo.EMPTY\n        }");
        }
        if (userInfo.noSessionOnWhenLogin()) {
            AppBrandMonitor.statusRate(getAppContext(), null, null, "mp_user_session_id_error", 1000, new JSONObject());
        }
        return userInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String requestOpenId() throws InterruptedException {
        if (!TextUtils.isEmpty(this.sOpenId)) {
            return this.sOpenId;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        requestOpenIdAsync().map(new ALambdaS587S0200000_11(objectRef, (Ref.ObjectRef<String>) countDownLatch, (CountDownLatch) 63)).start(null);
        try {
            countDownLatch.await(5L, TimeUnit.SECONDS);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.ac.use30", "reopid", "java/lang/Exception", ProfileManager.VERSION);
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestOpenIdSync fail:");
                sb.append(e.getMessage());
                BdpLogger.d("UserInfoManager", StringBuilderCache.release(sb));
            }
        }
        return (String) objectRef.element;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserInfoManager(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = new UserInfoRequester(appContext);
        this.b = new Object();
    }

    public final Chain<NetResult<String>> fetchOpenId(boolean[] isLogin) {
        Intrinsics.checkNotNullParameter(isLogin, "isLogin");
        return Chain.Companion.create().map(new ALambdaS587S0200000_11(isLogin, this, 62)).join(new ALambdaS948S0100000_11(this, 130));
    }

    public final void getOpenDataInfo(SimpleDataFetchListener<C0J6U> userInfoListener) {
        Intrinsics.checkNotNullParameter(userInfoListener, "userInfoListener");
        UserInfoRequester userInfoRequester = this.a;
        userInfoRequester.getClass();
        userInfoRequester.LJI(new C478270IiU()).map(new ALambdaS948S0100000_11(userInfoListener, (SimpleDataFetchListener<C0J6U>) 131)).start();
    }

    public final Chain<NetResult<C478440Iil>> loginMiniAppPlatform(long j, C486970IwW params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.a.LJIIIIZZ(j, params, z);
    }

    public final void requestLoginHostClient(InterfaceC487050Iwe hostClientLoginListener, HashMap<String, Object> map, String str) {
        Intrinsics.checkNotNullParameter(hostClientLoginListener, "hostClientLoginListener");
        requestLoginHostClient(getAppContext().getCurrentActivity(), hostClientLoginListener, map, true, str);
    }

    public final void getUserTotalInfo(final JSONArray agreement, final String desc, final SimpleDataFetchListener<C0J6U> userInfoListener) {
        Intrinsics.checkNotNullParameter(agreement, "agreement");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(userInfoListener, "userInfoListener");
        AccountHelper accountHelper = AccountHelper.INSTANCE;
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        String str = accountHelper.getUserInfo(appId).phoneNum;
        Intrinsics.checkNotNullExpressionValue(str, "userInfo.phoneNum");
        if (str.length() == 0) {
            BdpLogger.i("UserInfoManager", "trigger bind phone");
            ((PhoneNumberService) getAppContext().getService(PhoneNumberService.class)).requestBindPhoneNumber(new InterfaceC487270Ix0() { // from class: X.0Iwp
                @Override // X.InterfaceC487270Ix0
                public final void onSuccess() {
                    this.LIZ.requestTotalInfo(agreement, desc, userInfoListener);
                }

                @Override // X.InterfaceC487270Ix0
                public final void onFail(int i) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fail bind phone, failType = ");
                    sb.append(i);
                    BdpLogger.i("UserInfoManager", StringBuilderCache.release(sb));
                    userInfoListener.onCompleted(DataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_AUTH_DENY, null, null));
                }
            });
        } else {
            requestTotalInfo(agreement, desc, userInfoListener);
        }
    }

    public final void requestTotalInfo(JSONArray jSONArray, String str, final SimpleDataFetchListener<C0J6U> simpleDataFetchListener) {
        BdpLogger.i("UserInfoManager", "request userTotalInfo permission");
        AccountHelper accountHelper = AccountHelper.INSTANCE;
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        BdpUserInfo userInfo = accountHelper.getUserInfo(appId);
        String str2 = userInfo.phoneNum;
        Intrinsics.checkNotNullExpressionValue(str2, "userInfo.phoneNum");
        if (str2.length() != 0) {
            String str3 = userInfo.nickName;
            Intrinsics.checkNotNullExpressionValue(str3, "userInfo.nickName");
            if (str3.length() != 0) {
                String str4 = userInfo.avatarUrl;
                Intrinsics.checkNotNullExpressionValue(str4, "userInfo.avatarUrl");
                if (str4.length() != 0) {
                    AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
                    SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                    sandboxJsonObject.put("nickName", userInfo.nickName);
                    sandboxJsonObject.put("avatarUrl", userInfo.avatarUrl);
                    sandboxJsonObject.put("phoneNumber", userInfo.phoneNum);
                    sandboxJsonObject.put("agreement", jSONArray);
                    sandboxJsonObject.put("permission_desc", str);
                    builder.setExtraData(sandboxJsonObject);
                    AppPermissionRequest appPermissionRequest = new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(MiniAppPermissions.USER_TOTAL_INFO), builder.build());
                    AuthorizationService authorizationService = (AuthorizationService) getAppContext().getService(AuthorizationService.class);
                    AuthorizeManager authorizeManager = authorizationService.getAuthorizeManager();
                    final AuthorizeEventManager authorizeEventManager = authorizationService.getAuthorizeEventManager();
                    authorizeManager.requestBdpAppPermission(appPermissionRequest, new AppAuthorizeCallback() { // from class: com.bytedance.bdp.app.miniapp.se.account.UserInfoManager.requestTotalInfo.1
                        @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                        public final void onDenied(AppPermissionResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            BdpLogger.i("AppAuthorizeCallback", "userTotalInfo permission onDenied");
                            authorizeEventManager.reportAppPermissionAuthDeny(MiniAppPermissions.USER_TOTAL_INFO.getPermissionId());
                            simpleDataFetchListener.onCompleted(DataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_AUTH_DENY, null, null));
                        }

                        @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                        public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("userTotalInfo permission onFail, failType = ");
                            sb.append(result.getFailType());
                            sb.append(", msg = ");
                            sb.append(result.getErrMsg());
                            BdpLogger.i("AppAuthorizeCallback", StringBuilderCache.release(sb));
                            authorizeEventManager.reportAppPermissionAuthDeny(MiniAppPermissions.USER_TOTAL_INFO.getPermissionId());
                            if (!result.isPrivacyScopeBeyondError() && !result.isPrivacyAuthDeny()) {
                                simpleDataFetchListener.onCompleted(DataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_AUTH_DENY, null, null));
                            } else {
                                simpleDataFetchListener.onCompleted(DataFetchResult.Companion.createSpecifyCommonError(result.getResultType(), null, null));
                            }
                        }

                        @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                        public final void onGranted(AppPermissionResult result) {
                            boolean z;
                            Intrinsics.checkNotNullParameter(result, "result");
                            authorizeEventManager.reportAppPermissionSuccess(MiniAppPermissions.USER_TOTAL_INFO.getPermissionId());
                            SandboxJsonObject sandboxJsonObject2 = result.extraData;
                            if (sandboxJsonObject2 != null) {
                                z = sandboxJsonObject2.getBoolean("withPhoneNumber");
                            } else {
                                z = false;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("userTotalInfo permission onGranted, withPhoneNumber = ");
                            sb.append(z);
                            BdpLogger.i("AppAuthorizeCallback", StringBuilderCache.release(sb));
                            UserInfoRequester userInfoRequester = this.getUserInfoRequester();
                            userInfoRequester.getClass();
                            Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
                            Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(Bdp…ass.java).hostApplication");
                            TTCode code = TTCodeHolder.getCode(hostApplication);
                            String code2 = code.code;
                            String str5 = code.i;
                            String str6 = code.v;
                            Intrinsics.checkNotNullExpressionValue(code2, "code");
                            userInfoRequester.LJII(new C477330Igy(new C477340Igz(code2, z))).map(new ALambdaS51S2000000_11(str5, str6, 0)).map(new ALambdaS587S0200000_11((SimpleDataFetchListener) simpleDataFetchListener, (SimpleDataFetchListener<C0J6U>) this, (UserInfoManager) 64)).start();
                        }
                    }, null);
                    return;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("data incomplete: ");
        sb.append(userInfo);
        BdpLogger.i("UserInfoManager", StringBuilderCache.release(sb));
        simpleDataFetchListener.onCompleted(DataFetchResult.Companion.createInternalError("get host user info fail"));
    }

    public final void requestLoginMiniAppPlatform(boolean z, long j, InterfaceC478490Iiq miniAppPlatformLoginListener, InterfaceC487050Iwe interfaceC487050Iwe) {
        Intrinsics.checkNotNullParameter(miniAppPlatformLoginListener, "miniAppPlatformLoginListener");
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("UserInfoManager", "requestLoginMiniAppPlatform forceLoginHostClient:", Boolean.valueOf(z));
        }
        UserInfoManagerFlavor.UserInfo hostClientUserInfo = getHostClientUserInfo();
        String str = null;
        if (!hostClientUserInfo.isLogin) {
            if (z) {
                if (interfaceC487050Iwe == null) {
                    miniAppPlatformLoginListener.onLoginFail();
                    return;
                } else {
                    requestLoginHostClient(interfaceC487050Iwe, null, null);
                    return;
                }
            }
        } else {
            str = hostClientUserInfo.sessionId;
        }
        C486970IwW c486970IwW = new C486970IwW();
        c486970IwW.LIZ = str;
        loginMiniAppPlatform(j, c486970IwW, z).map(new ALambdaS948S0100000_11(miniAppPlatformLoginListener, 132)).start();
    }

    public final void requestLoginHostClient(Activity activity, final InterfaceC487050Iwe hostClientLoginListener, HashMap<String, Object> map, boolean z, String str) {
        Intrinsics.checkNotNullParameter(hostClientLoginListener, "hostClientLoginListener");
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("UserInfoManager", "requestLoginHostClient");
        }
        if (activity == null) {
            hostClientLoginListener.onLoginFail("activity is null");
            return;
        }
        if (z && ((ForeBackgroundService) getAppContext().getService(ForeBackgroundService.class)).isBackgroundOrGoingBackground()) {
            BdpLogger.i("UserInfoManager", "requestLoginHostClient when background or going background");
            hostClientLoginListener.onLoginWhenBackground();
            return;
        }
        BdpLogger.i("UserInfoManager", "requestLoginHostClient when foreground");
        if (!((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).login(activity, map, new BdpLoginCallback() { // from class: X.0Iwd
            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
            public final void onSuccess(BdpUserInfo userInfo) {
                Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("host client login success, userInfo: ");
                sb.append(userInfo);
                BdpLogger.i("UserInfoManager", StringBuilderCache.release(sb));
                Event.Builder builder = Event.builder("mp_login_page_result", this.LIZ.getAppContext(), null, null);
                builder.kv("result_type", "success");
                builder.flush();
                hostClientLoginListener.onLoginSuccess(userInfo);
                UserInfoManager userInfoManager = this.LIZ;
                userInfoManager.sOpenId = null;
                userInfoManager.requestOpenIdAsync().start(null);
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
            public final void onCancel(String errorCode, String msg) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Intrinsics.checkNotNullParameter(msg, "msg");
                BdpLogger.i("UserInfoManager", "host client login cancel");
                Event.Builder builder = Event.builder("mp_login_page_result", this.LIZ.getAppContext(), null, null);
                builder.kv("result_type", "close");
                builder.flush();
                hostClientLoginListener.onLoginFail(msg);
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
            public final void onFail(String errorCode, String msg) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Intrinsics.checkNotNullParameter(msg, "msg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("host client login fail, msg: ");
                sb.append(msg);
                BdpLogger.i("UserInfoManager", StringBuilderCache.release(sb));
                Event.Builder builder = Event.builder("mp_login_page_result", this.LIZ.getAppContext(), null, null);
                builder.kv("result_type", "fail");
                builder.flush();
                hostClientLoginListener.onLoginFail(msg);
            }
        }, getAppContext().getAppInfo().getAppId())) {
            hostClientLoginListener.onLoginUnSupport();
            return;
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("UserInfoManager", "triggerHostClientLogin");
        }
        hostClientLoginListener.LIZJ();
        Event.builder("mp_login_page_show", getAppContext(), null, null).flush();
    }

    public final void getServerUserInfo(final BdpPermission permission, final boolean z, final boolean z2, final boolean z3, final boolean z4, final SimpleDataFetchListener<C0J6U> userInfoListener) {
        String str;
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(userInfoListener, "userInfoListener");
        AccountHelper accountHelper = AccountHelper.INSTANCE;
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        final BdpUserInfo userInfo = accountHelper.getUserInfo(appId);
        String str2 = userInfo.nickName;
        boolean z5 = false;
        if (str2 != null && str2.length() != 0 && (str = userInfo.avatarUrl) != null && str.length() != 0) {
            AuthorizationService authorizationService = (AuthorizationService) getAppContext().getService(AuthorizationService.class);
            AuthorizeManager authorizeManager = authorizationService.getAuthorizeManager();
            final AuthorizeEventManager authorizeEventManager = authorizationService.getAuthorizeEventManager();
            AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
            builder.setNeedAuthPrivacyScopes(CollectionsKt__CollectionsJVMKt.listOf(1));
            SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
            sandboxJsonObject.put("nickName", userInfo.nickName);
            sandboxJsonObject.put("avatarUrl", userInfo.avatarUrl);
            if (z4 && z3) {
                z5 = true;
            }
            if (z5) {
                sandboxJsonObject.put("infoType", "anonymous");
            }
            builder.setExtraData(sandboxJsonObject);
            AppPermissionRequest appPermissionRequest = new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(permission), builder.build());
            final boolean zHasRequestedBefore = authorizeManager.hasRequestedBefore(permission);
            authorizeManager.requestBdpAppPermission(appPermissionRequest, new AppAuthorizeCallback() { // from class: com.bytedance.bdp.app.miniapp.se.account.UserInfoManager.getServerUserInfo.1
                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                public final void onDenied(AppPermissionResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    BdpLogger.i("AppAuthorizeCallback", "userInfo permission onDenied");
                    if ((!z3 && !zHasRequestedBefore) || !z4) {
                        authorizeEventManager.reportAppPermissionAuthDeny(permission.getPermissionId());
                    }
                    if (this.getAppContext().getAppInfo().isInteractGame()) {
                        authorizeEventManager.reportInteractGameAuthResult("user_decline");
                    }
                    userInfoListener.onCompleted(DataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_AUTH_DENY, null, null));
                }

                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                public final void onGranted(AppPermissionResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    if ((!z3 && !zHasRequestedBefore) || !z4) {
                        authorizeEventManager.reportAppPermissionSuccess(permission.getPermissionId());
                    }
                    if (this.getAppContext().getAppInfo().isInteractGame()) {
                        authorizeEventManager.reportInteractGameAuthResult("success");
                    }
                    UserInfoRequester userInfoRequester = this.getUserInfoRequester();
                    C478270IiU c478270IiU = new C478270IiU();
                    boolean z6 = z;
                    boolean z7 = z3;
                    boolean z8 = z4;
                    c478270IiU.LIZ = String.valueOf(z6);
                    if (z7) {
                        c478270IiU.LIZIZ = "anonymous";
                    }
                    c478270IiU.LIZJ = String.valueOf(z8);
                    userInfoRequester.getClass();
                    userInfoRequester.LJI(c478270IiU).map(AFLambdaS424S0000000_11.get$arr$(64)).map(new ALambdaS101S0210000_11((SimpleDataFetchListener) userInfoListener, (SimpleDataFetchListener<C0J6U>) z2, (boolean) userInfo, (BdpUserInfo) 2)).start();
                }

                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("userInfo permission onFail, failType = ");
                    sb.append(result.getFailType());
                    sb.append(", msg = ");
                    sb.append(result.getErrMsg());
                    BdpLogger.i("AppAuthorizeCallback", StringBuilderCache.release(sb));
                    if ((!z3 && !zHasRequestedBefore) || !z4) {
                        authorizeEventManager.reportAppPermissionAuthDeny(permission.getPermissionId());
                    }
                    if (this.getAppContext().getAppInfo().isInteractGame()) {
                        authorizeEventManager.reportInteractGameAuthResult("system_decline");
                    }
                    if (!result.isPrivacyScopeBeyondError() && !result.isPrivacyAuthDeny()) {
                        userInfoListener.onCompleted(DataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_AUTH_DENY, null, null));
                    } else {
                        userInfoListener.onCompleted(DataFetchResult.Companion.createSpecifyCommonError(result.getResultType(), null, null));
                    }
                }
            }, null);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("data incomplete: ");
        sb.append(userInfo);
        BdpLogger.i("UserInfoManager", StringBuilderCache.release(sb));
        userInfoListener.onCompleted(DataFetchResult.Companion.createInternalError("get host user info fail"));
    }
}
