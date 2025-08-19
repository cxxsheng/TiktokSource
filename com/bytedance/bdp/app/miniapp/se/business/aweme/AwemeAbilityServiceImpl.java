package com.bytedance.bdp.app.miniapp.se.business.aweme;

import X.C1800600wqd;
import X.C1800610wqe;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.business.aweme.AwemeAbilityServiceImpl;
import com.bytedance.bdp.app.miniapp.se.contextservice.aweme.AwemeAbilityService;
import com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager;
import com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.ExtendDataFetchListenerWrapper;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.RequestAuthCodeListener;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.RequestAuthInfoListener;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.RequestAuthTicketListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.business.permission.entity.PermissionDescription;
import com.tt.miniapp.manager.UserInfoManagerFlavor;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapphost.process.HostProcessBridge;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class AwemeAbilityServiceImpl extends AwemeAbilityService {
    public final String AUTH_CODE;
    public final String AUTH_DIALOG;
    public final String AUTH_INFO;
    public final String AUTH_LOGIN;
    public final String AUTH_TICKET;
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
        this.AUTH_CODE = "authCode";
        this.AUTH_INFO = "authScopeInfo";
        this.AUTH_TICKET = "authTicket";
        this.AUTH_LOGIN = "authLogin";
        this.AUTH_DIALOG = "authDialog";
    }

    public final void requestAuthTicket(final JSONObject jSONObject, final ExtendDataFetchListenerWrapper<C1800600wqd, AwemeAbilityService.AuthFailType> extendDataFetchListenerWrapper) {
        final BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
        if (bdpAwemeService != null && bdpAwemeService.isSupportAwemeAuthAbility()) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d(this.c, "requestAuthTicket scopes", jSONObject);
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final Activity currentActivity = getAppContext().getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            ThreadUtil.runOnUIThread(new Runnable() { // from class: X.0BLM
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r0v3, types: [T, android.app.Dialog] */
                @Override // java.lang.Runnable
                public final void run() {
                    Ref.ObjectRef<Dialog> objectRef2 = objectRef;
                    BdpHostBaseUIService bdpHostBaseUIService = (BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class);
                    Activity activity = currentActivity;
                    objectRef2.element = bdpHostBaseUIService.getLoadingDialog(activity, UIUtils.getString(activity, R.string.__res_0x7f115a15));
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
            });
            Iterator<String> scopeKeys = jSONObject.keys();
            final ArrayList arrayList = new ArrayList();
            Intrinsics.checkNotNullExpressionValue(scopeKeys, "scopeKeys");
            while (scopeKeys.hasNext()) {
                arrayList.add(scopeKeys.next());
            }
            final String appId = getAppContext().getAppInfo().getAppId();
            Intrinsics.checkNotNull(appId);
            bdpAwemeService.requestAuthTicket(appId, arrayList, new RequestAuthTicketListener() { // from class: X.0wqo
                @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.RequestAuthTicketListener
                public final void onSuccess(final BdpAwemeService.AuthTickerRequestResult authTickerRequestResult) {
                    Intrinsics.checkNotNullParameter(authTickerRequestResult, "authTickerRequestResult");
                    if (authTickerRequestResult.canSkipConfirm()) {
                        final Ref.ObjectRef<Dialog> objectRef2 = objectRef;
                        ThreadUtil.runOnUIThread(new Runnable() { // from class: X.08FF
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Dialog dialog = objectRef2.element;
                                if (dialog != null) {
                                    dialog.dismiss();
                                }
                            }
                        });
                        AwemeAbilityServiceImpl awemeAbilityServiceImpl = this.LIZ;
                        BdpAwemeService bdpAwemeService2 = bdpAwemeService;
                        Intrinsics.checkNotNullExpressionValue(bdpAwemeService2, "bdpAwemeService");
                        ArrayList<String> arrayList2 = arrayList;
                        String str = authTickerRequestResult.ticket;
                        Intrinsics.checkNotNullExpressionValue(str, "authTickerRequestResult.ticket");
                        awemeAbilityServiceImpl.requestAuthCode(bdpAwemeService2, arrayList2, arrayList2, str, extendDataFetchListenerWrapper);
                        return;
                    }
                    final BdpAwemeService bdpAwemeService3 = bdpAwemeService;
                    String str2 = appId;
                    final JSONObject jSONObject2 = jSONObject;
                    final AwemeAbilityServiceImpl awemeAbilityServiceImpl2 = this.LIZ;
                    final ExtendDataFetchListenerWrapper<C1800600wqd, AwemeAbilityService.AuthFailType> extendDataFetchListenerWrapper2 = extendDataFetchListenerWrapper;
                    final Ref.ObjectRef<Dialog> objectRef3 = objectRef;
                    final ArrayList<String> arrayList3 = arrayList;
                    bdpAwemeService3.requestAuthScopeInfo(str2, authTickerRequestResult, new RequestAuthInfoListener() { // from class: X.0wqm
                        @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.RequestAuthInfoListener
                        public final void onSuccess(JSONObject scopeInfoMap) {
                            PermissionInfoEntity.PermissionType permissionType;
                            Intrinsics.checkNotNullParameter(scopeInfoMap, "scopeInfoMap");
                            ArrayList arrayList4 = new ArrayList();
                            Iterator<String> scopeInfoKeys = scopeInfoMap.keys();
                            Intrinsics.checkNotNullExpressionValue(scopeInfoKeys, "scopeInfoKeys");
                            while (true) {
                                String str3 = "";
                                if (!scopeInfoKeys.hasNext()) {
                                    break;
                                }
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
                                PermissionDescription permissionDescription = new PermissionDescription(strOptString);
                                PermissionInfoEntity.Builder builder = new PermissionInfoEntity.Builder();
                                Intrinsics.checkNotNullExpressionValue(scopeKey, "scopeKey");
                                builder.setPermissionKey(scopeKey);
                                builder.setPermissionName(permissionDescription.getName());
                                String extraInfo = permissionDescription.getExtraInfo();
                                if (extraInfo != null) {
                                    str3 = extraInfo;
                                }
                                builder.setPermissionSuffix(str3);
                                builder.setPermissionType(permissionType);
                                arrayList4.add(builder.build());
                            }
                            final Ref.ObjectRef<Dialog> objectRef4 = objectRef3;
                            ThreadUtil.runOnUIThread(new Runnable() { // from class: X.08FH
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Dialog dialog = objectRef4.element;
                                    if (dialog != null) {
                                        dialog.dismiss();
                                    }
                                }
                            });
                            if (arrayList4.size() == 0) {
                                extendDataFetchListenerWrapper2.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) new C1800600wqd("", new ArrayList(), null, null, 21104, 12), (C1800600wqd) AwemeAbilityService.AuthFailType.REQUEST_NO_USAGE_SCOPE, ""));
                                C1800610wqe.LIZ(awemeAbilityServiceImpl2.getAppContext(), "end", awemeAbilityServiceImpl2.AUTH_INFO, "21104", "request not usage scope");
                                return;
                            }
                            AwemeAbilityServiceImpl awemeAbilityServiceImpl3 = awemeAbilityServiceImpl2;
                            BdpAwemeService bdpAwemeService4 = bdpAwemeService3;
                            Intrinsics.checkNotNullExpressionValue(bdpAwemeService4, "bdpAwemeService");
                            String str4 = authTickerRequestResult.ticket;
                            Intrinsics.checkNotNullExpressionValue(str4, "authTickerRequestResult.ticket");
                            awemeAbilityServiceImpl3.showRequestPermissionsDialog(bdpAwemeService4, arrayList4, str4, extendDataFetchListenerWrapper2);
                        }

                        @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.RequestAuthInfoListener
                        public final void onFail(String errorCode, String errorMsg) {
                            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                            BdpLogger.i(awemeAbilityServiceImpl2.getTAG(), "requestAuthScopeInfoFail errorMsg:", errorMsg);
                            final Ref.ObjectRef<Dialog> objectRef4 = objectRef3;
                            ThreadUtil.runOnUIThread(new Runnable() { // from class: X.08FG
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Dialog dialog = objectRef4.element;
                                    if (dialog != null) {
                                        dialog.dismiss();
                                    }
                                }
                            });
                            extendDataFetchListenerWrapper2.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) new C1800600wqd("", Integer.parseInt(errorCode), new ArrayList(), arrayList3, new ArrayList()), (C1800600wqd) AwemeAbilityService.AuthFailType.REQUEST_AUTH_SCOPE_INFO_FAIL, errorMsg));
                            BdpAppContext appContext = awemeAbilityServiceImpl2.getAppContext();
                            String str3 = awemeAbilityServiceImpl2.AUTH_INFO;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("requestAuthScopeInfoFail: ");
                            sb.append(errorMsg);
                            C1800610wqe.LIZ(appContext, "end", str3, errorCode, StringBuilderCache.release(sb));
                        }
                    });
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.RequestAuthTicketListener
                public final void onFail(String errorCode, String errorMsg) {
                    Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                    BdpLogger.i(this.LIZ.getTAG(), "requestAuthTicketFail errorMsg:", errorMsg);
                    final Ref.ObjectRef<Dialog> objectRef2 = objectRef;
                    ThreadUtil.runOnUIThread(new Runnable() { // from class: X.08FE
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Dialog dialog = objectRef2.element;
                            if (dialog != null) {
                                dialog.dismiss();
                            }
                        }
                    });
                    extendDataFetchListenerWrapper.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) new C1800600wqd("", Integer.parseInt(errorCode), new ArrayList(), arrayList, new ArrayList()), (C1800600wqd) AwemeAbilityService.AuthFailType.REQUEST_AUTH_TICKET_FAIL, errorMsg));
                    BdpAppContext appContext = this.LIZ.getAppContext();
                    String str = this.LIZ.AUTH_TICKET;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("requestAuthTicketFail errorMsg:");
                    sb.append(errorMsg);
                    C1800610wqe.LIZ(appContext, "end", str, errorCode, StringBuilderCache.release(sb));
                }
            });
            return;
        }
        extendDataFetchListenerWrapper.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, new C1800600wqd("", new ArrayList(), null, null, 10403, 12), null));
        C1800610wqe.LIZ(getAppContext(), "end", "10403", "not supportAwemeAuthAbility", "");
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.aweme.AwemeAbilityService
    public void requestOpenAuth(final JSONObject scopes, final ExtendDataFetchListenerWrapper<C1800600wqd, AwemeAbilityService.AuthFailType> authResultListener) {
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        Intrinsics.checkNotNullParameter(authResultListener, "authResultListener");
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.c, "requestAuth scopes", scopes);
        }
        C1800610wqe.LIZ(getAppContext(), "start", "", "0", "");
        final ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = scopes.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "scopes.keys()");
        while (itKeys.hasNext()) {
            arrayList.add(itKeys.next());
        }
        Bundle userInfo = HostProcessBridge.getUserInfo(getAppContext().getAppInfo().getAppId());
        if (userInfo != null && new UserInfoManagerFlavor.UserInfo(userInfo).isLogin) {
            requestAuthTicket(scopes, authResultListener);
        } else {
            ((ExitReasonService) getAppContext().getService(ExitReasonService.class)).setExitReason(ExitReason.API, "showDouyinOpenAuth");
            ((HostService) getAppContext().getService(HostService.class)).loginHostApp(new HostService.HostAppLoginListener() { // from class: X.0wqk
                @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                public final void onLoginUnSupport() {
                    BdpLogger.i(this.LIZ.getTAG(), "onLoginUnSupport");
                    authResultListener.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, new C1800600wqd("", 21100, new ArrayList(), arrayList, new ArrayList()), null));
                    C1800610wqe.LIZ(this.LIZ.getAppContext(), "end", this.LIZ.AUTH_LOGIN, "21100", "onLoginUnSupport");
                }

                @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                public final void onLoginWhenBackground() {
                    BdpLogger.i(this.LIZ.getTAG(), "onLoginWhenBackground");
                    authResultListener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) new C1800600wqd("", 21100, new ArrayList(), arrayList, new ArrayList()), (C1800600wqd) AwemeAbilityService.AuthFailType.LOGIN_FAIL, "background"));
                    C1800610wqe.LIZ(this.LIZ.getAppContext(), "end", this.LIZ.AUTH_LOGIN, "21100", "onLoginWhenBackground");
                }

                @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                public final void onLoginSuccess(BdpUserInfo userInfo2) {
                    Intrinsics.checkNotNullParameter(userInfo2, "userInfo");
                    this.LIZ.requestAuthTicket(scopes, authResultListener);
                }

                @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                public final void onLoginFail(String failReason) {
                    Intrinsics.checkNotNullParameter(failReason, "failReason");
                    BdpLogger.i(this.LIZ.getTAG(), "onLoginFail failReason:", failReason);
                    authResultListener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) new C1800600wqd("", 21100, new ArrayList(), arrayList, new ArrayList()), (C1800600wqd) AwemeAbilityService.AuthFailType.LOGIN_FAIL, failReason));
                    BdpAppContext appContext = this.LIZ.getAppContext();
                    String str = this.LIZ.AUTH_LOGIN;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onLoginFail failReason:");
                    sb.append(failReason);
                    C1800610wqe.LIZ(appContext, "end", str, "21100", StringBuilderCache.release(sb));
                }
            });
        }
    }

    public final void showRequestPermissionsDialog(final BdpAwemeService bdpAwemeService, final List<? extends PermissionInfoEntity> list, final String str, final ExtendDataFetchListenerWrapper<C1800600wqd, AwemeAbilityService.AuthFailType> extendDataFetchListenerWrapper) {
        int i;
        AuthorizeUIManager authorizeUIManager = ((AuthorizationService) getAppContext().getService(AuthorizationService.class)).getAuthorizeUIManager();
        if (list.size() > 1) {
            i = 5;
        } else {
            i = 1;
        }
        AuthViewProperty authViewPropertyCreateAuthViewProperty$default = AuthorizeUIManager.createAuthViewProperty$default(authorizeUIManager, i, list, null, null, 12, null);
        if (authViewPropertyCreateAuthViewProperty$default == null) {
            ExtendDataFetchResult.Companion companion = ExtendDataFetchResult.Companion;
            ResultType resultType = ResultType.ERROR_INTERNAL_ERROR;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((PermissionInfoEntity) it.next()).permissionKey);
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : list) {
                if (((PermissionInfoEntity) obj).permissionType != PermissionInfoEntity.PermissionType.DEFAULT_NOT_CHOSEN) {
                    arrayList3.add(obj);
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((PermissionInfoEntity) it2.next()).permissionKey);
            }
            extendDataFetchListenerWrapper.onCompleted(companion.createSpecifyCommonError(resultType, new C1800600wqd("", 10403, arrayList, arrayList2, arrayList4), "create auth view error"));
            C1800610wqe.LIZ(getAppContext(), "end", this.AUTH_DIALOG, "10403", "create auth view error");
            return;
        }
        final BdpAppContext appContext = getAppContext();
        final ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it3 = list.iterator();
        while (it3.hasNext()) {
            arrayList5.add(((PermissionInfoEntity) it3.next()).permissionKey);
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj2 : list) {
            if (((PermissionInfoEntity) obj2).permissionType != PermissionInfoEntity.PermissionType.DEFAULT_NOT_CHOSEN) {
                arrayList6.add(obj2);
            }
        }
        final ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList6, 10));
        Iterator it4 = arrayList6.iterator();
        while (it4.hasNext()) {
            arrayList7.add(((PermissionInfoEntity) it4.next()).permissionKey);
        }
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).executeCPU(new Runnable() { // from class: X.0x3k
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BdpAppEvent.Builder builder = BdpAppEvent.builder("aweme_auth_notify", appContext.getAppInfo().getSchemeInfo(), null);
                builder.kv("params_for_special", "uc_login");
                builder.kv("enter_method", "inside");
                builder.kv("panel_type", "half");
                String appName = BdpAppInfoUtil.getInstance().getAppName();
                Intrinsics.checkNotNullExpressionValue(appName, "getInstance().appName");
                String lowerCase = appName.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                builder.kv("auth_source", lowerCase);
                builder.kv("client_key", appContext.getAppInfo().getAppId());
                builder.kv("client_app_type", "2");
                builder.kv("show_order", 1);
                builder.kv("auth_info_all", CollectionsKt___CollectionsKt.joinToString$default(arrayList5, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                builder.kv("auth_info_show", CollectionsKt___CollectionsKt.joinToString$default(arrayList5, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                builder.kv("auth_info_select", CollectionsKt___CollectionsKt.joinToString$default(arrayList7, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                builder.kv("is_bdp_union_op_auth", "0");
                builder.flush();
            }
        });
        Activity currentActivity = getAppContext().getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        authorizeUIManager.showAuthDialog(currentActivity, authViewPropertyCreateAuthViewProperty$default, new AppAuthResultListener() { // from class: X.0wqj
            @Override // com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener
            public final void onError(String str2) {
                AppAuthResultListener.DefaultImpls.onError(this, str2);
            }

            @Override // com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener
            public final void onDenied(List<AppAuthResultListener.PermissionEntity> resultList, SandboxJsonObject sandboxJsonObject) {
                Intrinsics.checkNotNullParameter(resultList, "resultList");
                BdpLogger.i(this.LIZ.getTAG(), "showRequestPermissionsDialog onDenied");
                List<PermissionInfoEntity> list2 = list;
                final ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it5 = list2.iterator();
                while (it5.hasNext()) {
                    arrayList8.add(((PermissionInfoEntity) it5.next()).permissionKey);
                }
                final BdpAppContext appContext2 = this.LIZ.getAppContext();
                final ArrayList arrayList9 = new ArrayList();
                Intrinsics.checkNotNullParameter(appContext2, "appContext");
                ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).executeCPU(new Runnable() { // from class: X.0x3m
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BdpAppEvent.Builder builder = BdpAppEvent.builder("aweme_auth_refuse", appContext2.getAppInfo().getSchemeInfo(), null);
                        builder.kv("params_for_special", "uc_login");
                        builder.kv("enter_method", "inside");
                        builder.kv("panel_type", "half");
                        String appName = BdpAppInfoUtil.getInstance().getAppName();
                        Intrinsics.checkNotNullExpressionValue(appName, "getInstance().appName");
                        String lowerCase = appName.toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        builder.kv("auth_source", lowerCase);
                        builder.kv("client_key", appContext2.getAppInfo().getAppId());
                        builder.kv("client_app_type", "2");
                        builder.kv("show_order", 1);
                        builder.kv("auth_info_all", CollectionsKt___CollectionsKt.joinToString$default(arrayList8, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                        builder.kv("auth_info_show", CollectionsKt___CollectionsKt.joinToString$default(arrayList8, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                        builder.kv("auth_info_select", CollectionsKt___CollectionsKt.joinToString$default(arrayList9, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                        builder.kv("refuse_type", "refuse");
                        builder.flush();
                    }
                });
                extendDataFetchListenerWrapper.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) new C1800600wqd("", 21105, new ArrayList(), arrayList8, new ArrayList()), (C1800600wqd) AwemeAbilityService.AuthFailType.CANCEL, "cancel"));
                C1800610wqe.LIZ(this.LIZ.getAppContext(), "end", this.LIZ.AUTH_DIALOG, "21105", "auth denied");
            }

            @Override // com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener
            public final void onGranted(List<AppAuthResultListener.PermissionEntity> resultList, SandboxJsonObject sandboxJsonObject) {
                Intrinsics.checkNotNullParameter(resultList, "resultList");
                ArrayList arrayList8 = new ArrayList();
                for (Object obj3 : resultList) {
                    if (((AppAuthResultListener.PermissionEntity) obj3).isGranted) {
                        arrayList8.add(obj3);
                    }
                }
                final ArrayList arrayList9 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList8, 10));
                Iterator it5 = arrayList8.iterator();
                while (it5.hasNext()) {
                    arrayList9.add(((AppAuthResultListener.PermissionEntity) it5.next()).permissionKey);
                }
                final BdpAppContext appContext2 = this.LIZ.getAppContext();
                List<PermissionInfoEntity> list2 = list;
                final ArrayList arrayList10 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it6 = list2.iterator();
                while (it6.hasNext()) {
                    arrayList10.add(((PermissionInfoEntity) it6.next()).permissionKey);
                }
                Intrinsics.checkNotNullParameter(appContext2, "appContext");
                ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).executeCPU(new Runnable() { // from class: X.0x3j
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BdpAppEvent.Builder builder = BdpAppEvent.builder("aweme_auth_submit", appContext2.getAppInfo().getSchemeInfo(), null);
                        builder.kv("params_for_special", "uc_login");
                        builder.kv("enter_method", "inside");
                        builder.kv("panel_type", "half");
                        String appName = BdpAppInfoUtil.getInstance().getAppName();
                        Intrinsics.checkNotNullExpressionValue(appName, "getInstance().appName");
                        String lowerCase = appName.toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        builder.kv("auth_source", lowerCase);
                        builder.kv("client_key", appContext2.getAppInfo().getAppId());
                        builder.kv("client_app_type", "2");
                        builder.kv("auth_info_all", CollectionsKt___CollectionsKt.joinToString$default(arrayList10, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                        builder.kv("auth_info_show", CollectionsKt___CollectionsKt.joinToString$default(arrayList10, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                        builder.kv("auth_info_select", CollectionsKt___CollectionsKt.joinToString$default(arrayList9, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                        builder.kv("is_bdp_union_op_auth", "0");
                        builder.flush();
                    }
                });
                AwemeAbilityServiceImpl awemeAbilityServiceImpl = this.LIZ;
                BdpAwemeService bdpAwemeService2 = bdpAwemeService;
                List<PermissionInfoEntity> list3 = list;
                ArrayList arrayList11 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                Iterator<T> it7 = list3.iterator();
                while (it7.hasNext()) {
                    arrayList11.add(((PermissionInfoEntity) it7.next()).permissionKey);
                }
                awemeAbilityServiceImpl.requestAuthCode(bdpAwemeService2, arrayList11, arrayList9, str, extendDataFetchListenerWrapper);
            }
        });
    }

    public final void requestAuthCode(BdpAwemeService bdpAwemeService, final List<String> list, final List<String> list2, String str, final ExtendDataFetchListenerWrapper<C1800600wqd, AwemeAbilityService.AuthFailType> extendDataFetchListenerWrapper) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.c, "requestAuthCode scopeKeyList", list2);
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Activity currentActivity = getAppContext().getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        ThreadUtil.runOnUIThread(new Runnable() { // from class: X.0BLL
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r0v3, types: [T, android.app.Dialog] */
            @Override // java.lang.Runnable
            public final void run() {
                Ref.ObjectRef<Dialog> objectRef2 = objectRef;
                BdpHostBaseUIService bdpHostBaseUIService = (BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class);
                Activity activity = currentActivity;
                objectRef2.element = bdpHostBaseUIService.getLoadingDialog(activity, UIUtils.getString(activity, R.string.__res_0x7f115a98));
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
        });
        String appId = getAppContext().getAppInfo().getAppId();
        Intrinsics.checkNotNull(appId);
        bdpAwemeService.requestAuthCode(appId, list2, str, new RequestAuthCodeListener() { // from class: X.0wqi
            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.RequestAuthCodeListener
            public final void onSuccess(String authCode) {
                Intrinsics.checkNotNullParameter(authCode, "authCode");
                final Ref.ObjectRef<Dialog> objectRef2 = objectRef;
                ThreadUtil.runOnUIThread(new Runnable() { // from class: X.08FD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Dialog dialog = objectRef2.element;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                    }
                });
                ExtendDataFetchListenerWrapper<C1800600wqd, AwemeAbilityService.AuthFailType> extendDataFetchListenerWrapper2 = extendDataFetchListenerWrapper;
                ExtendDataFetchResult.Companion companion = ExtendDataFetchResult.Companion;
                List<String> list3 = list2;
                extendDataFetchListenerWrapper2.onCompleted(companion.createOK(new C1800600wqd(authCode, list3, list, list3, 0, 16)));
                C1800610wqe.LIZ(this.getAppContext(), "end", this.AUTH_CODE, "0", "");
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.RequestAuthCodeListener
            public final void onFail(String errorCode, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                BdpLogger.i(this.getTAG(), "requestAuthCodeFail errorMsg:", errorMsg);
                final Ref.ObjectRef<Dialog> objectRef2 = objectRef;
                ThreadUtil.runOnUIThread(new Runnable() { // from class: X.08FC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Dialog dialog = objectRef2.element;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                    }
                });
                ExtendDataFetchListenerWrapper<C1800600wqd, AwemeAbilityService.AuthFailType> extendDataFetchListenerWrapper2 = extendDataFetchListenerWrapper;
                ExtendDataFetchResult.Companion companion = ExtendDataFetchResult.Companion;
                List<String> list3 = list2;
                extendDataFetchListenerWrapper2.onCompleted(companion.createCustomizeFail((ExtendDataFetchResult.Companion) new C1800600wqd("", Integer.parseInt(errorCode), list3, list, list3), (C1800600wqd) AwemeAbilityService.AuthFailType.REQUEST_AUTH_CODE_FAIL, errorMsg));
                C1800610wqe.LIZ(this.getAppContext(), "end", this.AUTH_CODE, errorCode, errorMsg);
            }
        });
    }
}
