package com.minigame.merge.miniapp.business.aweme;

import X.C0J9U;
import X.C0JJ3;
import X.C485620IuL;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager;
import com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.RequestAuthCodeListener;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.RequestAuthInfoListener;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.RequestAuthTicketListener;
import com.bytedance.minigame.merge.appbase.aweme.contextservice.AwemeAbilityService;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.ExtendDataFetchListenerWrapper;
import com.minigame.merge.miniapp.business.aweme.AwemeAbilityServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class AwemeAbilityServiceImpl extends AwemeAbilityService {
    public final int a;
    public final int b;
    public final String c;

    public final int getREQUIRED_AUTH_TYPE() {
        return 0;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public final int getDEFAULT_CHOSEN_AUTH_TYPE() {
        return this.a;
    }

    public final int getDEFAULT_NOT_CHOSEN_AUTH_TYPE() {
        return this.b;
    }

    public final String getTAG() {
        return this.c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeAbilityServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 1;
        this.b = 2;
        this.c = "AwemeAbilityServiceImpl";
    }

    @Override // com.bytedance.minigame.merge.appbase.aweme.contextservice.AwemeAbilityService
    public void requestOpenAuth(final JSONObject scopes, final ExtendDataFetchListenerWrapper<AwemeAbilityService.AuthResult, AwemeAbilityService.AuthFailType> authResultListener) {
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        Intrinsics.checkNotNullParameter(authResultListener, "authResultListener");
        BdpLogger.d(this.c, "requestAuth scopes", scopes);
        Bundle bundleLJI = C485620IuL.LJI();
        if (bundleLJI != null && new C0JJ3(bundleLJI).LJFF) {
            requestAuthTicket(scopes, authResultListener);
        } else {
            ((HostService) getAppContext().getService(HostService.class)).loginHostApp(new HostService.HostAppLoginListener() { // from class: X.0wql
                @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                public final void onLoginUnSupport() {
                    BdpLogger.i(this.LIZ.getTAG(), "onLoginUnSupport");
                    authResultListener.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, null));
                }

                @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                public final void onLoginWhenBackground() {
                    BdpLogger.i(this.LIZ.getTAG(), "onLoginWhenBackground");
                    authResultListener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) AwemeAbilityService.AuthFailType.LOGIN_FAIL, "background", (String) null));
                }

                @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                public final void onLoginSuccess(BdpUserInfo userInfo) {
                    Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                    this.LIZ.requestAuthTicket(scopes, authResultListener);
                }

                @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                public final void onLoginFail(String failReason) {
                    Intrinsics.checkNotNullParameter(failReason, "failReason");
                    BdpLogger.i(this.LIZ.getTAG(), "onLoginFail failReason:", failReason);
                    authResultListener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) AwemeAbilityService.AuthFailType.LOGIN_FAIL, failReason, (String) null));
                }
            });
        }
    }

    public final void requestAuthTicket(final JSONObject jSONObject, final ExtendDataFetchListenerWrapper<AwemeAbilityService.AuthResult, AwemeAbilityService.AuthFailType> extendDataFetchListenerWrapper) {
        final BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
        if (bdpAwemeService != null && bdpAwemeService.isSupportAwemeAuthAbility()) {
            BdpLogger.d(this.c, "requestAuthTicket scopes", jSONObject);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final Activity currentActivity = getAppContext().getCurrentActivity();
            if (currentActivity == null) {
                extendDataFetchListenerWrapper.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) AwemeAbilityService.AuthFailType.REQUEST_AUTH_SCOPE_INFO_FAIL, "unable to get current activity", (String) null));
                return;
            }
            C0J9U.LIZLLL(new Runnable() { // from class: X.0J4y
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r0v3, types: [T, android.app.Dialog] */
                @Override // java.lang.Runnable
                public final void run() {
                    objectRef.element = ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).getLoadingDialog(currentActivity, C496360JRv.LJIIJJI(R.string.__res_0x7f115a15));
                    Dialog dialog = objectRef.element;
                    if (dialog != null) {
                        dialog.setCancelable(false);
                    }
                    Dialog dialog2 = objectRef.element;
                    if (dialog2 != null) {
                        dialog2.setCanceledOnTouchOutside(false);
                    }
                    Dialog dialog3 = objectRef.element;
                    if (dialog3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog3);
                    }
                }
            }, true);
            Iterator<String> scopeKeys = jSONObject.keys();
            final ArrayList arrayList = new ArrayList();
            Intrinsics.checkNotNullExpressionValue(scopeKeys, "scopeKeys");
            while (scopeKeys.hasNext()) {
                arrayList.add(scopeKeys.next());
            }
            final String appId = getAppContext().getAppInfo().getAppId();
            Intrinsics.checkNotNull(appId);
            bdpAwemeService.requestAuthTicket(appId, arrayList, new RequestAuthTicketListener() { // from class: X.0wqp
                @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.RequestAuthTicketListener
                public final void onSuccess(final BdpAwemeService.AuthTickerRequestResult authTickerRequestResult) {
                    Intrinsics.checkNotNullParameter(authTickerRequestResult, "authTickerRequestResult");
                    if (authTickerRequestResult.canSkipConfirm()) {
                        final Ref.ObjectRef<Dialog> objectRef2 = objectRef;
                        C0J9U.LIZLLL(new Runnable() { // from class: X.08FL
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Dialog dialog = objectRef2.element;
                                if (dialog != null) {
                                    dialog.dismiss();
                                }
                            }
                        }, true);
                        AwemeAbilityServiceImpl awemeAbilityServiceImpl = this.LIZ;
                        BdpAwemeService bdpAwemeService2 = bdpAwemeService;
                        Intrinsics.checkNotNullExpressionValue(bdpAwemeService2, "bdpAwemeService");
                        ArrayList<String> arrayList2 = arrayList;
                        String str = authTickerRequestResult.ticket;
                        Intrinsics.checkNotNullExpressionValue(str, "authTickerRequestResult.ticket");
                        awemeAbilityServiceImpl.requestAuthCode(bdpAwemeService2, arrayList2, str, extendDataFetchListenerWrapper);
                        return;
                    }
                    final BdpAwemeService bdpAwemeService3 = bdpAwemeService;
                    String str2 = appId;
                    final JSONObject jSONObject2 = jSONObject;
                    final AwemeAbilityServiceImpl awemeAbilityServiceImpl2 = this.LIZ;
                    final ExtendDataFetchListenerWrapper<AwemeAbilityService.AuthResult, AwemeAbilityService.AuthFailType> extendDataFetchListenerWrapper2 = extendDataFetchListenerWrapper;
                    final Ref.ObjectRef<Dialog> objectRef3 = objectRef;
                    bdpAwemeService3.requestAuthScopeInfo(str2, authTickerRequestResult, new RequestAuthInfoListener() { // from class: X.0wqn
                        @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.RequestAuthInfoListener
                        public final void onSuccess(JSONObject scopeInfoMap) {
                            PermissionInfoEntity.PermissionType permissionType;
                            Intrinsics.checkNotNullParameter(scopeInfoMap, "scopeInfoMap");
                            ArrayList arrayList3 = new ArrayList();
                            Iterator<String> scopeInfoKeys = scopeInfoMap.keys();
                            Intrinsics.checkNotNullExpressionValue(scopeInfoKeys, "scopeInfoKeys");
                            while (scopeInfoKeys.hasNext()) {
                                String scopeKey = scopeInfoKeys.next();
                                int iOptInt = jSONObject2.optInt(scopeKey, awemeAbilityServiceImpl2.getDEFAULT_NOT_CHOSEN_AUTH_TYPE());
                                if (iOptInt == awemeAbilityServiceImpl2.getREQUIRED_AUTH_TYPE()) {
                                    permissionType = PermissionInfoEntity.PermissionType.REQUIRED;
                                } else if (iOptInt == awemeAbilityServiceImpl2.getDEFAULT_CHOSEN_AUTH_TYPE()) {
                                    permissionType = PermissionInfoEntity.PermissionType.DEFAULT_CHOSEN;
                                } else {
                                    permissionType = PermissionInfoEntity.PermissionType.DEFAULT_NOT_CHOSEN;
                                }
                                String strOptString = scopeInfoMap.optString(scopeKey);
                                Intrinsics.checkNotNullExpressionValue(strOptString, "scopeInfoMap.optString(scopeKey)");
                                C492530JDc c492530JDc = new C492530JDc(strOptString);
                                PermissionInfoEntity.Builder builder = new PermissionInfoEntity.Builder();
                                Intrinsics.checkNotNullExpressionValue(scopeKey, "scopeKey");
                                builder.setPermissionKey(scopeKey);
                                builder.setPermissionName(c492530JDc.LIZ);
                                String str3 = c492530JDc.LIZIZ;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                builder.setPermissionSuffix(str3);
                                builder.setPermissionType(permissionType);
                                arrayList3.add(builder.build());
                            }
                            final Ref.ObjectRef<Dialog> objectRef4 = objectRef3;
                            C0J9U.LIZLLL(new Runnable() { // from class: X.08FN
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Dialog dialog = objectRef4.element;
                                    if (dialog != null) {
                                        dialog.dismiss();
                                    }
                                }
                            }, true);
                            if (arrayList3.size() == 0) {
                                extendDataFetchListenerWrapper2.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) AwemeAbilityService.AuthFailType.REQUEST_NO_USAGE_SCOPE, (AwemeAbilityService.AuthFailType) null));
                                return;
                            }
                            AwemeAbilityServiceImpl awemeAbilityServiceImpl3 = awemeAbilityServiceImpl2;
                            BdpAwemeService bdpAwemeService4 = bdpAwemeService3;
                            Intrinsics.checkNotNullExpressionValue(bdpAwemeService4, "bdpAwemeService");
                            String str4 = authTickerRequestResult.ticket;
                            Intrinsics.checkNotNullExpressionValue(str4, "authTickerRequestResult.ticket");
                            awemeAbilityServiceImpl3.showRequestPermissionsDialog(bdpAwemeService4, arrayList3, str4, extendDataFetchListenerWrapper2);
                        }

                        @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.RequestAuthInfoListener
                        public final void onFail(String errorCode, String errorMsg) {
                            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                            BdpLogger.i(awemeAbilityServiceImpl2.getTAG(), "requestAuthScopeInfoFail errorMsg:", errorMsg);
                            final Ref.ObjectRef<Dialog> objectRef4 = objectRef3;
                            C0J9U.LIZLLL(new Runnable() { // from class: X.08FM
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Dialog dialog = objectRef4.element;
                                    if (dialog != null) {
                                        dialog.dismiss();
                                    }
                                }
                            }, true);
                            extendDataFetchListenerWrapper2.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) AwemeAbilityService.AuthFailType.REQUEST_AUTH_SCOPE_INFO_FAIL, errorMsg, (String) null));
                        }
                    });
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.RequestAuthTicketListener
                public final void onFail(String errorCode, String errorMsg) {
                    Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                    BdpLogger.i(this.LIZ.getTAG(), "requestAuthTicketFail errorMsg:", errorMsg);
                    final Ref.ObjectRef<Dialog> objectRef2 = objectRef;
                    C0J9U.LIZLLL(new Runnable() { // from class: X.08FK
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Dialog dialog = objectRef2.element;
                            if (dialog != null) {
                                dialog.dismiss();
                            }
                        }
                    }, true);
                    extendDataFetchListenerWrapper.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) AwemeAbilityService.AuthFailType.REQUEST_AUTH_TICKET_FAIL, errorMsg, (String) null));
                }
            });
            return;
        }
        extendDataFetchListenerWrapper.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, null));
    }

    public final void requestAuthCode(BdpAwemeService bdpAwemeService, final ArrayList<String> arrayList, String str, final ExtendDataFetchListenerWrapper<AwemeAbilityService.AuthResult, AwemeAbilityService.AuthFailType> extendDataFetchListenerWrapper) {
        BdpLogger.d(this.c, "requestAuthCode scopeKeyList", arrayList);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            extendDataFetchListenerWrapper.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) AwemeAbilityService.AuthFailType.REQUEST_AUTH_CODE_FAIL, "unable to get current activity", (String) null));
            return;
        }
        C0J9U.LIZLLL(new Runnable() { // from class: X.0J4x
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r0v3, types: [T, android.app.Dialog] */
            @Override // java.lang.Runnable
            public final void run() {
                objectRef.element = ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).getLoadingDialog(currentActivity, C496360JRv.LJIIJJI(R.string.__res_0x7f115a98));
                Dialog dialog = objectRef.element;
                if (dialog != null) {
                    dialog.setCancelable(false);
                }
                Dialog dialog2 = objectRef.element;
                if (dialog2 != null) {
                    dialog2.setCanceledOnTouchOutside(false);
                }
                Dialog dialog3 = objectRef.element;
                if (dialog3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog3);
                }
            }
        }, true);
        String appId = getAppContext().getAppInfo().getAppId();
        Intrinsics.checkNotNull(appId);
        bdpAwemeService.requestAuthCode(appId, arrayList, str, new RequestAuthCodeListener() { // from class: X.0wqf
            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.RequestAuthCodeListener
            public final void onSuccess(String authCode) {
                Intrinsics.checkNotNullParameter(authCode, "authCode");
                final Ref.ObjectRef<Dialog> objectRef2 = objectRef;
                C0J9U.LIZLLL(new Runnable() { // from class: X.08FJ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Dialog dialog = objectRef2.element;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                    }
                }, true);
                extendDataFetchListenerWrapper.onCompleted(ExtendDataFetchResult.Companion.createOK(new AwemeAbilityService.AuthResult(authCode, arrayList)));
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.RequestAuthCodeListener
            public final void onFail(String errorCode, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                BdpLogger.i(this.getTAG(), "requestAuthCodeFail errorMsg:", errorMsg);
                final Ref.ObjectRef<Dialog> objectRef2 = objectRef;
                C0J9U.LIZLLL(new Runnable() { // from class: X.08FI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Dialog dialog = objectRef2.element;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                    }
                }, true);
                extendDataFetchListenerWrapper.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) AwemeAbilityService.AuthFailType.REQUEST_AUTH_CODE_FAIL, errorMsg, (String) null));
            }
        });
    }

    public final void showRequestPermissionsDialog(final BdpAwemeService bdpAwemeService, List<? extends PermissionInfoEntity> list, final String str, final ExtendDataFetchListenerWrapper<AwemeAbilityService.AuthResult, AwemeAbilityService.AuthFailType> extendDataFetchListenerWrapper) {
        AuthorizeUIManager authorizeUIManager = ((AuthorizationService) getAppContext().getService(AuthorizationService.class)).getAuthorizeUIManager();
        int i = 1;
        if (list.size() > 1) {
            i = 5;
        }
        AuthViewProperty authViewPropertyCreateAuthViewProperty$default = AuthorizeUIManager.createAuthViewProperty$default(authorizeUIManager, i, list, null, null, 12, null);
        if (authViewPropertyCreateAuthViewProperty$default == null) {
            extendDataFetchListenerWrapper.onCompleted(ExtendDataFetchResult.Companion.createInternalError("create auth view error", null));
            return;
        }
        authViewPropertyCreateAuthViewProperty$default.style.layout.bottomLayoutVisibility = 8;
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        authorizeUIManager.showAuthDialog(currentActivity, authViewPropertyCreateAuthViewProperty$default, new AppAuthResultListener() { // from class: X.0wqg
            @Override // com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener
            public final void onError(String str2) {
                AppAuthResultListener.DefaultImpls.onError(this, str2);
            }

            @Override // com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener
            public final void onDenied(List<AppAuthResultListener.PermissionEntity> resultList, SandboxJsonObject sandboxJsonObject) {
                Intrinsics.checkNotNullParameter(resultList, "resultList");
                BdpLogger.i(this.LIZ.getTAG(), "showRequestPermissionsDialog onDenied");
                extendDataFetchListenerWrapper.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) AwemeAbilityService.AuthFailType.CANCEL, (AwemeAbilityService.AuthFailType) null));
            }

            @Override // com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener
            public final void onGranted(List<AppAuthResultListener.PermissionEntity> resultList, SandboxJsonObject sandboxJsonObject) {
                Intrinsics.checkNotNullParameter(resultList, "resultList");
                ArrayList<String> arrayList = new ArrayList<>();
                for (AppAuthResultListener.PermissionEntity permissionEntity : resultList) {
                    if (permissionEntity.isGranted) {
                        arrayList.add(permissionEntity.permissionKey);
                    }
                }
                this.LIZ.requestAuthCode(bdpAwemeService, arrayList, str, extendDataFetchListenerWrapper);
            }
        });
    }
}
