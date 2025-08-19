package com.minigame.merge.miniapp.business.account;

import X.C482960Iq3;
import X.InterfaceC478510Iis;
import X.RunnableC485690IuS;
import X.RunnableC485700IuT;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.account.constant.PhoneNumberConstant;
import com.bytedance.minigame.merge.appbase.service.protocol.account.manager.IPhoneNumberManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.account.AccountServiceImpl$mPhoneManager$1;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class AccountServiceImpl$mPhoneManager$1 implements IPhoneNumberManager {
    public boolean LIZ;
    public final /* synthetic */ BdpAppContext LIZIZ;
    public final /* synthetic */ AccountServiceImpl LIZJ;

    public AccountServiceImpl$mPhoneManager$1(BdpAppContext bdpAppContext, AccountServiceImpl accountServiceImpl) {
        this.LIZIZ = bdpAppContext;
        this.LIZJ = accountServiceImpl;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.account.manager.IPhoneNumberManager
    public final void getBindPhoneNumber(boolean z, ExtendDataFetchListener<IPhoneNumberManager.EncryptedPhoneNumberInfo, PhoneNumberConstant.GetBindPhoneNumberFailType> getBindPhoneNumberListener) {
        Intrinsics.checkNotNullParameter(getBindPhoneNumberListener, "getBindPhoneNumberListener");
        LIZ(true, z, getBindPhoneNumberListener);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.account.manager.IPhoneNumberManager
    public final void getLocalPhoneNumber(final SimpleDataFetchListener<IPhoneNumberManager.LocalPhoneNumber> localPhoneNumberFetchListener, String appId) {
        Intrinsics.checkNotNullParameter(localPhoneNumberFetchListener, "localPhoneNumberFetchListener");
        Intrinsics.checkNotNullParameter(appId, "appId");
        final BdpAppContext bdpAppContext = this.LIZIZ;
        final AccountServiceImpl accountServiceImpl = this.LIZJ;
        BdpPool.execute(BdpTask.TaskType.IO, new RunnableC485690IuS(appId, new IpcBaseCallback<String>() { // from class: com.minigame.merge.miniapp.business.account.AccountServiceImpl$mPhoneManager$1$getLocalPhoneNumber$1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, String str2) {
                boolean z;
                if (i != 100) {
                    if (i == 104) {
                        localPhoneNumberFetchListener.onCompleted(DataFetchResult.Companion.createInternalError("ipc fail"));
                        C482960Iq3.LIZ(bdpAppContext, false);
                        return;
                    }
                    return;
                }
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
                                C482960Iq3.LIZ(bdpAppContext, false);
                                return;
                            }
                            SimpleDataFetchListener<IPhoneNumberManager.LocalPhoneNumber> simpleDataFetchListener2 = localPhoneNumberFetchListener;
                            DataFetchResult.Companion companion2 = DataFetchResult.Companion;
                            Intrinsics.checkNotNullExpressionValue(phoneMask, "phoneMask");
                            simpleDataFetchListener2.onCompleted(companion2.createOK(new IPhoneNumberManager.LocalPhoneNumber(phoneMask, iOptInt)));
                            C482960Iq3.LIZ(bdpAppContext, true);
                            return;
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.ac.AccountServiceImpl$mPhoneManager$1$getLocalPhoneNumber$1", "ores1", "org/json/JSONException", ProfileManager.VERSION);
                        }
                    }
                    localPhoneNumberFetchListener.onCompleted(DataFetchResult.Companion.createInternalError("callback is null"));
                    C482960Iq3.LIZ(bdpAppContext, false);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.mi.me.m.bu.ac.AccountServiceImpl$mPhoneManager$1$getLocalPhoneNumber$1", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
                    AppBrandLogger.e(accountServiceImpl.TAG, th);
                    localPhoneNumberFetchListener.onCompleted(DataFetchResult.Companion.createNativeException(th));
                    C482960Iq3.LIZ(bdpAppContext, false);
                }
            }
        }));
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.account.manager.IPhoneNumberManager
    public final void getLocalPhoneNumberToken(final SimpleDataFetchListener<IPhoneNumberManager.LocalPhoneNumberToken> localPhoneNumberTokenFetchListener, String appId) {
        Intrinsics.checkNotNullParameter(localPhoneNumberTokenFetchListener, "localPhoneNumberTokenFetchListener");
        Intrinsics.checkNotNullParameter(appId, "appId");
        final BdpAppContext bdpAppContext = this.LIZIZ;
        final AccountServiceImpl accountServiceImpl = this.LIZJ;
        BdpPool.execute(BdpTask.TaskType.IO, new RunnableC485700IuT(appId, new IpcBaseCallback<String>() { // from class: com.minigame.merge.miniapp.business.account.AccountServiceImpl$mPhoneManager$1$getLocalPhoneNumberToken$1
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
                                    C482960Iq3.LIZIZ(bdpAppContext, false);
                                    return;
                                }
                                SimpleDataFetchListener<IPhoneNumberManager.LocalPhoneNumberToken> simpleDataFetchListener2 = localPhoneNumberTokenFetchListener;
                                DataFetchResult.Companion companion2 = DataFetchResult.Companion;
                                Intrinsics.checkNotNullExpressionValue(verifyToken, "verifyToken");
                                Intrinsics.checkNotNullExpressionValue(from, "from");
                                simpleDataFetchListener2.onCompleted(companion2.createOK(new IPhoneNumberManager.LocalPhoneNumberToken(verifyToken, from, iOptInt)));
                                C482960Iq3.LIZIZ(bdpAppContext, true);
                                return;
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.ac.AccountServiceImpl$mPhoneManager$1$getLocalPhoneNumberToken$1", "ores1", "org/json/JSONException", ProfileManager.VERSION);
                            }
                        }
                        localPhoneNumberTokenFetchListener.onCompleted(DataFetchResult.Companion.createInternalError("callback is null"));
                        C482960Iq3.LIZIZ(bdpAppContext, false);
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.mi.me.m.bu.ac.AccountServiceImpl$mPhoneManager$1$getLocalPhoneNumberToken$1", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
                        AppBrandLogger.e(accountServiceImpl.TAG, th);
                        localPhoneNumberTokenFetchListener.onCompleted(DataFetchResult.Companion.createNativeException(th));
                        C482960Iq3.LIZIZ(bdpAppContext, false);
                        return;
                    }
                }
                localPhoneNumberTokenFetchListener.onCompleted(DataFetchResult.Companion.createInternalError("ipc fail"));
                C482960Iq3.LIZIZ(bdpAppContext, false);
            }
        }));
    }

    public final void LIZ(boolean z, final boolean z2, final ExtendDataFetchListener<IPhoneNumberManager.EncryptedPhoneNumberInfo, PhoneNumberConstant.GetBindPhoneNumberFailType> getBindPhoneNumberListener) {
        Intrinsics.checkNotNullParameter(getBindPhoneNumberListener, "getBindPhoneNumberListener");
        UserInfoManager userInfoManager = (UserInfoManager) this.LIZIZ.getService(UserInfoManager.class);
        IAppInfo appInfo = this.LIZIZ.getAppInfo();
        final BdpAppContext bdpAppContext = this.LIZIZ;
        userInfoManager.requestGetBindPhoneNumber(appInfo, z, z2, new InterfaceC478510Iis() { // from class: X.0Iwv
            @Override // X.InterfaceC478510Iis
            public final void onUnbindPhoneNumber() {
                this.LIZ.LIZ = false;
                UserInfoManager userInfoManager2 = (UserInfoManager) bdpAppContext.getService(UserInfoManager.class);
                final AccountServiceImpl$mPhoneManager$1 accountServiceImpl$mPhoneManager$1 = this.LIZ;
                final boolean z3 = z2;
                final ExtendDataFetchListener<IPhoneNumberManager.EncryptedPhoneNumberInfo, PhoneNumberConstant.GetBindPhoneNumberFailType> extendDataFetchListener = getBindPhoneNumberListener;
                userInfoManager2.requestBindPhoneNumber(new InterfaceC487060Iwf() { // from class: X.0Iwx
                    @Override // X.InterfaceC487060Iwf
                    public final void onSuccess() {
                        accountServiceImpl$mPhoneManager$1.LIZ(false, z3, extendDataFetchListener);
                    }

                    @Override // X.InterfaceC487060Iwf
                    public final void onFail(int i) {
                        if (i == 2) {
                            extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) PhoneNumberConstant.GetBindPhoneNumberFailType.UN_SUPPORT, (PhoneNumberConstant.GetBindPhoneNumberFailType) null));
                        } else {
                            extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) PhoneNumberConstant.GetBindPhoneNumberFailType.AUTH_DENY, (PhoneNumberConstant.GetBindPhoneNumberFailType) null));
                        }
                    }
                });
            }

            @Override // X.InterfaceC478510Iis
            public final void onFail(int i) {
                if (i != 1) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                getBindPhoneNumberListener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) PhoneNumberConstant.GetBindPhoneNumberFailType.FAIL_TYPE_DEFAULT, (PhoneNumberConstant.GetBindPhoneNumberFailType) null));
                                return;
                            } else {
                                getBindPhoneNumberListener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) PhoneNumberConstant.GetBindPhoneNumberFailType.NOT_BIND_PHONE_NUMBER, (PhoneNumberConstant.GetBindPhoneNumberFailType) null));
                                return;
                            }
                        }
                        getBindPhoneNumberListener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) PhoneNumberConstant.GetBindPhoneNumberFailType.NOT_LOGIN, (PhoneNumberConstant.GetBindPhoneNumberFailType) null));
                        return;
                    }
                    getBindPhoneNumberListener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) PhoneNumberConstant.GetBindPhoneNumberFailType.PLATFORM_AUTH_DENY, (PhoneNumberConstant.GetBindPhoneNumberFailType) null));
                    return;
                }
                getBindPhoneNumberListener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) PhoneNumberConstant.GetBindPhoneNumberFailType.INTERNAL_ERROR, (PhoneNumberConstant.GetBindPhoneNumberFailType) null));
            }

            @Override // X.InterfaceC478510Iis
            public final void LIZ(String phoneNumber, final String encryptedData, final String iv, final String str) {
                final String str2;
                Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
                Intrinsics.checkNotNullParameter(encryptedData, "encryptedData");
                Intrinsics.checkNotNullParameter(iv, "iv");
                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                sandboxJsonObject.put("phoneNumber", phoneNumber);
                if (this.LIZ.LIZ) {
                    str2 = "True";
                } else {
                    str2 = "False";
                }
                C473260IaP c473260IaP = new C473260IaP("mp_auth_page_show", bdpAppContext, null, null);
                c473260IaP.LIZ.kv("bind_status_before_action", str2);
                c473260IaP.LIZ();
                MetaInfo metaInfo = bdpAppContext.getAppInfo().getMetaInfo();
                if (metaInfo != null) {
                    ExtendDataFetchListener<IPhoneNumberManager.EncryptedPhoneNumberInfo, PhoneNumberConstant.GetBindPhoneNumberFailType> extendDataFetchListener = getBindPhoneNumberListener;
                    if (metaInfo.isAdSite) {
                        extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createOK(new IPhoneNumberManager.EncryptedPhoneNumberInfo(iv, encryptedData, str)));
                        return;
                    }
                }
                AuthorizationService authorizationService = (AuthorizationService) bdpAppContext.getService(AuthorizationService.class);
                AuthorizeManager authorizeManager = authorizationService.getAuthorizeManager();
                final AuthorizeEventManager authorizeEventManager = authorizationService.getAuthorizeEventManager();
                BdpPermission bdpPermission = MiniGamePermissions.PHONE_NUMBER;
                final boolean zHasRequestedBefore = authorizeManager.hasRequestedBefore(bdpPermission);
                AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
                builder.setApiName("getPhoneNumber");
                builder.setExtraData(sandboxJsonObject);
                AppPermissionRequest appPermissionRequest = new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(bdpPermission), builder.build());
                final BdpAppContext bdpAppContext2 = bdpAppContext;
                final ExtendDataFetchListener<IPhoneNumberManager.EncryptedPhoneNumberInfo, PhoneNumberConstant.GetBindPhoneNumberFailType> extendDataFetchListener2 = getBindPhoneNumberListener;
                authorizeManager.requestBdpAppPermission(appPermissionRequest, new AppAuthorizeCallback() { // from class: X.0Iww
                    @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                    public final void onDenied(AppPermissionResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        if (!zHasRequestedBefore) {
                            authorizeEventManager.reportAppPermissionAuthDeny(MiniGamePermissions.PHONE_NUMBER.getPermissionId());
                        }
                        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_auth_page_result", bdpAppContext2, null, null);
                        c473260IaPLIZ.LIZ.kv("bind_status_before_action", str2);
                        c473260IaPLIZ.LIZ.kv("result_type", "close");
                        c473260IaPLIZ.LIZ();
                        extendDataFetchListener2.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) PhoneNumberConstant.GetBindPhoneNumberFailType.AUTH_DENY, (PhoneNumberConstant.GetBindPhoneNumberFailType) null));
                    }

                    @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                    public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        if (!zHasRequestedBefore) {
                            authorizeEventManager.reportAppPermissionAuthDeny(MiniGamePermissions.PHONE_NUMBER.getPermissionId());
                        }
                        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_auth_page_result", bdpAppContext2, null, null);
                        c473260IaPLIZ.LIZ.kv("bind_status_before_action", str2);
                        c473260IaPLIZ.LIZ.kv("result_type", "close");
                        c473260IaPLIZ.LIZ();
                        extendDataFetchListener2.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) PhoneNumberConstant.GetBindPhoneNumberFailType.AUTH_DENY, (PhoneNumberConstant.GetBindPhoneNumberFailType) null));
                    }

                    @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                    public final void onGranted(AppPermissionResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        if (!zHasRequestedBefore) {
                            authorizeEventManager.reportAppPermissionSuccess(MiniGamePermissions.PHONE_NUMBER.getPermissionId());
                        }
                        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_auth_page_result", bdpAppContext2, null, null);
                        c473260IaPLIZ.LIZ.kv("bind_status_before_action", str2);
                        c473260IaPLIZ.LIZ.kv("result_type", "success");
                        c473260IaPLIZ.LIZ();
                        extendDataFetchListener2.onCompleted(ExtendDataFetchResult.Companion.createOK(new IPhoneNumberManager.EncryptedPhoneNumberInfo(iv, encryptedData, str)));
                    }
                });
            }
        });
    }
}
