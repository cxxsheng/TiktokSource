package com.ss.android.ugc.aweme.compliance.protection.serviceimpl;

import X.C020P;
import X.C1029890cnY;
import X.C1315910kEs;
import X.C1316040kF5;
import X.C1316210kFM;
import X.C2249061Cth;
import X.C818910Vxe;
import X.C819790Vz4;
import X.C965260b7J;
import X.C965270b7K;
import X.InterfaceC1315840kEl;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodManager;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodParams;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpIpcHostMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.interceptor.IInterceptor;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.compliance.api.interfaces.ParentalPlatformInfoCallback;
import com.ss.android.ugc.aweme.compliance.api.model.NotifyParentMode;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.protection.digitalwellbeing.TeenagerProtectionToolsActivity;
import com.ss.android.ugc.aweme.compliance.protection.digitalwellbeing.jsb.TeenagerProtectionToolsItemClickMethod;
import com.ss.android.ugc.aweme.compliance.protection.parentalplatform.ParentalPlatformManager;
import com.ss.android.ugc.aweme.compliance.protection.parentalplatform.ParentalPlatformShareManager;
import com.ss.android.ugc.aweme.compliance.protection.parentalplatform.api.ParentalPlatformApi;
import com.ss.android.ugc.aweme.compliance.protection.parentalplatform.ui.ParentAcceptBindingContainerFragment;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.ParentalPlatformServiceImpl;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.task.NetworkObserveTask;
import com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockRuler;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.SetTimeLockActivity;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.ComplianceSetting;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.MinorStatus;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.teen.api.TeenServiceProxy;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class ParentalPlatformServiceImpl implements IParentalPlatformService {
    public static volatile ParentalPlatformServiceImpl LIZIZ;
    public final String LIZ = "teen_protection?type=teen_mode";

    public static ParentalPlatformServiceImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ParentalPlatformServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ParentalPlatformServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService
    public final boolean showChatLockEntrance() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService
    public final Object provideParentalPlatformManager() {
        return ParentalPlatformManager.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService
    public final boolean canApplyToParent() {
        return ParentalPlatformShareManager.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService
    public final IParentalPlatformService.Role getRole() {
        C819790Vz4 c819790Vz4 = C819790Vz4.LIZ;
        return C819790Vz4.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService
    public final IInterceptor provideChatSetInterceptor() {
        return new C1029890cnY();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService
    public final Object provideChatSetRouter() {
        return new C1029890cnY();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService
    public final IInterceptor provideParentalPlatformInterceptor() {
        return new C1316040kF5();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService
    public final Object provideParentalPlatformRouter() {
        return new C1316040kF5();
    }

    public static IParentalPlatformService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IParentalPlatformService.class, false);
        if (serviceFromMap != null) {
            return (IParentalPlatformService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService
    public final List<LegoTask> createAppLaunchLegoTask() {
        CrashlyticsWrapper.log("ParentalPlatformServiceImpl", "create app launch lego task");
        return CollectionsKt__CollectionsJVMKt.listOf(new NetworkObserveTask());
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService
    public final List<Class<? extends IDLXBridgeMethod>> teenagerProtectionToolsPoiModuleXBridgeList() {
        return CollectionsKt__CollectionsKt.mutableListOf(TeenagerProtectionToolsItemClickMethod.class, C1316210kFM.class);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService
    public final void setComplianceParental(ComplianceSetting complianceSetting) {
        C819790Vz4 c819790Vz4 = C819790Vz4.LIZ;
        C819790Vz4.LIZLLL(complianceSetting);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService
    public final IParentalPlatformService.Role getRole(ComplianceSetting complianceSetting) {
        C819790Vz4 c819790Vz4 = C819790Vz4.LIZ;
        return C819790Vz4.LIZJ(complianceSetting);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService
    public final boolean isParentalQRCode(String result) {
        Intrinsics.checkNotNullParameter(result, "result");
        ParentalPlatformManager.LIZ.getClass();
        return StringsKt__StringsKt.contains((CharSequence) result, (CharSequence) "/falcon/rn/guardian_child", true);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService
    public final boolean isTeenageModeQRCode(String str) {
        boolean zContains;
        if (str != null) {
            zContains = StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) this.LIZ, true);
            if (zContains) {
                SetTimeLockActivity.a4(1, AppContextManager.INSTANCE.getApplicationContext(), null);
            }
        } else {
            zContains = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isTeenageModeQRCode ");
        sb.append(zContains);
        ALog.i("ParentalPlatformServiceImpl", StringBuilderCache.release(sb));
        return zContains;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService
    public final void registerMiniAppMethod(Context context) {
        BdpHostMethodManager bdpHostMethodManager = BdpHostMethodManager.getInstance();
        bdpHostMethodManager.registerHostMethod(new BdpIpcHostMethod() { // from class: X.0kFF
            @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpIpcHostMethod
            public final BdpHostMethodResult callSync(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                ComplianceServiceProvider.settingsService().LIZJ("GuardianPlatformStateChangedMethod callSync");
                ParentalPlatformServiceImpl.LIZ().syncComplianceParentSettings(new C858660XfZ(TokenEnum.GUARDIAN_PLATFORM_STATE_CHANGED_SYNC).LIZJ(), null);
                BdpHostMethodResult bdpHostMethodResultBuild = BdpHostMethodResult.Builder.createOk().build();
                Intrinsics.checkNotNullExpressionValue(bdpHostMethodResultBuild, "build(...)");
                return bdpHostMethodResultBuild;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpIpcHostMethod
            public final void callAsync(JSONObject params, BdpHostMethodCallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                ComplianceServiceProvider.settingsService().LIZJ("GuardianPlatformStateChangedMethod callAsync");
                ParentalPlatformServiceImpl.LIZ().syncComplianceParentSettings(new C858660XfZ(TokenEnum.GUARDIAN_PLATFORM_STATE_CHANGED_ASYNC).LIZJ(), null);
                try {
                    int i = JSONObjectProtectorUtils.getInt(params, "state");
                    int i2 = JSONObjectProtectorUtils.getInt(params, "role");
                    if (i == 1 && i2 == 1) {
                        Iterator it = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
                        while (it.hasNext()) {
                            Activity activity = (Activity) it.next();
                            if (activity instanceof TeenagerProtectionToolsActivity) {
                                ((TeenagerProtectionToolsActivity) activity).finish();
                                callback.onResponse(BdpHostMethodResult.Builder.createOk().build());
                                return;
                            }
                        }
                    }
                    callback.onResponse(BdpHostMethodResult.Builder.createOk().build());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.dig2.exp5.m.gua", "calas", "java/lang/Exception", ProfileManager.VERSION);
                    callback.onResponse(BdpHostMethodResult.Builder.createFail("cannot parse params").build());
                }
            }
        });
        bdpHostMethodManager.registerHostMethod(new BdpHostMethod() { // from class: X.0kFU
            @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
            public final BdpHostMethodResult callSync(BdpHostMethodParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getMethodName());
                sb.append(" cannot be called by callSync, use callAsync instead");
                BdpHostMethodResult bdpHostMethodResultBuildFail = buildFail(StringBuilderCache.release(sb));
                Intrinsics.checkNotNullExpressionValue(bdpHostMethodResultBuildFail, "buildFail(...)");
                return bdpHostMethodResultBuildFail;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
            public final void callAsync(final BdpHostMethodParams bdpHostMethodParams, final BdpHostMethodCallback callback) {
                Intrinsics.checkNotNullParameter(bdpHostMethodParams, "bdpHostMethodParams");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).runOnUIThread(new Runnable() { // from class: X.0kFV
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws NumberFormatException {
                            FragmentActivity fragmentActivity;
                            JSONObject params = bdpHostMethodParams.getParams();
                            Intrinsics.checkNotNullExpressionValue(params, "getParams(...)");
                            String string = JSONObjectProtectorUtils.getString(params, "source_object_id");
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            long j = Long.parseLong(string);
                            final BdpHostMethodCallback bdpHostMethodCallback = callback;
                            final C1316290kFU c1316290kFU = this;
                            InterfaceC1237904m6 interfaceC1237904m6 = new InterfaceC1237904m6() { // from class: X.0kFR
                                @Override // X.InterfaceC1237904m6
                                public final void LIZ() {
                                    bdpHostMethodCallback.onResponse(buildOk());
                                }

                                @Override // X.InterfaceC1237904m6
                                public final void LIZIZ(String message) {
                                    Intrinsics.checkNotNullParameter(message, "message");
                                    bdpHostMethodCallback.onResponse(buildFail(message));
                                }
                            };
                            Activity activity = bdpHostMethodParams.getActivity();
                            Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
                            if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
                                new ParentAcceptBindingContainerFragment(interfaceC1237904m6, j).showNow(fragmentActivity.getSupportFragmentManager(), "parent_accept_binding");
                            }
                        }
                    });
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.dig2.exp5.m.par15", "calpar4acc3bin2", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    callback.onResponse(buildFail("object_id_parse_fail"));
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com6.pro1.dig2.exp5.m.par15", "calpar4acc3bin2", "org/json/JSONException", ProfileManager.VERSION);
                    callback.onResponse(buildFail("params_parse_fail"));
                }
            }
        });
        bdpHostMethodManager.registerHostMethod(new BdpHostMethod() { // from class: X.0kFT
            @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
            public final BdpHostMethodResult callSync(BdpHostMethodParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getMethodName());
                sb.append(" cannot be called by callSync, use callAsync instead");
                BdpHostMethodResult bdpHostMethodResultBuildFail = buildFail(StringBuilderCache.release(sb));
                Intrinsics.checkNotNullExpressionValue(bdpHostMethodResultBuildFail, "buildFail(...)");
                return bdpHostMethodResultBuildFail;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
            public final void callAsync(final BdpHostMethodParams bdpHostMethodParams, final BdpHostMethodCallback callback) {
                Intrinsics.checkNotNullParameter(bdpHostMethodParams, "bdpHostMethodParams");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).runOnUIThread(new Runnable() { // from class: X.0kFW
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z;
                            JSONObject params = bdpHostMethodParams.getParams();
                            Intrinsics.checkNotNullExpressionValue(params, "getParams(...)");
                            SharePackage.Builder builder = new SharePackage.Builder();
                            String string = JSONObjectProtectorUtils.getString(params, MiPushMessage.KEY_TITLE);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            builder.LJI(string);
                            String string2 = JSONObjectProtectorUtils.getString(params, Constants.APP_ID);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            builder.LIZJ(Constants.APP_ID, string2);
                            String string3 = JSONObjectProtectorUtils.getString(params, "app_name");
                            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                            builder.LIZJ("app_name", string3);
                            String string4 = JSONObjectProtectorUtils.getString(params, "image_url");
                            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                            builder.LIZJ("thumb_url", string4);
                            if (JSONObjectProtectorUtils.getInt(params, "app_type") == 2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            builder.LIZLLL("is_game", z);
                            String string5 = JSONObjectProtectorUtils.getString(params, "query");
                            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                            builder.LIZJ("query", string5);
                            String string6 = JSONObjectProtectorUtils.getString(params, MiPushMessage.KEY_EXTRA);
                            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                            builder.LIZJ(MiPushMessage.KEY_EXTRA, string6);
                            builder.itemType("game");
                            builder.getClass();
                            SharePackage sharePackage = new SharePackage(builder);
                            Activity activity = bdpHostMethodParams.getActivity();
                            Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
                            ParentalPlatformShareManager.LIZJ(activity, sharePackage);
                            callback.onResponse(buildOk());
                        }
                    });
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.dig2.exp5.m.par38", "calas", "org/json/JSONException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(getMethodName());
                    sb.append(" fail due to ");
                    sb.append(e);
                    ALog.e("parental_share", StringBuilderCache.release(sb));
                    callback.onResponse(buildFail("params_parse_fail"));
                }
            }
        });
        bdpHostMethodManager.registerHostMethod(new BdpIpcHostMethod() { // from class: X.0kFP
            @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpIpcHostMethod
            public final BdpHostMethodResult callSync(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getMethodName());
                sb.append(" cannot be called by callSync, use callAsync instead");
                BdpHostMethodResult bdpHostMethodResultBuildFail = buildFail(StringBuilderCache.release(sb));
                Intrinsics.checkNotNullExpressionValue(bdpHostMethodResultBuildFail, "buildFail(...)");
                return bdpHostMethodResultBuildFail;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpIpcHostMethod
            public final void callAsync(JSONObject params, BdpHostMethodCallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    String string = JSONObjectProtectorUtils.getString(params, "share_url");
                    int i = JSONObjectProtectorUtils.getInt(params, "type");
                    if (i != 1) {
                        if (i != 2) {
                            callback.onResponse(buildFail("type_out_boundary"));
                            return;
                        }
                        Intrinsics.checkNotNull(string);
                        ParentalPlatformShareManager.LIZLLL(2, string);
                        callback.onResponse(buildOk());
                        return;
                    }
                    Intrinsics.checkNotNull(string);
                    ParentalPlatformShareManager.LIZLLL(1, string);
                    callback.onResponse(buildOk());
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.dig2.exp5.m.par27", "calas", "org/json/JSONException", ProfileManager.VERSION);
                    ALog.e("parental_share", getMethodName() + " fail due to " + e);
                    callback.onResponse(buildFail("params_parse_failure"));
                }
            }
        });
        bdpHostMethodManager.registerHostMethod(new BdpIpcHostMethod() { // from class: X.0kFQ
            @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpIpcHostMethod
            public final BdpHostMethodResult callSync(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getMethodName());
                sb.append(" cannot be called by callSync, use callAsync instead");
                BdpHostMethodResult bdpHostMethodResultBuildFail = buildFail(StringBuilderCache.release(sb));
                Intrinsics.checkNotNullExpressionValue(bdpHostMethodResultBuildFail, "buildFail(...)");
                return bdpHostMethodResultBuildFail;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpIpcHostMethod
            public final void callAsync(JSONObject params, BdpHostMethodCallback callback) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("isEnabled", true);
                jSONObject.put("ab", 1);
                callback.onResponse(buildOk(jSONObject));
            }
        });
        bdpHostMethodManager.registerHostMethod(new BdpIpcHostMethod() { // from class: X.0kFS
            @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpIpcHostMethod
            public final BdpHostMethodResult callSync(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getMethodName());
                sb.append(" cannot be called by callSync, use callAsync instead");
                BdpHostMethodResult bdpHostMethodResultBuildFail = buildFail(StringBuilderCache.release(sb));
                Intrinsics.checkNotNullExpressionValue(bdpHostMethodResultBuildFail, "buildFail(...)");
                return bdpHostMethodResultBuildFail;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpIpcHostMethod
            public final void callAsync(JSONObject params, BdpHostMethodCallback callback) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    int i = JSONObjectProtectorUtils.getInt(params, "type");
                    if (i != 1 && i != 2) {
                        callback.onResponse(buildFail("type_out_boundary"));
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    if (i != 1) {
                        jSONObject.put("isInstalled", new QQChannel().isInstalled(applicationContext));
                    } else {
                        jSONObject.put("isInstalled", new WechatChannel().isInstalled(applicationContext));
                    }
                    callback.onResponse(buildOk(jSONObject));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.dig2.exp5.m.thi9", "calas", "org/json/JSONException", ProfileManager.VERSION);
                    ALog.e("parental_share", getMethodName() + " fail due to " + e);
                    callback.onResponse(buildFail("type_parse_fail"));
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService
    public final boolean interceptQRCode(String str) {
        ParentalPlatformManager parentalPlatformManager = ParentalPlatformManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interceptQRCode ");
        sb.append(str);
        CrashlyticsWrapper.log("ParentalPlatformManager", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str) && str != null) {
            ParentalPlatformManager.LIZ.getClass();
            if (!StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) "/falcon/rn/guardian_child", true)) {
                CrashlyticsWrapper.log("ParentalPlatformManager", "interceptQRCode not parental QR code");
                return false;
            }
            if (!AccountProxyService.userService().isLogin()) {
                Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity == null) {
                    currentActivity = AppContextManager.INSTANCE.getApplicationContext();
                }
                AccountProxyService.showLogin(currentActivity, "qr_code_detail", "auto");
                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f115474).show();
                CrashlyticsWrapper.log("ParentalPlatformManager", "interceptQRCode not login");
                return true;
            }
            C819790Vz4 c819790Vz4 = C819790Vz4.LIZ;
            if (C819790Vz4.LIZIZ() == IParentalPlatformService.Role.CLOSE) {
                CrashlyticsWrapper.log("ParentalPlatformManager", "interceptQRCode role close");
                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f114f0b).show();
                return true;
            }
            if (!C818910Vxe.LIZ.LJI().getCache().booleanValue()) {
                return false;
            }
            CrashlyticsWrapper.log("ParentalPlatformManager", "interceptQRCode force minor");
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116263).show();
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService
    public final void syncComplianceParentSettings(C1315910kEs token, ParentalPlatformInfoCallback parentalPlatformInfoCallback) {
        Intrinsics.checkNotNullParameter(token, "token");
        C020P.LIZ("ParentalPlatformServiceImpl syncComplianceParentSettings");
        ParentalPlatformManager.LIZ.getClass();
        ParentalPlatformManager.LJFF(token, parentalPlatformInfoCallback);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService
    public final void checkBeforeShareByIM(final C1315910kEs token, final Function0<Unit> shareCallback) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(shareCallback, "shareCallback");
        C020P.LIZ("ParentalPlatformServiceImpl checkBeforeShareIM");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("compliance_protection_path", "ParentalPlatformServiceImpl");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("new_compliance_protection_log", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.serviceimpl.ParentalPlatformServiceImpl", "com.ss.android.ugc.aweme.compliance.protection.serviceimpl.ParentalPlatformServiceImpl", "checkBeforeShareByIM", "(Lcom/ss/android/ugc/aweme/compliance/api/config/ComplianceProtectionToken;Lkotlin/jvm/functions/Function0;)V", "0");
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        ComplianceManager.LIZIZ(token, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.protection.serviceimpl.ParentalPlatformServiceImpl.checkBeforeShareByIM.1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        }, new InterfaceC1315840kEl() { // from class: X.0kEe
            @Override // X.InterfaceC1315840kEl
            public final void onFailed() {
                CrashlyticsWrapper.log("parental_platform_share", "compliance settings cannot access, share continue");
                shareCallback.invoke();
            }

            @Override // X.InterfaceC1315840kEl
            public final void LIZ(ComplianceSetting complianceSetting) {
                MinorStatus minorStatus;
                if (complianceSetting != null && (minorStatus = complianceSetting.getMinorStatus()) != null && minorStatus.getMinorMode()) {
                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f111e14).show();
                    if (complianceSetting != null) {
                        C1315910kEs c1315910kEs = token;
                        ComplianceManager complianceManager2 = ComplianceManager.LIZ;
                        ComplianceManager.LJIILJJIL(complianceSetting);
                        if (!ComplianceServiceProvider.businessService().isGuestMode()) {
                            C020P.LIZ("ParentalPlatformServiceImpl checkBeforeShareIM onSuccess.");
                            ComplianceServiceProvider.teenModeService().processComplianceSettings(c1315910kEs, complianceSetting);
                            return;
                        }
                        return;
                    }
                    return;
                }
                shareCallback.invoke();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService
    public final void applyToParent(Context context, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("action_type", "click");
        eventMapBuilder.appendParam("enter_from", enterFrom);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_mode_parent_close", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.parentalplatform.ParentalPlatformShareManager", "com.ss.android.ugc.aweme.compliance.protection.parentalplatform.ParentalPlatformShareManager", "applyToParent", "(Landroid/content/Context;Ljava/lang/String;)V", "0");
        ParentalPlatformManager.LIZ.getClass();
        String strLIZIZ = ParentalPlatformManager.LIZIZ("apply_to_parent");
        if (!StringsKt__StringsKt.isBlank(strLIZIZ)) {
            MiniAppServiceProxy.inst().getService().openMiniApp(context, ParentalPlatformShareManager.LIZ(strLIZIZ, enterFrom), new ExtraParams());
        } else {
            ComplianceManager complianceManager = ComplianceManager.LIZ;
            SmartRouter.buildRoute(context, ComplianceManager.LJ()).open();
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService
    public final void enterDigitalWellbeing(Activity activity, C1315910kEs token) {
        String str;
        String strLIZ;
        Intrinsics.checkNotNullParameter(token, "token");
        C020P.LIZ("ParentalPlatformServiceImpl enterDigitalWellbeing");
        ParentalPlatformManager parentalPlatformManager = ParentalPlatformManager.LIZ;
        CrashlyticsWrapper.log("ParentalPlatformManager", "enterDigitalWellbeing");
        if (activity == null) {
            CrashlyticsWrapper.log("ParentalPlatformManager", "enterDigitalWellbeing context null");
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(activity)) {
            CrashlyticsWrapper.log("ParentalPlatformManager", "enterDigitalWellbeing network unavailable");
            DmtToast.makeNeutralToast(activity, activity.getString(R.string.__res_0x7f11891f)).show();
            return;
        }
        C020P.LIZ("ParentalPlatformManager enterDigitalWellbeing syncParentalData");
        if (TeenServiceProxy.INSTANCE.getMultiAppAdapter().LIZIZ()) {
            C819790Vz4 c819790Vz4 = C819790Vz4.LIZ;
            if (C819790Vz4.LIZIZ() == IParentalPlatformService.Role.CHILD) {
                C965270b7K c965270b7K = C965260b7J.LIZ;
                if (c965270b7K == null || (strLIZ = c965270b7K.LIZ()) == null) {
                    strLIZ = "";
                }
                if (!StringsKt__StringsKt.isBlank(strLIZ)) {
                    MiniAppServiceProxy.inst().getService().openMiniApp(activity, strLIZ, new ExtraParams());
                } else {
                    C2249061Cth.LIZLLL();
                    C2249061Cth c2249061Cth = C2249061Cth.LJFF;
                    ComplianceManager complianceManager = ComplianceManager.LIZ;
                    String cache = SharePrefCache.inst().getGuardianChildScheme().getCache();
                    if (cache == null || !(!TextUtils.isEmpty(cache))) {
                        cache = "aweme://webview/?url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Frn%2Fguardian_child_d%2F%3Fhide_nav_bar%3D1&hide_nav_bar=1&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fchannel_name%3Dfe_app_rn_patch%26bundle_name%3Dfe_app_rn%26module_name%3Dpage_guardian_child_d%26bg_theme%3D%2523161823%26loading_bgcolor%3D%2523161823%26hide_nav_bar%3D1";
                    }
                    c2249061Cth.LJIIIZ(cache);
                }
                CrashlyticsWrapper.log("ParentalPlatformManager", "open前端页面");
                return;
            }
        }
        ParentalPlatformManager.LIZ.getClass();
        if (TimeLockRuler.isTeenModeON()) {
            str = "//teenage/setting";
        } else {
            str = "aweme://lynxview?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fchild_protection%2Fteen%2Ftemplate.js&hide_loading=1&hide_nav_bar=true&use_gecko_first=1&dynamic=1&use_bdx=1&should_full_screen=1&drag_by_gesture=1&disable_swipe=1&ab_params=social_fe_activity";
        }
        SmartRouter.buildRoute(activity, str).open();
        CrashlyticsWrapper.log("ParentalPlatformManager", "open //teenage/setting");
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService
    public final ListenableFuture<BaseResponse> modifySetting(String str, String str2, Map<String, String> map) {
        return ParentalPlatformApi.LIZLLL(str, str2, map);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService
    public final void setParentalData(ParentalPlatformInfoCallback parentalPlatformInfoCallback, ComplianceSetting complianceSetting, ComplianceSetting complianceSetting2) {
        ParentalPlatformManager.LIZ.getClass();
        if (complianceSetting != null) {
            boolean zLIZJ = ParentalPlatformManager.LIZJ(complianceSetting2, complianceSetting);
            if (parentalPlatformInfoCallback != null) {
                parentalPlatformInfoCallback.onSuccess(complianceSetting, zLIZJ);
            }
            NotifyParentMode notifyParentMode = new NotifyParentMode();
            notifyParentMode.setNotifyParentModeOnly(true);
            EventBusWrapper.post(notifyParentMode);
        }
    }
}
