package com.minigame.merge.miniapp.manager;

import X.C0JRY;
import X.C473260IaP;
import X.C483500Iqv;
import X.C483820IrR;
import android.app.Application;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.netapi.base.DefCallerErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.appbase.service.protocol.host.HostAppUserInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.account.AccountService;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.LoginMiniAppModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.LoginMiniAppParams;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.UserInfoModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.UserInfoParams;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.UserTotalInfoObj;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.UserTotalInfoParams;
import com.tt.miniapphost.util.TimeMeter;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS85S2100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS94S0100100_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UserInfoRequester extends AbsUserInfoRequester {
    @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester
    public final String getQuery_LoginMiniApp_Anonymousid() {
        return LIZJ();
    }

    @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester
    public final String getQuery_LoginMiniApp_Deviceplatform() {
        String devicePlatform = HostAppInfoUtil.getInstance().getDevicePlatform();
        Intrinsics.checkNotNullExpressionValue(devicePlatform, "getInstance().devicePlatform");
        return devicePlatform;
    }

    @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester
    public final String getQuery_LoginMiniApp_Appid() throws ReqParamError {
        String appId = ((SandboxAppService) ((AbsUserInfoRequester) this).appContext.getService(SandboxAppService.class)).getAppId();
        if (appId != null) {
            return appId;
        }
        throw new ReqParamError("appid is null");
    }

    @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester
    public final String getQuery_OpenId_Aid() throws ReqParamError {
        String appId = HostAppInfoUtil.getInstance().getAppId();
        if (appId != null) {
            return appId;
        }
        throw new ReqParamError("aid is null");
    }

    @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester
    public final String getQuery_OpenId_Appid() throws ReqParamError {
        String appId = ((SandboxAppService) ((AbsUserInfoRequester) this).appContext.getService(SandboxAppService.class)).getAppId();
        if (appId != null) {
            return appId;
        }
        throw new ReqParamError("appid is null");
    }

    @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester
    public final String getQuery_UserInfo_Appid() throws ReqParamError {
        String appId = ((SandboxAppService) ((AbsUserInfoRequester) this).appContext.getService(SandboxAppService.class)).getAppId();
        if (appId != null) {
            return appId;
        }
        throw new ReqParamError("appid is null");
    }

    public final String LIZJ() {
        if (((AbsUserInfoRequester) this).appContext.getAppInfo().isInteractGame()) {
            String string = C0JRY.LIZIZ(((AbsUserInfoRequester) this).appContext.getApplicationContext(), "tmaUser").getString("anonymousId", "");
            if (string == null) {
                return "";
            }
            return string;
        }
        String string2 = C0JRY.LIZIZ(((AbsUserInfoRequester) this).appContext.getApplicationContext(), "mgl_user").getString("anonymousId", "");
        if (string2 == null) {
            return "";
        }
        return string2;
    }

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public final String getHostSessionParam() throws ReqParamError {
        String str = ((UserInfoManager) ((AbsUserInfoRequester) this).appContext.getService(UserInfoManager.class)).getHostClientUserInfo().LJIIIIZZ;
        if (str != null && str.length() > 0) {
            return str;
        }
        throw new ReqParamError("host session is empty");
    }

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public final String getPlatformSessionParam() throws ReqParamError {
        if (((AbsUserInfoRequester) this).appContext.getAppInfo().isInteractGame()) {
            String strLIZIZ = C483500Iqv.LIZIZ(getQuery_OpenId_Appid());
            if (strLIZIZ != null && strLIZIZ.length() > 0) {
                return strLIZIZ;
            }
            throw new ReqParamError("platform session is empty");
        }
        String strLIZJ = C483820IrR.LIZJ(getQuery_OpenId_Appid());
        if (strLIZJ != null && strLIZJ.length() > 0) {
            return strLIZJ;
        }
        throw new ReqParamError("platform session is empty");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserInfoRequester(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final Chain<NetResult<AccountService.ServerUserInfo>> LJ(UserInfoParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return requestUserInfo(params).map(AFLambdaS424S0000000_11.get$arr$(162));
    }

    public final Chain<NetResult<AccountService.ServerUserInfo>> LJI(boolean z) {
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(Bdp…ass.java).hostApplication");
        TTCode code = TTCodeHolder.getCode(hostApplication);
        String code2 = code.code;
        String str = code.i;
        String str2 = code.v;
        Intrinsics.checkNotNullExpressionValue(code2, "code");
        return requestUserTotalInfo(new UserTotalInfoParams(new UserTotalInfoObj(code2, z))).map(new ALambdaS85S2100000_11(str, str2, this, 12));
    }

    public final void LJII(String openId) {
        Intrinsics.checkNotNullParameter(openId, "openId");
        if (((AbsUserInfoRequester) this).appContext.getAppInfo().isInteractGame()) {
            C0JRY.LIZIZ(((AbsUserInfoRequester) this).appContext.getApplicationContext(), "tmaOpenid").edit().putString("openId", openId).commit();
        } else {
            C0JRY.LIZIZ(((AbsUserInfoRequester) this).appContext.getApplicationContext(), "mgl_openid").edit().putString("openId", openId).commit();
        }
    }

    public final Chain<NetResult<LoginMiniAppModel>> LIZLLL(long j, LoginMiniAppParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Chain<N> map = requestLoginMiniApp(params).map(new ALambdaS94S0100100_11(this, j, 6));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(161);
        return map.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hp5
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }

    @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester
    public final void check_UserInfo_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader) throws ReqParamError {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        if (((AbsUserInfoRequester) this).appContext.getAppInfo().isInteractGame()) {
            return;
        }
        String str = queries.get("withCredentials");
        String str2 = str;
        if (str2 != null && str2.length() != 0 && str != null && !Intrinsics.areEqual(str, "true")) {
            throw new ReqParamError("withCredentials must set true or null");
        }
    }

    public final Chain<NetResult<UserInfoModel>> LJFF(boolean z, final boolean z2, UserInfoParams params) {
        Chain<NetResult<UserInfoModel>> chainRequestUserInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        final long jCurrentMillis = TimeMeter.currentMillis();
        new C473260IaP("mp_get_user_info", ((AbsUserInfoRequester) this).appContext, null, null).LIZ();
        if (z) {
            chainRequestUserInfo = Chain.Companion.create().asMulti().appendJoin(new ALambdaS948S0100000_11(this, 460)).appendJoin(new ALambdaS587S0200000_11(this, params, 192)).combine(AFLambdaS424S0000000_11.get$arr$(164));
        } else {
            chainRequestUserInfo = requestUserInfo(params);
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnCPU();
        Chain map = chainCreate.map(new ALambdaS331S0300000_11(objectRef, (Ref.ObjectRef<HostAppUserInfo>) this, (UserInfoRequester) params, (UserInfoParams) 148)).join(new ALambdaS948S0100000_11(chainRequestUserInfo, (Chain<Throwable>) 459)).map(new Function2<Flow, NetResult<UserInfoModel>, NetResult<UserInfoModel>>() { // from class: com.minigame.merge.miniapp.manager.UserInfoRequester$requestUserInfoData$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ NetResult<UserInfoModel> invoke(Flow flow, NetResult<UserInfoModel> netResult) throws Event {
                Flow map2 = flow;
                final NetResult<UserInfoModel> param = netResult;
                Intrinsics.checkNotNullParameter(map2, "$this$map");
                Intrinsics.checkNotNullParameter(param, "param");
                UserInfoModel userInfoModel = param.data;
                if (userInfoModel != null) {
                    Intrinsics.checkNotNull(userInfoModel);
                    final UserInfoModel.DataModel dataModel = userInfoModel.data;
                    final PuppetValue puppetValueSuspendChain = map2.suspendChain();
                    SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                    sandboxJsonObject.put("nickName", dataModel.userInfo.nickName);
                    sandboxJsonObject.put("avatarUrl", dataModel.userInfo.avatarUrl);
                    AuthorizationService authorizationService = (AuthorizationService) ((AbsUserInfoRequester) this.this$0).appContext.getService(AuthorizationService.class);
                    AuthorizeManager authorizeManager = authorizationService.getAuthorizeManager();
                    final AuthorizeEventManager authorizeEventManager = authorizationService.getAuthorizeEventManager();
                    AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
                    builder.setApiName("getUserInfo");
                    builder.setExtraData(sandboxJsonObject);
                    AppPermissionRequest.RequestExtra requestExtraBuild = builder.build();
                    BdpPermission bdpPermission = MiniGamePermissions.USER_INFO;
                    AppPermissionRequest appPermissionRequest = new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(bdpPermission), requestExtraBuild);
                    final boolean zHasRequestedBefore = authorizeManager.hasRequestedBefore(bdpPermission);
                    final boolean z3 = z2;
                    final Ref.ObjectRef<HostAppUserInfo> objectRef2 = objectRef;
                    final UserInfoRequester userInfoRequester = this.this$0;
                    final long j = jCurrentMillis;
                    authorizeManager.requestBdpAppPermission(appPermissionRequest, new AppAuthorizeCallback() { // from class: X.0Iwi
                        @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                        public final void onDenied(AppPermissionResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            if (!zHasRequestedBefore) {
                                authorizeEventManager.reportAppPermissionAuthDeny(MiniGamePermissions.USER_INFO.getPermissionId());
                            }
                            ErrorCode errorCode = DefCallerErrorCode.userAuthDenyError;
                            int i = errorCode.code;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(errorCode.msg);
                            sb.append(" auth deny");
                            puppetValueSuspendChain.resume(new NetResult<>(null, new HashMap(), new ErrorInfo(i, StringBuilderCache.release(sb))));
                        }

                        @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                        public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            if (!zHasRequestedBefore) {
                                authorizeEventManager.reportAppPermissionAuthDeny(MiniGamePermissions.USER_INFO.getPermissionId());
                            }
                            ErrorCode errorCode = DefCallerErrorCode.userAuthDenyError;
                            int i = errorCode.code;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(errorCode.msg);
                            sb.append(" auth fail");
                            puppetValueSuspendChain.resume(new NetResult<>(null, new HashMap(), new ErrorInfo(i, StringBuilderCache.release(sb))));
                        }

                        @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                        public final void onGranted(AppPermissionResult result) throws JSONException {
                            Intrinsics.checkNotNullParameter(result, "result");
                            if (!zHasRequestedBefore) {
                                authorizeEventManager.reportAppPermissionSuccess(MiniGamePermissions.USER_INFO.getPermissionId());
                            }
                            if (z3) {
                                JSONObject jSONObject = dataModel.userInfo._rawJson_;
                                HostAppUserInfo hostAppUserInfo = objectRef2.element;
                                Intrinsics.checkNotNull(hostAppUserInfo);
                                jSONObject.put("userId", hostAppUserInfo.getUserId());
                                JSONObject jSONObject2 = dataModel.userInfo._rawJson_;
                                HostAppUserInfo hostAppUserInfo2 = objectRef2.element;
                                Intrinsics.checkNotNull(hostAppUserInfo2);
                                jSONObject2.put("sessionId", hostAppUserInfo2.getSessionId());
                            }
                            C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_get_user_info_result", ((AbsUserInfoRequester) userInfoRequester).appContext, null, null);
                            c473260IaPLIZ.LIZ.kv("duration", Long.valueOf(TimeMeter.currentMillis() - j));
                            c473260IaPLIZ.LIZ();
                            puppetValueSuspendChain.resume(param);
                        }
                    });
                    return (NetResult) puppetValueSuspendChain.suspend();
                }
                map2.put("check_reject", param);
                throw new Event("check_reject");
            }
        });
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(163);
        return map.catchJava(Event.class, new ICnCall() { // from class: X.0Hp6
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }

    @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester
    public final void check_LoginMiniApp_ResultValidOrThrow(LoginMiniAppModel data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader) throws RespParamError {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        LoginMiniAppModel.DataModel dataModel = data.data;
        if (dataModel.isLogin) {
            String str = dataModel.session;
            if (str != null && str.length() != 0) {
                if (data.data.sessionexpires == null) {
                    throw new RespParamError("isLogin=true but session_expires is null!");
                }
                return;
            }
            throw new RespParamError("isLogin=true but session is empty!");
        }
    }

    @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester
    public final void check_UserInfo_ResultValidOrThrow(UserInfoModel data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader) throws RespParamError {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        if (Intrinsics.areEqual(queries.get("withCredentials"), "true")) {
            String str = data.data.signature;
            if (str != null && str.length() != 0) {
                String str2 = data.data.iv;
                if (str2 != null && str2.length() != 0) {
                    String str3 = data.data.encryptedData;
                    if (str3 == null || str3.length() == 0) {
                        throw new RespParamError("withCredentials==true, encryptedData can't be empty");
                    }
                    return;
                }
                throw new RespParamError("withCredentials==true, iv can't be empty");
            }
            throw new RespParamError("withCredentials==true, signature can't be empty");
        }
    }
}
