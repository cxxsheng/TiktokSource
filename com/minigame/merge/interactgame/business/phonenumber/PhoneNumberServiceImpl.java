package com.minigame.merge.interactgame.business.phonenumber;

import X.C0IZ9;
import X.C482960Iq3;
import X.C487300Ix3;
import X.C487480IxL;
import X.RunnableC485690IuS;
import X.RunnableC485700IuT;
import android.app.Activity;
import android.app.Application;
import com.bytedance.bdp.app.miniapp.se.contextservice.phonenumber.PhoneNumberConstant$GetBindPhoneNumberFailType;
import com.bytedance.bdp.appbase.account.AccountHelper;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpBindPhoneNumberCallback;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.interactgame.phonenumber.IPhoneNumberManager;
import com.bytedance.minigame.merge.appbase.service.protocol.interactgame.phonenumber.PhoneNumberConstant;
import com.bytedance.minigame.merge.appbase.service.protocol.interactgame.phonenumber.PhoneNumberService;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.PhoneNumberParams;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.interactgame.business.phonenumber.PhoneNumberServiceImpl;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.manager.UserInfoRequester;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS85S2100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PhoneNumberServiceImpl extends PhoneNumberService {
    public static final C487300Ix3 Companion = new Object() { // from class: X.0Ix3
    };
    public final PhoneNumberServiceImpl$mPhoneManager$1 a;

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.interactgame.phonenumber.PhoneNumberService
    public IPhoneNumberManager getPhoneNumberManager() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.minigame.merge.interactgame.business.phonenumber.PhoneNumberServiceImpl$mPhoneManager$1] */
    public PhoneNumberServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new IPhoneNumberManager() { // from class: com.minigame.merge.interactgame.business.phonenumber.PhoneNumberServiceImpl$mPhoneManager$1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.interactgame.phonenumber.IPhoneNumberManager
            public final void getBindPhoneNumber(final ExtendDataFetchListener<IPhoneNumberManager.EncryptedPhoneNumberInfo, PhoneNumberConstant.GetBindPhoneNumberFailType> getBindPhoneNumberListener) {
                Intrinsics.checkNotNullParameter(getBindPhoneNumberListener, "getBindPhoneNumberListener");
                C0IZ9.LIZ("mp_auth_process_trigger", this.LIZ.getAppContext(), null, null).LIZ();
                AccountHelper accountHelper = AccountHelper.INSTANCE;
                String appId = this.LIZ.getAppContext().getAppInfo().getAppId();
                if (appId == null) {
                    appId = "";
                }
                String phoneNum = accountHelper.getUserInfo(appId).phoneNum;
                if (phoneNum != null && !StringsKt__StringsKt.isBlank(phoneNum)) {
                    PhoneNumberServiceImpl phoneNumberServiceImpl = this.LIZ;
                    Intrinsics.checkNotNullExpressionValue(phoneNum, "phoneNum");
                    phoneNumberServiceImpl.requestPhoneNumberPermission(phoneNum, getBindPhoneNumberListener);
                } else {
                    BdpLogger.i("PhoneNumberServiceImpl", "trigger bind phone");
                    final PhoneNumberServiceImpl phoneNumberServiceImpl2 = this.LIZ;
                    phoneNumberServiceImpl2.requestBindPhoneNumber(new PhoneNumberService.BindPhoneListener() { // from class: X.0Iwn
                        @Override // com.bytedance.minigame.merge.appbase.service.protocol.interactgame.phonenumber.PhoneNumberService.BindPhoneListener
                        public final void onSuccess() {
                            AccountHelper accountHelper2 = AccountHelper.INSTANCE;
                            String appId2 = phoneNumberServiceImpl2.getAppContext().getAppInfo().getAppId();
                            if (appId2 == null) {
                                appId2 = "";
                            }
                            String bindPhoneNum = accountHelper2.getUserInfo(appId2).phoneNum;
                            if (bindPhoneNum != null && !StringsKt__StringsKt.isBlank(bindPhoneNum)) {
                                PhoneNumberServiceImpl phoneNumberServiceImpl3 = phoneNumberServiceImpl2;
                                Intrinsics.checkNotNullExpressionValue(bindPhoneNum, "bindPhoneNum");
                                phoneNumberServiceImpl3.requestPhoneNumberPermission(bindPhoneNum, getBindPhoneNumberListener);
                            } else {
                                BdpLogger.i("PhoneNumberServiceImpl", "bind phone fail");
                                getBindPhoneNumberListener.onCompleted(ExtendDataFetchResult.Companion.createInternalError("bind phone number fail", null));
                            }
                        }

                        @Override // com.bytedance.minigame.merge.appbase.service.protocol.interactgame.phonenumber.PhoneNumberService.BindPhoneListener
                        public final void onFail(int i) {
                            if (i == 1) {
                                getBindPhoneNumberListener.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, null));
                            } else {
                                getBindPhoneNumberListener.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_AUTH_DENY, null));
                            }
                        }
                    });
                }
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.interactgame.phonenumber.IPhoneNumberManager
            public final void getLocalPhoneNumber(final SimpleDataFetchListener<IPhoneNumberManager.LocalPhoneNumber> localPhoneNumberFetchListener, String appId) {
                Intrinsics.checkNotNullParameter(localPhoneNumberFetchListener, "localPhoneNumberFetchListener");
                Intrinsics.checkNotNullParameter(appId, "appId");
                final PhoneNumberServiceImpl phoneNumberServiceImpl = this.LIZ;
                BdpPool.execute(BdpTask.TaskType.IO, new RunnableC485690IuS(appId, new IpcBaseCallback<String>() { // from class: com.minigame.merge.interactgame.business.phonenumber.PhoneNumberServiceImpl$mPhoneManager$1$getLocalPhoneNumber$1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i, String str, String str2) {
                        boolean z;
                        if (i == 100) {
                            if (str2 != null && str2.length() != 0) {
                                z = false;
                            } else {
                                z = true;
                            }
                            try {
                                if (!z) {
                                    try {
                                        JSONObject jSONObject = new JSONObject(str2);
                                        String phoneMask = jSONObject.optString("phoneMask");
                                        int iOptInt = jSONObject.optInt("code", -1);
                                        if (iOptInt != 0) {
                                            SimpleDataFetchListener<IPhoneNumberManager.LocalPhoneNumber> simpleDataFetchListener = localPhoneNumberFetchListener;
                                            DataFetchResult.Companion companion = DataFetchResult.Companion;
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("obtain phone mask error code:");
                                            sb.append(iOptInt);
                                            simpleDataFetchListener.onCompleted(companion.createInternalError(StringBuilderCache.release(sb)));
                                            C482960Iq3.LIZ(phoneNumberServiceImpl.getAppContext(), false);
                                            return;
                                        }
                                        SimpleDataFetchListener<IPhoneNumberManager.LocalPhoneNumber> simpleDataFetchListener2 = localPhoneNumberFetchListener;
                                        DataFetchResult.Companion companion2 = DataFetchResult.Companion;
                                        Intrinsics.checkNotNullExpressionValue(phoneMask, "phoneMask");
                                        simpleDataFetchListener2.onCompleted(companion2.createOK(new IPhoneNumberManager.LocalPhoneNumber(phoneMask, iOptInt)));
                                        C482960Iq3.LIZ(phoneNumberServiceImpl.getAppContext(), true);
                                        return;
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.mi.me.int4.bu.phonenumber.PhoneNumberServiceImpl$mPhoneManager$1$getLocalPhoneNumber$1", "ores1", "org/json/JSONException", ProfileManager.VERSION);
                                    }
                                }
                                localPhoneNumberFetchListener.onCompleted(DataFetchResult.Companion.createInternalError("callback is null"));
                                C482960Iq3.LIZ(phoneNumberServiceImpl.getAppContext(), false);
                                return;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.mi.me.int4.bu.phonenumber.PhoneNumberServiceImpl$mPhoneManager$1$getLocalPhoneNumber$1", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
                                BdpLogger.e("PhoneNumberServiceImpl", th);
                                localPhoneNumberFetchListener.onCompleted(DataFetchResult.Companion.createNativeException(th));
                                C482960Iq3.LIZ(phoneNumberServiceImpl.getAppContext(), false);
                                return;
                            }
                        }
                        localPhoneNumberFetchListener.onCompleted(DataFetchResult.Companion.createInternalError("ipc fail"));
                        C482960Iq3.LIZ(phoneNumberServiceImpl.getAppContext(), false);
                    }
                }));
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.interactgame.phonenumber.IPhoneNumberManager
            public final void getLocalPhoneNumberToken(final SimpleDataFetchListener<IPhoneNumberManager.LocalPhoneNumberToken> localPhoneNumberTokenFetchListener, String appId) {
                Intrinsics.checkNotNullParameter(localPhoneNumberTokenFetchListener, "localPhoneNumberTokenFetchListener");
                Intrinsics.checkNotNullParameter(appId, "appId");
                final PhoneNumberServiceImpl phoneNumberServiceImpl = this.LIZ;
                BdpPool.execute(BdpTask.TaskType.IO, new RunnableC485700IuT(appId, new IpcBaseCallback<String>() { // from class: com.minigame.merge.interactgame.business.phonenumber.PhoneNumberServiceImpl$mPhoneManager$1$getLocalPhoneNumberToken$1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i, String str, String str2) {
                        boolean z;
                        if (i == 100) {
                            if (str2 != null && str2.length() != 0) {
                                z = false;
                            } else {
                                z = true;
                            }
                            try {
                                if (!z) {
                                    try {
                                        JSONObject jSONObject = new JSONObject(str2);
                                        String verifyToken = jSONObject.optString("verifyToken");
                                        String from = jSONObject.optString("from");
                                        int iOptInt = jSONObject.optInt("code", -1);
                                        if (iOptInt != 0) {
                                            SimpleDataFetchListener<IPhoneNumberManager.LocalPhoneNumberToken> simpleDataFetchListener = localPhoneNumberTokenFetchListener;
                                            DataFetchResult.Companion companion = DataFetchResult.Companion;
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("obtain phone token error code:");
                                            sb.append(iOptInt);
                                            sb.append(" from:");
                                            sb.append(from);
                                            simpleDataFetchListener.onCompleted(companion.createInternalError(StringBuilderCache.release(sb)));
                                            C482960Iq3.LIZIZ(phoneNumberServiceImpl.getAppContext(), false);
                                            return;
                                        }
                                        SimpleDataFetchListener<IPhoneNumberManager.LocalPhoneNumberToken> simpleDataFetchListener2 = localPhoneNumberTokenFetchListener;
                                        DataFetchResult.Companion companion2 = DataFetchResult.Companion;
                                        Intrinsics.checkNotNullExpressionValue(verifyToken, "verifyToken");
                                        Intrinsics.checkNotNullExpressionValue(from, "from");
                                        simpleDataFetchListener2.onCompleted(companion2.createOK(new IPhoneNumberManager.LocalPhoneNumberToken(verifyToken, from, iOptInt)));
                                        C482960Iq3.LIZIZ(phoneNumberServiceImpl.getAppContext(), true);
                                        return;
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.mi.me.int4.bu.phonenumber.PhoneNumberServiceImpl$mPhoneManager$1$getLocalPhoneNumberToken$1", "ores1", "org/json/JSONException", ProfileManager.VERSION);
                                    }
                                }
                                localPhoneNumberTokenFetchListener.onCompleted(DataFetchResult.Companion.createInternalError("callback is null"));
                                C482960Iq3.LIZIZ(phoneNumberServiceImpl.getAppContext(), false);
                                return;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.mi.me.int4.bu.phonenumber.PhoneNumberServiceImpl$mPhoneManager$1$getLocalPhoneNumberToken$1", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
                                BdpLogger.e("PhoneNumberServiceImpl", th);
                                localPhoneNumberTokenFetchListener.onCompleted(DataFetchResult.Companion.createNativeException(th));
                                C482960Iq3.LIZIZ(phoneNumberServiceImpl.getAppContext(), false);
                                return;
                            }
                        }
                        localPhoneNumberTokenFetchListener.onCompleted(DataFetchResult.Companion.createInternalError("ipc fail"));
                        C482960Iq3.LIZIZ(phoneNumberServiceImpl.getAppContext(), false);
                    }
                }));
            }
        };
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.interactgame.phonenumber.PhoneNumberService
    public void requestBindPhoneNumber(final PhoneNumberService.BindPhoneListener bindPhoneListener) {
        Intrinsics.checkNotNullParameter(bindPhoneListener, "bindPhoneListener");
        if (getAppContext().getCurrentActivity() == null) {
            bindPhoneListener.onFail(0);
            return;
        }
        BdpAccountService bdpAccountService = (BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class);
        Activity currentActivity = getAppContext().getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        if (bdpAccountService.bindPhoneNumber(currentActivity, new BdpBindPhoneNumberCallback() { // from class: X.0Iwr
            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpBindPhoneNumberCallback
            public final void onFail() {
                bindPhoneListener.onFail(0);
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_phone_bind_page_result", this.getAppContext(), null, null);
                c473260IaPLIZ.LIZ.kv("result_type", "close");
                c473260IaPLIZ.LIZ();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpBindPhoneNumberCallback
            public final void onSuccess() {
                bindPhoneListener.onSuccess();
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_phone_bind_page_result", this.getAppContext(), null, null);
                c473260IaPLIZ.LIZ.kv("result_type", "success");
                c473260IaPLIZ.LIZ();
            }
        })) {
            C0IZ9.LIZ("mp_phone_bind_page_show", getAppContext(), null, null).LIZ();
        } else {
            bindPhoneListener.onFail(1);
        }
    }

    public final void requestGetPhoneNumber(ExtendDataFetchListener<IPhoneNumberManager.EncryptedPhoneNumberInfo, PhoneNumberConstant.GetBindPhoneNumberFailType> extendDataFetchListener) {
        String str;
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(Bdp…ass.java).hostApplication");
        TTCode code = TTCodeHolder.getCode(hostApplication);
        String str2 = code.code;
        String str3 = code.i;
        String str4 = code.v;
        UserInfoRequester userInfoRequester = ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getUserInfoRequester();
        if (str2 == null) {
            str = "";
        } else {
            str = str2;
        }
        userInfoRequester.requestPhoneNumber(new PhoneNumberParams("", str)).join(new ALambdaS230S1100000_11(str2, userInfoRequester, 68)).map(new ALambdaS85S2100000_11(str3, str4, (String) extendDataFetchListener, (ExtendDataFetchListener<C487480IxL, PhoneNumberConstant$GetBindPhoneNumberFailType>) 10)).start();
    }

    public final void requestPhoneNumberPermission(String str, final ExtendDataFetchListener<IPhoneNumberManager.EncryptedPhoneNumberInfo, PhoneNumberConstant.GetBindPhoneNumberFailType> extendDataFetchListener) {
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
        sandboxJsonObject.put("phoneNumber", str);
        AuthorizationService authorizationService = (AuthorizationService) getAppContext().getService(AuthorizationService.class);
        AuthorizeManager authorizeManager = authorizationService.getAuthorizeManager();
        final AuthorizeEventManager authorizeEventManager = authorizationService.getAuthorizeEventManager();
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setExtraData(sandboxJsonObject);
        AppPermissionRequest appPermissionRequest = new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(MiniAppPermissions.PHONE_NUMBER), builder.build());
        C0IZ9.LIZ("mp_auth_page_show", getAppContext(), null, null).LIZ();
        authorizeManager.requestBdpAppPermission(appPermissionRequest, new AppAuthorizeCallback() { // from class: X.0Iwl
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onGranted(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                BdpLogger.i("AppAuthorizeCallback", "request permission onGranted");
                authorizeEventManager.reportAppPermissionSuccess(MiniAppPermissions.PHONE_NUMBER.getPermissionId());
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_auth_page_result", this.getAppContext(), null, null);
                c473260IaPLIZ.LIZ.kv("result_type", "success");
                c473260IaPLIZ.LIZ();
                this.requestGetPhoneNumber(extendDataFetchListener);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                BdpLogger.i("AppAuthorizeCallback", "request permission onDenied");
                authorizeEventManager.reportAppPermissionAuthDeny(MiniAppPermissions.PHONE_NUMBER.getPermissionId());
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_auth_page_result", this.getAppContext(), null, null);
                c473260IaPLIZ.LIZ.kv("result_type", "close");
                c473260IaPLIZ.LIZ();
                extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_AUTH_DENY, null));
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("request permission onFail ");
                sb.append(result.getErrMsg());
                BdpLogger.i("AppAuthorizeCallback", StringBuilderCache.release(sb));
                authorizeEventManager.reportAppPermissionAuthDeny(MiniAppPermissions.PHONE_NUMBER.getPermissionId());
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_auth_page_result", this.getAppContext(), null, null);
                c473260IaPLIZ.LIZ.kv("result_type", "close");
                c473260IaPLIZ.LIZ();
                extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_AUTH_DENY, null));
            }
        }, null);
    }
}
