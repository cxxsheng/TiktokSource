package com.minigame.merge.interactgame.business.account;

import X.C0IZ9;
import X.C0J6U;
import X.C487290Ix2;
import X.InterfaceC487020Iwb;
import android.app.Activity;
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
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.account.AccountService;
import com.bytedance.minigame.merge.appbase.service.protocol.interactgame.phonenumber.PhoneNumberService;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.UserInfoParams;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.manager.UserInfoRequester;
import java.util.HashMap;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS101S0210000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public final class InteractUserInfoManager extends UserInfoManager {
    public static final C487290Ix2 Companion = new Object() { // from class: X.0Ix2
    };

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractUserInfoManager(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.minigame.merge.miniapp.manager.UserInfoManager
    public void getUserTotalInfo(final JSONArray agreement, final String desc, final SimpleDataFetchListener<AccountService.ServerUserInfo> userInfoListener) {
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
            BdpLogger.i("InteractUserInfoManager", "trigger bind phone");
            ((PhoneNumberService) getAppContext().getService(PhoneNumberService.class)).requestBindPhoneNumber(new PhoneNumberService.BindPhoneListener() { // from class: X.0Iwq
                @Override // com.bytedance.minigame.merge.appbase.service.protocol.interactgame.phonenumber.PhoneNumberService.BindPhoneListener
                public final void onSuccess() {
                    this.LIZ.requestTotalInfo(agreement, desc, userInfoListener);
                }

                @Override // com.bytedance.minigame.merge.appbase.service.protocol.interactgame.phonenumber.PhoneNumberService.BindPhoneListener
                public final void onFail(int i) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fail bind phone, failType = ");
                    sb.append(i);
                    BdpLogger.i("InteractUserInfoManager", StringBuilderCache.release(sb));
                    userInfoListener.onCompleted(DataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_AUTH_DENY, null, null));
                }
            });
        } else {
            requestTotalInfo(agreement, desc, userInfoListener);
        }
    }

    public final void requestTotalInfo(JSONArray jSONArray, String str, final SimpleDataFetchListener<AccountService.ServerUserInfo> simpleDataFetchListener) {
        BdpLogger.i("InteractUserInfoManager", "request userTotalInfo permission");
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
                    authorizeManager.requestBdpAppPermission(appPermissionRequest, new AppAuthorizeCallback() { // from class: com.minigame.merge.interactgame.business.account.InteractUserInfoManager.requestTotalInfo.1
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
                            simpleDataFetchListener.onCompleted(DataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_AUTH_DENY, null, null));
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
                            this.getUserInfoRequester().LJI(z).map(new ALambdaS948S0100000_11(simpleDataFetchListener, (SimpleDataFetchListener<C0J6U>) 329)).start();
                        }
                    }, null);
                    return;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("data incomplete: ");
        sb.append(userInfo);
        BdpLogger.i("InteractUserInfoManager", StringBuilderCache.release(sb));
        simpleDataFetchListener.onCompleted(DataFetchResult.Companion.createInternalError("get host user info fail"));
    }

    @Override // com.minigame.merge.miniapp.manager.UserInfoManager
    public void requestLoginHostClient(Activity activity, final InterfaceC487020Iwb hostClientLoginListener, HashMap<String, Object> map, boolean z, String str) {
        Intrinsics.checkNotNullParameter(hostClientLoginListener, "hostClientLoginListener");
        boolean z2 = DebugUtil.DEBUG;
        if (z2) {
            BdpLogger.d("InteractUserInfoManager", "requestLoginHostClient");
        }
        if (activity == null) {
            hostClientLoginListener.onLoginFail("activity is null");
            return;
        }
        if (z && ((ForeBackgroundService) getAppContext().getService(ForeBackgroundService.class)).isBackgroundOrGoingBackground()) {
            BdpLogger.i("InteractUserInfoManager", "requestLoginHostClient when background or going background");
            hostClientLoginListener.onLoginWhenBackground();
            return;
        }
        BdpLogger.i("InteractUserInfoManager", "requestLoginHostClient when foreground");
        if (!((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).login(activity, map, new BdpLoginCallback() { // from class: X.0Iwc
            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
            public final void onSuccess(BdpUserInfo userInfo) {
                Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("host client login success, userInfo: ");
                sb.append(userInfo);
                BdpLogger.i("InteractUserInfoManager", StringBuilderCache.release(sb));
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_login_page_result", this.LIZ.getAppContext(), null, null);
                c473260IaPLIZ.LIZ.kv("result_type", "success");
                c473260IaPLIZ.LIZ();
                hostClientLoginListener.onLoginSuccess(userInfo);
                this.LIZ.setSOpenId(null);
                this.LIZ.requestOpenIdAsync().start(null);
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
            public final void onCancel(String errorCode, String msg) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Intrinsics.checkNotNullParameter(msg, "msg");
                BdpLogger.i("InteractUserInfoManager", "host client login cancel");
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_login_page_result", this.LIZ.getAppContext(), null, null);
                c473260IaPLIZ.LIZ.kv("result_type", "close");
                c473260IaPLIZ.LIZ();
                hostClientLoginListener.onLoginFail(msg);
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
            public final void onFail(String errorCode, String msg) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Intrinsics.checkNotNullParameter(msg, "msg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("host client login fail, msg: ");
                sb.append(msg);
                BdpLogger.i("InteractUserInfoManager", StringBuilderCache.release(sb));
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_login_page_result", this.LIZ.getAppContext(), null, null);
                c473260IaPLIZ.LIZ.kv("result_type", "fail");
                c473260IaPLIZ.LIZ();
                hostClientLoginListener.onLoginFail(msg);
            }
        }, getAppContext().getAppInfo().getAppId())) {
            hostClientLoginListener.onLoginUnSupport();
            return;
        }
        if (z2) {
            BdpLogger.d("InteractUserInfoManager", "triggerHostClientLogin");
        }
        hostClientLoginListener.onTriggerHostClientLogin(str);
        C0IZ9.LIZ("mp_login_page_show", getAppContext(), null, null).LIZ();
    }

    @Override // com.minigame.merge.miniapp.manager.UserInfoManager
    public void getServerUserInfo(final BdpPermission permission, final boolean z, final boolean z2, final boolean z3, final boolean z4, final SimpleDataFetchListener<AccountService.ServerUserInfo> userInfoListener) {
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
            authorizeManager.requestBdpAppPermission(appPermissionRequest, new AppAuthorizeCallback() { // from class: com.minigame.merge.interactgame.business.account.InteractUserInfoManager.getServerUserInfo.1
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
                    UserInfoParams userInfoParams = new UserInfoParams();
                    boolean z6 = z;
                    boolean z7 = z3;
                    boolean z8 = z4;
                    userInfoParams.queryWithCredentials = String.valueOf(z6);
                    if (z7) {
                        userInfoParams.queryInfoType = "anonymous";
                    }
                    userInfoParams.queryWithIds = String.valueOf(z8);
                    userInfoRequester.LJ(userInfoParams).map(new ALambdaS101S0210000_11((SimpleDataFetchListener) userInfoListener, (SimpleDataFetchListener<C0J6U>) z2, (boolean) userInfo, (BdpUserInfo) 5)).start();
                }
            }, null);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("data incomplete: ");
        sb.append(userInfo);
        BdpLogger.i("InteractUserInfoManager", StringBuilderCache.release(sb));
        userInfoListener.onCompleted(DataFetchResult.Companion.createInternalError("get host user info fail"));
    }
}
