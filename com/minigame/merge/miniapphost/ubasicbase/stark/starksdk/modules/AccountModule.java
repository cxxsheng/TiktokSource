package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import X.C0J8E;
import X.C0J8M;
import X.C472370IXo;
import X.C484160Irz;
import X.C490840J6p;
import X.C490910J6w;
import X.C490930J6y;
import X.C490940J6z;
import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService;
import com.bytedance.bdp.appbase.auth.constant.PrivacyScopeAuthorizeStatus;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager;
import com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.service.protocol.host.HostAppUserInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.appbase.service.protocol.preference.PreferenceService;
import com.bytedance.bdp.appbase.service.protocol.preference.ResultCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.account.AccountService;
import com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.GrantPhoneNumberParams;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.PhoneNumberModelV3;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.PhoneNumberParams;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.AccountModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AccountModule implements IBridgeModule {
    public final BdpAppContext LIZ;

    public AccountModule(BdpAppContext bdpAppContext) {
        this.LIZ = bdpAppContext;
    }

    @UNBridgeMethod
    public void getUcUserInfo(@UNBridgeParam UNBridgeContext uNBridgeContext) {
        getUcUserInfoWithCredentials(uNBridgeContext, false);
    }

    @UNBridgeMethod
    public void openAuthSetting(@UNBridgeParam final UNBridgeContext uNBridgeContext) {
        ((PreferenceService) this.LIZ.getService(PreferenceService.class)).openSetting(false, new ResultCallback() { // from class: X.0J6r
            @Override // com.bytedance.bdp.appbase.service.protocol.preference.ResultCallback
            public final void onFailed(String str) {
                uNBridgeContext.callBackFailed(10401, str);
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.preference.ResultCallback
            public final void onSucceed(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("openAuthSetting resutl  ");
                    sb.append(jSONObject2);
                    BdpLogger.d("AccountModule", StringBuilderCache.release(sb));
                    jSONObject2.put("authSetting", jSONObject);
                    uNBridgeContext.callBackResult(jSONObject2);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.AccountModule$8", "onSucceed", "org/json/JSONException", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onSucceed exception ");
                    sb2.append(e.getMessage());
                    BdpLogger.d("AccountModule", StringBuilderCache.release(sb2));
                    uNBridgeContext.callBackFailed(10401, "Internal error");
                }
            }
        });
    }

    @UNBridgeMethod
    public void openSetting(@UNBridgeParam UNBridgeContext uNBridgeContext) {
        if (!((Boolean) C472370IXo.LIZ("enable_account", Boolean.TRUE)).booleanValue()) {
            uNBridgeContext.callBackFailed(-1, "login disabled");
            return;
        }
        BdpAppContext appContext = this.LIZ;
        final C490910J6w c490910J6w = new C490910J6w(uNBridgeContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        C484160Irz.LIZ.getClass();
        ((com.bytedance.minigame.merge.appbase.service.protocol.preference.PreferenceService) new C490930J6y(appContext).LIZ.getService(com.bytedance.minigame.merge.appbase.service.protocol.preference.PreferenceService.class)).openSetting(new com.bytedance.minigame.merge.appbase.service.protocol.preference.ResultCallback() { // from class: X.0J6q
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.preference.ResultCallback
            public final void onFailed(String extraMsg) {
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                C0J71 c0j71 = c490910J6w;
                if (c0j71 != null) {
                    ((C490910J6w) c0j71).LIZ(extraMsg);
                }
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.preference.ResultCallback
            public final void onSucceed(JSONObject result) {
                Intrinsics.checkNotNullParameter(result, "result");
                C0J71 c0j71 = c490910J6w;
                if (c0j71 != null) {
                    C490910J6w c490910J6w2 = (C490910J6w) c0j71;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("openSetting onSuccess:");
                    sb.append(result);
                    BdpLogger.i("AccountModule", StringBuilderCache.release(sb));
                    try {
                        HashMap map = new HashMap();
                        map.put("state", "success");
                        if (result.has("scope.userInfo")) {
                            map.put("userInfoauth", Boolean.valueOf(JSONObjectProtectorUtils.getBoolean(result, "scope.userInfo")));
                            c490910J6w2.LIZ.callBackResult(map);
                        } else {
                            c490910J6w2.LIZ.callBackFailed(-1, "invalid json");
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.AccountModule$7", "osu", "org/json/JSONException", ProfileManager.VERSION);
                        c490910J6w2.LIZ.callBackFailed(-1, "invalid json");
                        BdpLogger.e("AccountModule", e.getMessage());
                    }
                }
            }
        });
    }

    @UNBridgeMethod
    public void getAuthSetting(@UNBridgeParam UNBridgeContext uNBridgeContext) throws JSONException {
        BdpLogger.d("AccountModule", "call getAuthSetting");
        JSONObject authSetting = ((PreferenceService) this.LIZ.getService(PreferenceService.class)).getAuthSetting();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("authSetting", authSetting);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("call getAuthSetting result = ");
            sb.append(jSONObject);
            BdpLogger.d("AccountModule", StringBuilderCache.release(sb));
            uNBridgeContext.callBackResult(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.acc13", "gaut1set", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("authSettings exception ");
            sb2.append(e.getMessage());
            BdpLogger.d("AccountModule", StringBuilderCache.release(sb2));
            uNBridgeContext.callBackFailed(10401, "Internal error");
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0J6x] */
    @UNBridgeMethod
    public void starkCheckSession(@UNBridgeParam final UNBridgeContext uNBridgeContext) throws JSONException {
        BdpLogger.i("AccountModule", "stark CheckSession be call");
        if (!((Boolean) C472370IXo.LIZ("enable_account", Boolean.TRUE)).booleanValue()) {
            uNBridgeContext.callBackFailed(-1, "login disabled");
            return;
        }
        BdpAppContext appContext = this.LIZ;
        ?? r4 = new Object() { // from class: X.0J6x
            public final void LIZ(String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkSession be call fail: ");
                sb.append(str);
                BdpLogger.i("AccountModule", StringBuilderCache.release(sb));
                uNBridgeContext.callBackFailed(-1, str);
            }
        };
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        C484160Irz.LIZ.getClass();
        C490940J6z c490940J6z = new C490940J6z(appContext);
        if (TextUtils.isEmpty(((PlatformService) c490940J6z.LIZ.getService(PlatformService.class)).getPlatformSession(c490940J6z.LIZ.getAppInfo().getAppId()))) {
            r4.LIZ("session not found");
            return;
        }
        BdpLogger.i("AccountModule", "checkSession be call success session");
        HashMap map = new HashMap();
        map.put("state", "success");
        uNBridgeContext.callBackResult(map);
    }

    @UNBridgeMethod
    public void getUserInfoAuth(@UNBridgeParam UNBridgeContext uNBridgeContext) {
        if (!((Boolean) C472370IXo.LIZ("enable_account", Boolean.TRUE)).booleanValue()) {
            uNBridgeContext.callBackFailed(-1, "login disabled");
            return;
        }
        BdpAppContext appContext = this.LIZ;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        C484160Irz.LIZ.getClass();
        JSONObject jsonObject = ((com.bytedance.minigame.merge.appbase.service.protocol.preference.PreferenceService) new C490930J6y(appContext).LIZ.getService(com.bytedance.minigame.merge.appbase.service.protocol.preference.PreferenceService.class)).getSetting();
        Intrinsics.checkNotNullExpressionValue(jsonObject, "jsonObject");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getUserInfoAuth:");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonObject));
        BdpLogger.i("AccountModule", StringBuilderCache.release(sb));
        try {
            HashMap map = new HashMap();
            map.put("state", "success");
            if (jsonObject.has("scope.userInfo")) {
                map.put("userInfoauth", Boolean.valueOf(JSONObjectProtectorUtils.getBoolean(jsonObject, "scope.userInfo")));
                uNBridgeContext.callBackResult(map);
            } else {
                uNBridgeContext.callBackFailed(-1, "invalid json");
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.acc13", "gusiaut1", "org/json/JSONException", ProfileManager.VERSION);
            uNBridgeContext.callBackFailed(-1, "invalid json");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void grantPhoneNumber(final UNBridgeContext uNBridgeContext) {
        BdpLogger.i("AccountModule", "grantPhoneNumber be call");
        BdpLogger.i("AccountModule", "step 0: get host session ...");
        HostAppUserInfo hostAppUserInfo = ((HostInfoService) this.LIZ.getService(HostInfoService.class)).getHostAppUserInfo();
        if (!hostAppUserInfo.isLogin()) {
            BdpLogger.d("AccountModule", "host not login, login host first");
            ((HostService) this.LIZ.getService(HostService.class)).loginHostApp(new HostService.HostAppLoginListener() { // from class: X.0J6u
                @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                public final void onLoginUnSupport() {
                    BdpLogger.i("AccountModule", "login onLoginUnSupport");
                    uNBridgeContext.callBackFailed(-1, "host login onLoginUnSupport");
                }

                @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                public final void onLoginWhenBackground() {
                    BdpLogger.i("AccountModule", "login onLoginWhenBackground");
                    uNBridgeContext.callBackFailed(-1, "host login onLoginWhenBackground");
                }

                @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                public final void onLoginFail(String str) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("login onLoginFail: ");
                    sb.append(str);
                    BdpLogger.i("AccountModule", StringBuilderCache.release(sb));
                    UNBridgeContext uNBridgeContext2 = uNBridgeContext;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("host login onLoginFail: ");
                    sb2.append(str);
                    uNBridgeContext2.callBackFailed(-1, StringBuilderCache.release(sb2));
                }

                @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                public final void onLoginSuccess(BdpUserInfo bdpUserInfo) {
                    String str = bdpUserInfo.sessionId;
                    if (str != null && !str.isEmpty()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("get hostSession: ");
                        sb.append(str);
                        BdpLogger.d("AccountModule", StringBuilderCache.release(sb));
                        this.LIZIZ.loginHelperForPhoneNumber(str, uNBridgeContext);
                        return;
                    }
                    BdpLogger.d("AccountModule", "no hostSession, return fail");
                    uNBridgeContext.callBackFailed(-1, "no hostSession");
                }
            });
            return;
        }
        BdpLogger.d("AccountModule", "host login, get session from host");
        String sessionId = hostAppUserInfo.getSessionId();
        if (sessionId != null && !sessionId.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get hostSession: ");
            sb.append(sessionId);
            BdpLogger.d("AccountModule", StringBuilderCache.release(sb));
            loginHelperForPhoneNumber(sessionId, uNBridgeContext);
            return;
        }
        BdpLogger.d("AccountModule", "no hostSession, return fail");
        uNBridgeContext.callBackFailed(-1, "no hostSession");
    }

    @UNBridgeMethod
    public void login(@UNBridgeParam UNBridgeContext uNBridgeContext, @UNBridgeParam("forceLogin") boolean z) {
        BdpLogger.i("AccountModule", "local login be call");
        if (!((Boolean) C472370IXo.LIZ("enable_account", Boolean.TRUE)).booleanValue()) {
            uNBridgeContext.callBackFailed(-1, "login disabled");
        }
    }

    public void reportPhoneNumberAuth(final UNBridgeContext uNBridgeContext, boolean z) {
        BdpLogger.i("AccountModule", "reportPhoneNumberAuth be call");
        ((UserInfoManager) this.LIZ.getService(UserInfoManager.class)).getUserInfoRequester().grantPhoneNumberV3(new GrantPhoneNumberParams(z)).map(new ICnCall() { // from class: X.0Inw
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object obj, Flow flow) throws JSONException {
                UNBridgeContext uNBridgeContext2 = uNBridgeContext;
                NetResult netResult = (NetResult) obj;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("grantPhoneNumber result ");
                sb.append(netResult.data);
                BdpLogger.i("AccountModule", StringBuilderCache.release(sb));
                T t2 = netResult.data;
                if (t2 == 0) {
                    BdpLogger.i("AccountModule", "grantPhoneNumber result is null, return fail");
                    uNBridgeContext2.callBackFailed(-3, "grantPhoneNumber be call fail");
                    return null;
                }
                int iOptInt = ((PhoneNumberModelV3) t2)._rawJson_.optInt("err_no");
                if (iOptInt != 0) {
                    BdpLogger.i("AccountModule", "grantPhoneNumber return code, code");
                    uNBridgeContext2.callBackFailed(iOptInt, "grantPhoneNumber return fail");
                    return null;
                }
                HashMap map = new HashMap(2);
                map.put("is_auth", Boolean.TRUE);
                uNBridgeContext2.callBackResult(map);
                return null;
            }
        }).start();
    }

    @UNBridgeMethod
    public void starkLogin(@UNBridgeParam final UNBridgeContext uNBridgeContext, @UNBridgeParam("forceLogin") boolean z) {
        BdpLogger.i("AccountModule", "stark login be call");
        if (!((Boolean) C472370IXo.LIZ("enable_account", Boolean.TRUE)).booleanValue()) {
            uNBridgeContext.callBackFailed(-1, "login disabled");
        } else {
            C0J8E.LIZ(this.LIZ, z, false, new C0J8M() { // from class: X.0J6t
                @Override // X.C0J8M
                public final void onLoginFail(String str) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("login be call fail: ");
                    sb.append(str);
                    BdpLogger.i("AccountModule", StringBuilderCache.release(sb));
                    uNBridgeContext.callBackFailed(-1, str);
                }

                @Override // X.C0J8M
                public final void onLoginSuccess(String str, String str2, String str3, String str4, Boolean bool) throws JSONException {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("login be call : ");
                    sb.append(str);
                    BdpLogger.i("AccountModule", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("login be call : ");
                    sb2.append(str2);
                    BdpLogger.i("AccountModule", StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("login be call : ");
                    sb3.append(bool);
                    BdpLogger.i("AccountModule", StringBuilderCache.release(sb3));
                    HashMap map = new HashMap();
                    map.put("state", "success");
                    map.put("code", str);
                    map.put("anonymousCode", str2);
                    map.put("isLogin", bool);
                    uNBridgeContext.callBackResult(map);
                }
            });
        }
    }

    @UNBridgeMethod
    public void getUcUserInfoWithCredentials(@UNBridgeParam UNBridgeContext uNBridgeContext, @UNBridgeParam("withCredentials") boolean z) {
        BdpLogger.i("AccountModule", "getUcUserInfo be call");
        if (!((Boolean) C472370IXo.LIZ("enable_account", Boolean.TRUE)).booleanValue()) {
            uNBridgeContext.callBackFailed(-1, "login disabled");
            return;
        }
        BdpAppContext appContext = this.LIZ;
        final C490840J6p c490840J6p = new C490840J6p(uNBridgeContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        ((AccountService) appContext.getService(AccountService.class)).getServerUserInfo(z, false, true, new SimpleDataFetchListener<AccountService.ServerUserInfo>() { // from class: X.0J6o
            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
            public final void onCommonError(DataFetchResult<AccountService.ServerUserInfo> operateResult) {
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                C0J70 c0j70 = c490840J6p;
                if (c0j70 != null) {
                    String failureDescription = operateResult.getFailureDescription();
                    ((C490840J6p) c0j70).LIZ.callBackFailed(-1, failureDescription);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getUcUserInfo fail:");
                    sb.append(failureDescription);
                    BdpLogger.i("AccountModule", StringBuilderCache.release(sb));
                }
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
            public final void onSuccess(AccountService.ServerUserInfo serverUserInfo) throws JSONException {
                AccountService.ServerUserInfo data = serverUserInfo;
                Intrinsics.checkNotNullParameter(data, "data");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("userInfo", data.getUserInfo());
                jSONObject.put("rawData", data.getRawData());
                jSONObject.put("encryptedData", data.getEncryptedData());
                jSONObject.put("iv", data.getIv());
                jSONObject.put("signature", data.getSignature());
                jSONObject.put("signature", data.getSignature());
                jSONObject.put("cloudId", data.getCloudId());
                C0J70 c0j70 = c490840J6p;
                if (c0j70 != null) {
                    C490840J6p c490840J6p2 = (C490840J6p) c0j70;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getUcUserInfo be call success: ");
                    sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    BdpLogger.i("AccountModule", StringBuilderCache.release(sb));
                    HashMap map = new HashMap();
                    map.put("state", "success");
                    try {
                        if (jSONObject.has("signature")) {
                            map.put("signature", jSONObject.optString("signature"));
                        }
                        if (jSONObject.has("encryptedData")) {
                            map.put("encryptedData", jSONObject.optString("encryptedData"));
                        }
                        if (jSONObject.has("iv")) {
                            map.put("iv", jSONObject.optString("iv"));
                        }
                        if (jSONObject.has("cloudId")) {
                            map.put("cloudId", jSONObject.optString("cloudId"));
                        }
                    } catch (JSONException e) {
                        e = e;
                    }
                    try {
                        if (jSONObject.has("userInfo")) {
                            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "userInfo");
                            if (!jSONObject2.has("avatarUrl")) {
                                map.put("avatarUrl", "");
                            } else {
                                map.put("avatarUrl", JSONObjectProtectorUtils.getString(jSONObject2, "avatarUrl"));
                            }
                            if (jSONObject2.has("nickName")) {
                                map.put("nickName", JSONObjectProtectorUtils.getString(jSONObject2, "nickName"));
                            } else {
                                map.put("nickName", "");
                            }
                            if (jSONObject2.has("gender")) {
                                map.put("gender", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject2, "gender")));
                            } else {
                                map.put("gender", 0);
                            }
                            if (jSONObject2.has("city")) {
                                map.put("city", JSONObjectProtectorUtils.getString(jSONObject2, "city"));
                            } else {
                                map.put("city", "");
                            }
                            if (jSONObject2.has("province")) {
                                map.put("province", JSONObjectProtectorUtils.getString(jSONObject2, "province"));
                            } else {
                                map.put("province", "");
                            }
                            if (jSONObject2.has("country")) {
                                map.put("country", JSONObjectProtectorUtils.getString(jSONObject2, "country"));
                            } else {
                                map.put("country", "");
                            }
                            if (jSONObject2.has("language")) {
                                map.put("language", JSONObjectProtectorUtils.getString(jSONObject2, "language"));
                            } else {
                                map.put("language", "");
                            }
                            c490840J6p2.LIZ.callBackResult(map);
                            return;
                        }
                        c490840J6p2.LIZ.callBackFailed(-1, "userInfo is null");
                    } catch (JSONException e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.AccountModule$6", "osu", "org/json/JSONException", ProfileManager.VERSION);
                        c490840J6p2.LIZ.callBackFailed(-1, "inner error");
                        BdpLogger.e("AccountModule", e.getMessage());
                    }
                }
            }
        });
    }

    public void loginHelperForPhoneNumber(String str, final UNBridgeContext uNBridgeContext) {
        BdpLogger.i("AccountModule", "step 1: getPhoneNumber ...");
        final TTCode code = TTCodeHolder.getCode(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication());
        ((UserInfoManager) this.LIZ.getService(UserInfoManager.class)).getUserInfoRequester().requestPhoneNumberV3(new PhoneNumberParams(str, code.code)).map(new ICnCall() { // from class: X.0wqq
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object obj, Flow flow) throws JSONException {
                final AccountModule accountModule = this.LIZ;
                final UNBridgeContext uNBridgeContext2 = uNBridgeContext;
                TTCode tTCode = code;
                NetResult netResult = (NetResult) obj;
                accountModule.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getPhoneNumber result ");
                sb.append(netResult.data);
                BdpLogger.i("AccountModule", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getPhoneNumber result ");
                sb2.append(netResult.errInfo.errCode);
                sb2.append(", ");
                sb2.append(netResult.errInfo.msg);
                BdpLogger.i("AccountModule", StringBuilderCache.release(sb2));
                T t2 = netResult.data;
                if (t2 == 0) {
                    BdpLogger.i("AccountModule", "getPhoneNumber result is null, return fail");
                    uNBridgeContext2.callBackFailed(-4, "getPhoneNumber be call fail");
                    return null;
                }
                JSONObject jSONObjectOptJSONObject = ((PhoneNumberModelV3) t2)._rawJson_.optJSONObject("data");
                if (jSONObjectOptJSONObject == null) {
                    BdpLogger.i("AccountModule", "getPhoneNumber data is null from server");
                    uNBridgeContext2.callBackFailed(-4, "getPhoneNumber data is null from server");
                    return null;
                }
                boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("is_auth");
                String strAESDecrypt = SafetyUtil.AESDecrypt(tTCode.i, tTCode.v, jSONObjectOptJSONObject.optString("sec_phone"));
                if (strAESDecrypt != null && !strAESDecrypt.isEmpty()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strAESDecrypt.substring(0, 3));
                    sb3.append("******");
                    sb3.append(strAESDecrypt.substring(9, 11));
                    String strRelease = StringBuilderCache.release(sb3);
                    if (!zOptBoolean) {
                        BdpLogger.i("AccountModule", "step 2: show grant dialog...");
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("getPhoneNumber secPhoneNumber: ");
                        sb4.append(strRelease);
                        BdpLogger.i("AccountModule", StringBuilderCache.release(sb4));
                        AuthorizeUIManager authorizeUIManager = ((AuthorizationService) accountModule.LIZ.getService(AuthorizationService.class)).getAuthorizeUIManager();
                        ArrayList arrayList = new ArrayList();
                        PermissionInfoEntity.Builder builder = new PermissionInfoEntity.Builder();
                        builder.setPermissionKey(strRelease);
                        builder.setPermissionName("你的手机号");
                        builder.setPermissionSuffix("用于为你提供游戏账号绑定和登录等相关服务");
                        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                        sandboxJsonObject.put("phoneNumber", strRelease);
                        sandboxJsonObject.put("phoneNumberDoc", "用于为你提供游戏账号绑定和登录等相关服务");
                        builder.setExtraData(sandboxJsonObject);
                        builder.setPermissionType(PermissionInfoEntity.PermissionType.DEFAULT_CHOSEN);
                        arrayList.add(builder.build());
                        AuthViewProperty authViewPropertyCreateAuthViewProperty = authorizeUIManager.createAuthViewProperty(2, arrayList, (Integer) null, PrivacyScopeAuthorizeStatus.DO_NOT_NEED_AUTHORIZE);
                        if (authViewPropertyCreateAuthViewProperty == null) {
                            BdpLogger.i("AccountModule", "authViewProperty is null");
                            uNBridgeContext2.callBackFailed(-3, "grant auth authViewProperty error");
                            return null;
                        }
                        authViewPropertyCreateAuthViewProperty.cancelText = "拒绝";
                        authViewPropertyCreateAuthViewProperty.allowText = "允许";
                        authViewPropertyCreateAuthViewProperty.style.layout.bottomLayoutVisibility = 8;
                        Activity currentActivity = accountModule.LIZ.getCurrentActivity();
                        Objects.requireNonNull(currentActivity);
                        authorizeUIManager.showAuthDialog(currentActivity, authViewPropertyCreateAuthViewProperty, new AppAuthResultListener() { // from class: X.0J6v
                            @Override // com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener
                            public final void onError(String str2) {
                                BdpLogger.i("AccountModule", "request permission onFail");
                                uNBridgeContext2.callBackFailed(-3, "get phone number grant fail");
                            }

                            @Override // com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener
                            public final void onDenied(List<AppAuthResultListener.PermissionEntity> list, SandboxJsonObject sandboxJsonObject2) throws JSONException {
                                BdpLogger.i("AccountModule", "request permission onDenied");
                                HashMap map = new HashMap(2);
                                map.put("is_auth", Boolean.FALSE);
                                uNBridgeContext2.callBackResult(map);
                            }

                            @Override // com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener
                            public final void onGranted(List<AppAuthResultListener.PermissionEntity> list, SandboxJsonObject sandboxJsonObject2) {
                                BdpLogger.i("AccountModule", "request permission onGranted");
                                accountModule.reportPhoneNumberAuth(uNBridgeContext2, true);
                            }
                        });
                        return null;
                    }
                    HashMap map = new HashMap(2);
                    map.put("is_auth", Boolean.TRUE);
                    uNBridgeContext2.callBackResult(map);
                    return null;
                }
                BdpLogger.d("AccountModule", "get phoneNumber is null  from server, return fail");
                uNBridgeContext2.callBackFailed(-4, "getPhoneNumber is null from server");
                return null;
            }
        }).start();
    }

    @UNBridgeMethod
    public void doLogin(@UNBridgeParam final UNBridgeContext uNBridgeContext, @UNBridgeParam("forceLogin") boolean z, final boolean z2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doLogin with auth ");
        sb.append(z2);
        BdpLogger.i("AccountModule", StringBuilderCache.release(sb));
        C0J8E.LIZ(this.LIZ, z, z2, new C0J8M() { // from class: X.0J6s
            @Override // X.C0J8M
            public final void onLoginFail(String str) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("login be call fail: ");
                sb2.append(str);
                BdpLogger.i("AccountModule", StringBuilderCache.release(sb2));
                uNBridgeContext.callBackFailed(-1, str);
            }

            @Override // X.C0J8M
            public final void onLoginSuccess(String str, String str2, String str3, String str4, Boolean bool) throws JSONException {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("login be call : ");
                sb2.append(str);
                BdpLogger.i("AccountModule", StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("login be call : ");
                sb3.append(str2);
                BdpLogger.i("AccountModule", StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("login be call : ");
                sb4.append(bool);
                BdpLogger.i("AccountModule", StringBuilderCache.release(sb4));
                HashMap map = new HashMap();
                map.put("state", "success");
                map.put("code", str);
                map.put("anonymousCode", str2);
                map.put("isLogin", bool);
                map.put("isGrantPhoneNumber", Boolean.valueOf(z2));
                uNBridgeContext.callBackResult(map);
            }
        });
    }
}
