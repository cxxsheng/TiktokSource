package com.ss.android.ugc.aweme.compliance.business;

import O.O;
import X.C01IC;
import X.C01ID;
import X.C025V;
import X.C02HZ;
import X.C0L19;
import X.C1270770j44;
import X.C1786620wU5;
import X.C18BI;
import X.C18NV;
import X.C18NZ;
import X.C20190213sX;
import X.C2122808Df;
import X.C21315718Nc;
import X.C21315818Nd;
import X.C21315918Ne;
import X.C21421518le;
import X.C235500oo;
import X.C3234017d;
import X.C337401Cn;
import X.C352701Ik;
import X.C356901Ka;
import X.C544320LGh;
import X.C784940Ujx;
import X.C819790Vz4;
import X.C833370Wfs;
import X.C833860Wgf;
import X.C964750b6U;
import X.C964760b6V;
import X.InterfaceC21315518Na;
import X.InterfaceC455590Hn0;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.AppLog;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.event.GuestModeChangeEvent;
import com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService;
import com.ss.android.ugc.aweme.compliance.business.api.monitor.ApiCallMonitor;
import com.ss.android.ugc.aweme.compliance.business.api.monitor.ApiCallMonitorImpl;
import com.ss.android.ugc.aweme.compliance.business.guestmode.GuestModeUtils;
import com.ss.android.ugc.aweme.compliance.business.guestmode.activity.BasicFuncMainActivity;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.manager.PrivacyDialogManager;
import com.ss.android.ugc.aweme.compliance.business.recommend.PersonalRecommendConfig;
import com.ss.android.ugc.aweme.compliance.business.recommend.RecommendSwitchManager;
import com.ss.android.ugc.aweme.compliance.business.recommend.SyncPrivacySettingTask;
import com.ss.android.ugc.aweme.compliance.business.setting.utils.ReadCalendarSetting;
import com.ss.android.ugc.aweme.compliance.business.setting.utils.ScenePermissionPreload;
import com.ss.android.ugc.aweme.compliance.business.statistics.GetDeviceIdQueryStatsMethod;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.ComplianceSetting;
import com.ss.android.ugc.aweme.experiment.LaunchABCallOpt;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService;
import com.ss.android.ugc.aweme.search.widget.service.DySearchWidgetServiceImpl;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class ComplianceBusinessServiceImpl implements IComplianceBusinessService {
    public static volatile ComplianceBusinessServiceImpl LIZIZ;
    public final ConcurrentHashMap<Integer, AudioManager.OnModeChangedListener> LIZ = new ConcurrentHashMap<>();

    public static ComplianceBusinessServiceImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ComplianceBusinessServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ComplianceBusinessServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final boolean isPersonalRecommendEntranceEnabled() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final InterfaceC455590Hn0 appListPermissionManager() {
        return C20190213sX.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final void exitGuestMode() {
        GuestModeUtils.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final String getCurrentJsbUrl() {
        return C21315818Nd.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final String getBasicServiceProtocol() {
        return C21421518le.LIZ("basic_service");
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final String getOpenSourceProtocol() {
        return C21421518le.LIZ("open_source");
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final String getPermissionList() {
        return C21421518le.LIZ("permission_list");
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final String getPersonalMessageList() {
        return C21421518le.LIZ("personal_message_list");
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final String getPrivacyPolicyBriefProtocol() {
        return C21421518le.LIZ("privacy_policy_brief");
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final String getPrivacyPolicyProtocol() {
        return C21421518le.LIZ("privacy_policy");
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final String getThirdPartyList() {
        return C21421518le.LIZ("third_party_list");
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final String getUserAgreementProtocol() {
        return C21421518le.LIZ("user_agreement");
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final void increaseCallImeiCount() {
        C1786620wU5.LIZ.LIZLLL(0);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final boolean isTimonInitOpt() {
        return C337401Cn.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final boolean openAppLogInBasicMode() {
        return C3234017d.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final void openGuestMode() throws JSONException {
        openGuestMode(null);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final LegoTask provideSyncPrivacySettingTask() {
        return new SyncPrivacySettingTask();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final String basicFuncMainActivityClassName() {
        String name = BasicFuncMainActivity.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final boolean enableEzPermissionForMain() {
        return SettingsManager.getInstance().getBooleanValue("bpea_permission_main", true);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final boolean enableMainLocationRequestHint() {
        return SettingsManager.getInstance().getBooleanValue("enable_main_permission_request_hint", true);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final Map<String, String> getForbiddenServices() {
        return C02HZ.LIZ().getForbiddenServiceList();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final boolean isReadCalendarForbidden() {
        Lazy lazy = ReadCalendarSetting.LIZ;
        return ((Boolean) ReadCalendarSetting.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final boolean isTeenNotLoginPersonalRecommendEntranceEnable() {
        return C21315718Nc.LIZ().getEnable();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final String selfInfoSettingTitle() {
        String strLIZIZ = C964760b6V.LIZ().LIZIZ();
        if (strLIZIZ == null) {
            return "";
        }
        return strLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final String teenNotLoginPersonalRecommendSettingTitle() {
        return C21315718Nc.LIZ().getTitle();
    }

    public static IComplianceBusinessService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IComplianceBusinessService.class, false);
        if (serviceFromMap != null) {
            return (IComplianceBusinessService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final C1270770j44 getScenePermissionPreloadSetting() {
        Lazy lazy = ScenePermissionPreload.LIZ;
        if (lazy.getValue() != null) {
            return (C1270770j44) lazy.getValue();
        }
        return (C1270770j44) Json.INSTANCE.fromJson("{\n    \"from_page\": [\n        \"scene_main\",\n        \"scene_publish\",\n        \"scene_shopping\",\n        \"Activity\",\n        \"Fragment\",\n        \".shopping\",\n        \"com.ss.android.ugc.aweme.container.common.fragment.NearbyContainerFragment\",\n        \"com.ss.android.ugc.aweme.main.MainActivity\",\n        \"DitoPoiDetailActivity\",\n        \"ProfileIndividualCollectionActivity\"\n    ],\n    \"current_scene_first\": [\n    ],\n    \"current_page_scene\": {\n    },\n    \"scene_main\": [\n        \"life_ugc_hot_rank\",\n        \"bdhm_pid=life_ugc_check_in_result_page&enter_from=poi_page\"\n    ],\n    \"scene_publish\": [\n        \"life_ugc_foot_print_surrounding\",\n        \"bdhm_pid=life_ugc_check_in_result_page&enter_from=ugc_footprint_activity\"\n    ],\n    \"scene_shopping\": [\n        \"life_nearby_partner\",\n        \"life_ugc_check_in\",\n        \"life_mc_lynx_discount_goods\",\n        \"is_from_nearby_icon\",\n        \"poi_lynx\",\n        \"poi_rlynx\",\n        \"groupon_lynx\",\n        \"fe_app_lynx\",\n        \"mono/lynx/wallet_index_douyin\",\n        \"lf-normal-gr\",\n        \"ls_comprehensive\",\n        \"city_groupon\",\n        \"https://aweme.snssdk.com/falcon/poi_mwa/life_mall\",\n        \"https://fxg.jinritemai.com/\",\n        \"magic/eco/\",\n        \"magic%2Feco%2F\",\n        \"https://lf-dy-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/poi/feedback/resource/feedback_mono/\",\n        \"life_mc_lynx\",\n        \"fangchan_xfl_community\"\n    ]\n}", C1270770j44.class);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final List<String> getSettingBlackList() {
        List<String> blackSetting;
        ComplianceManager.LIZJ.getClass();
        ComplianceSetting complianceSettingLIZ = C819790Vz4.LIZ();
        if (complianceSettingLIZ == null || (blackSetting = complianceSettingLIZ.getBlackSetting()) == null) {
            return new ArrayList();
        }
        return blackSetting;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final boolean isGuestMode() {
        if (C235500oo.LIZ()) {
            ComplianceManager complianceManager = ComplianceManager.LIZ;
            if (ComplianceManager.LJIIJJI()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final boolean isPersonalRecommendOn() {
        RecommendSwitchManager.LIZLLL.getClass();
        C18NV.LIZ().getClass();
        return RecommendSwitchManager.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final boolean isSelfInfoSettingEntranceTransfer() {
        Boolean boolLIZ = C964760b6V.LIZ().LIZ();
        if (boolLIZ != null) {
            return boolLIZ.booleanValue();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final boolean isTeenVoteProtector() {
        ComplianceManager.LIZJ.getClass();
        ComplianceSetting complianceSettingLIZ = C819790Vz4.LIZ();
        if (complianceSettingLIZ != null) {
            return complianceSettingLIZ.isTeenProtector();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final String personalRecommendSettingTitle() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        PersonalRecommendConfig personalRecommendConfig = C21315918Ne.LIZ;
        PersonalRecommendConfig personalRecommendConfig2 = (PersonalRecommendConfig) settingsManager.getValueSafely("need_recommend_params", PersonalRecommendConfig.class, personalRecommendConfig);
        if (personalRecommendConfig2 != null) {
            personalRecommendConfig = personalRecommendConfig2;
        }
        String title = personalRecommendConfig.getTitle();
        if (title == null) {
            return "";
        }
        return title;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final void restartAppForPreinstall() {
        Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = AppContextManager.INSTANCE.getApplicationContext();
        }
        Intent intent = new Intent(currentActivity, (Class<?>) BasicFuncMainActivity.class);
        intent.addFlags(268468224);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final boolean enableGuestModeEntry() {
        if (C235500oo.LIZ()) {
            try {
                if (SettingsManager.getInstance().getBooleanValue("enable_guest_entry", true)) {
                    return true;
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.gue1.set.gue28", "isena", "java/lang/Exception", ProfileManager.VERSION);
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final void restartApp() {
        String str;
        Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (isGuestMode()) {
            str = "//basic_func/main";
        } else {
            str = "//main";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("restartApp ");
        sb.append(str);
        CrashlyticsWrapper.log("ComplianceBusinessServiceImpl", StringBuilderCache.release(sb));
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(currentActivity, str);
        smartRouteBuildRoute.addFlags(268468224);
        smartRouteBuildRoute.open();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final String selfInfoSettingUrl() {
        String strC;
        C964750b6U c964750b6ULIZ = C964760b6V.LIZ();
        String strLIZJ = c964750b6ULIZ.LIZJ();
        if (strLIZJ == null || (strC = O.C(strLIZJ, "&personalized_recommendation_entrance_v2=", GsonProtectorUtils.toJson(C2122808Df.LIZ, c964750b6ULIZ), "&ad_recommendation_entrance=", C784940Ujx.LIZ().LIZLLL())) == null) {
            return "";
        }
        return strC;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final C833860Wgf getAppListCollectSetting() {
        C833860Wgf c833860Wgf;
        C833860Wgf c833860Wgf2 = C01IC.LIZ;
        if (c833860Wgf2 == null) {
            if (LaunchABCallOpt.LIZ()) {
                try {
                    c833860Wgf = (C833860Wgf) GsonProtectorUtils.fromJson(GsonUtil.getGson(), ((C356901Ka) LaunchABCallOpt.LIZ.getValue()).LIZJ, C833860Wgf.class);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.bu.set.ut.app88", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
                    c833860Wgf = (C833860Wgf) SettingsManager.getInstance().getValueSafely("timon_applist_control", C833860Wgf.class, C01IC.LIZ);
                }
            } else {
                c833860Wgf = (C833860Wgf) SettingsManager.getInstance().getValueSafely("timon_applist_control", C833860Wgf.class, C01IC.LIZ);
            }
            C01IC.LIZ = c833860Wgf;
            if (c833860Wgf == null) {
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                return new C833860Wgf(2, 1, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.tencent.mobileqq", "com.tencent.mm"}), 4, 3, CollectionsKt__CollectionsJVMKt.listOf("X"), CollectionsKt__CollectionsKt.emptyList(), "", -1);
            }
            return c833860Wgf;
        }
        return c833860Wgf2;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final C352701Ik getReadPhoneStateSetting() {
        C352701Ik c352701Ik;
        C352701Ik c352701Ik2 = C01ID.LIZ;
        if (c352701Ik2 == null) {
            if (LaunchABCallOpt.LIZ()) {
                try {
                    c352701Ik = (C352701Ik) GsonProtectorUtils.fromJson(GsonUtil.getGson(), ((C356901Ka) LaunchABCallOpt.LIZ.getValue()).LIZLLL, C352701Ik.class);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.bu.set.ut.rea39", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
                    c352701Ik = (C352701Ik) SettingsManager.getInstance().getValueSafely("timon_read_phone_state", C352701Ik.class, C01ID.LIZ);
                }
            } else {
                c352701Ik = (C352701Ik) SettingsManager.getInstance().getValueSafely("timon_read_phone_state", C352701Ik.class, C01ID.LIZ);
            }
            C01ID.LIZ = c352701Ik;
            if (c352701Ik == null) {
                return new C352701Ik(true, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101600, 101601, 101400, 101900, 102008, 101200, 102002, 104600, 101602, 100912, 102007, 102015, 102049, 102000, 102059, 102035, 102131, 102130, 102012, 102133, 102046, 102006, 102009, 102011, 102126, 102058, 102010}));
            }
            return c352701Ik;
        }
        return c352701Ik2;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final IJavaMethod provideGetGuestModeMethod(final IESJsBridge iESJsBridge) {
        return new IJavaMethod(iESJsBridge) { // from class: X.0Kvo
            public final IESJsBridge a;

            {
                this.a = iESJsBridge;
            }

            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
                String str;
                if (jsMsg == null) {
                    str = null;
                } else {
                    try {
                        str = jsMsg.callback_id;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.gue1.j.get67", "cal", "java/lang/Exception", ProfileManager.VERSION);
                        return;
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("guest_mode_enabled", ComplianceServiceProvider.businessService().isGuestMode());
                IESJsBridge iESJsBridge2 = this.a;
                if (iESJsBridge2 != null) {
                    iESJsBridge2.invokeJsCallback(str, jSONObject2);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final IJavaMethod provideSetGuestModeMethod(IESJsBridge iESJsBridge) {
        return new IJavaMethod() { // from class: X.0KwN
            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg jsMsg, JSONObject jSONObject) {
                if (jsMsg != null) {
                    try {
                        JSONObject jSONObject2 = jsMsg.params;
                        if (jSONObject2 != null && jSONObject2.optBoolean("guest_mode_enabled")) {
                            ComplianceServiceProvider.businessService().openGuestMode();
                            return;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.gue1.j.set32", "cal", "java/lang/Exception", ProfileManager.VERSION);
                        return;
                    }
                }
                ComplianceServiceProvider.businessService().exitGuestMode();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final void setIgnoreActivityOrFragment(Set<String> ignoreActivityOrFragment) {
        Intrinsics.checkNotNullParameter(ignoreActivityOrFragment, "ignoreActivityOrFragment");
        C21315818Nd.LIZJ = ignoreActivityOrFragment;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final void setInterestedJSBs(Set<String> jsbs) {
        Intrinsics.checkNotNullParameter(jsbs, "jsbs");
        C21315818Nd.LIZ = jsbs;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final C0L19 createRequestPermissionPopup(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new C833370Wfs(activity);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final void showExitGuestModeDialog(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        GuestModeUtils.LIZJ(context);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final void addPersonalRecommendStatusListener(C18NZ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        RecommendSwitchManager.LIZLLL.getClass();
        RecommendSwitchManager recommendSwitchManagerLIZ = C18NV.LIZ();
        recommendSwitchManagerLIZ.getClass();
        recommendSwitchManagerLIZ.LIZIZ.addIfAbsent(listener);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final void addTeenPersonalRecommendStatusListener(InterfaceC21315518Na listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        RecommendSwitchManager.LIZLLL.getClass();
        RecommendSwitchManager recommendSwitchManagerLIZ = C18NV.LIZ();
        recommendSwitchManagerLIZ.getClass();
        recommendSwitchManagerLIZ.LIZJ.addIfAbsent(listener);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final List<String> getSettingWhiteList(int i) throws Resources.NotFoundException {
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        String[] stringArray = AppContextManager.INSTANCE.getApplicationContext().getResources().getStringArray(i);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return ArraysKt___ArraysKt.toList(stringArray);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final boolean isNeedHookService(String serviceName) {
        List<String> whiteList;
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        if (!isForbiddenKeepAlive(3) || (whiteList = C02HZ.LIZ().getWhiteList()) == null || whiteList.contains(serviceName)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final void openTeenNotLoginPersonalRecommendSettingUrl(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String url = C21315718Nc.LIZ().getUrl();
        BulletSdk bulletSdk = BulletSdk.INSTANCE;
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        bulletSdk.open(activity, uri, null, "default_bid");
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final void removePersonalRecommendStatusListener(C18NZ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        RecommendSwitchManager.LIZLLL.getClass();
        RecommendSwitchManager recommendSwitchManagerLIZ = C18NV.LIZ();
        recommendSwitchManagerLIZ.getClass();
        recommendSwitchManagerLIZ.LIZIZ.remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final void removeTeenPersonalRecommendStatusListener(InterfaceC21315518Na listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        RecommendSwitchManager.LIZLLL.getClass();
        RecommendSwitchManager recommendSwitchManagerLIZ = C18NV.LIZ();
        recommendSwitchManagerLIZ.getClass();
        recommendSwitchManagerLIZ.LIZJ.remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final void checkTeenPersonalRecommendStatus(boolean z) {
        RecommendSwitchManager.LIZLLL.getClass();
        RecommendSwitchManager recommendSwitchManagerLIZ = C18NV.LIZ();
        recommendSwitchManagerLIZ.getClass();
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            if (z) {
                recommendSwitchManagerLIZ.LJ(false);
            } else {
                recommendSwitchManagerLIZ.LIZLLL(false);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final void forbiddenKeepAlive(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isForbiddenKeepAlive(0)) {
            Class receiver = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.xiaomi.push.service.receivers.PingReceiver");
            Intrinsics.checkNotNull(receiver);
            Intrinsics.checkNotNullParameter(receiver, "receiver");
            ComponentName componentName = new ComponentName(context, (Class<?>) receiver);
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            try {
                packageManager.setComponentEnabledSetting(componentName, 2, 1);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.kee.ComponentUtils", "setComponentStatus", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final void openPersonalRecommendSettingPage(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        SettingsManager settingsManager = SettingsManager.getInstance();
        PersonalRecommendConfig personalRecommendConfig = C21315918Ne.LIZ;
        PersonalRecommendConfig personalRecommendConfig2 = (PersonalRecommendConfig) settingsManager.getValueSafely("need_recommend_params", PersonalRecommendConfig.class, personalRecommendConfig);
        if (personalRecommendConfig2 != null) {
            personalRecommendConfig = personalRecommendConfig2;
        }
        SmartRouter.buildRoute(activity, Uri.parse(personalRecommendConfig.getUrl()).buildUpon().appendQueryParameter("enter_from", "general_setting").build().toString()).open();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final boolean isForbiddenKeepAlive(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                return C02HZ.LIZ().isForbidden();
                            }
                            return C02HZ.LIZ().isForbidden();
                        }
                        return C02HZ.LIZ().isInitAntiSurvivalSDK();
                    }
                    return C02HZ.LIZ().isForbiddenStickyService();
                }
                return C02HZ.LIZ().isForbiddenAccount();
            }
            return C02HZ.LIZ().isForbiddenTTWebview();
        }
        return C02HZ.LIZ().isForbiddenPush();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final void registerJSBridge(DMTJsBridge bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        final IESJsBridge iesJsBridge = bridge.getIesJsBridge();
        bridge.registerJavaMethod("setNeedPersonalRecommendStatus", new BaseCommonJavaMethod(iesJsBridge) { // from class: X.18NR
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                int iOptInt = 1;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("value", 1);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.rec2.set50", "h", "java/lang/Exception", ProfileManager.VERSION);
                        if (iReturn != null) {
                            iReturn.onFailed(-1, e.getMessage());
                            return;
                        }
                        return;
                    }
                }
                CrashlyticsWrapper.log(3, "setNeedPersonalRecommendStatus", "value = " + iOptInt);
                if (iOptInt == 0) {
                    RecommendSwitchManager.LIZLLL.getClass();
                    C18NV.LIZ().LIZLLL(false);
                } else {
                    RecommendSwitchManager.LIZLLL.getClass();
                    C18NV.LIZ().LJ(false);
                }
                if (iReturn != null) {
                    iReturn.onSuccess(Integer.valueOf(iOptInt));
                }
            }
        });
        final IESJsBridge iesJsBridge2 = bridge.getIesJsBridge();
        bridge.registerJavaMethod("getNeedPersonalRecommendStatus", new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.18NS
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                try {
                    RecommendSwitchManager.LIZLLL.getClass();
                    C18NV.LIZ().getClass();
                    boolean zLIZ = RecommendSwitchManager.LIZ();
                    CrashlyticsWrapper.log(3, "setNeedPersonalRecommendStatus", "value = " + zLIZ);
                    if (iReturn != null) {
                        iReturn.onSuccess(Integer.valueOf(zLIZ ? 1 : 0));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.rec2.get66", "h", "java/lang/Exception", ProfileManager.VERSION);
                    if (iReturn != null) {
                        iReturn.onFailed(-1, e.getMessage());
                    }
                }
            }
        });
        bridge.registerJavaMethod("getDeviceIdQueryStats", new GetDeviceIdQueryStatsMethod(bridge.getIesJsBridge()));
        final IESJsBridge iesJsBridge3 = bridge.getIesJsBridge();
        bridge.registerJavaMethod("getPersonalRecommendCloseShowDialogV2", new BaseCommonJavaMethod(iesJsBridge3) { // from class: X.0Kee
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("enable", 0);
                    if (iReturn != null) {
                        iReturn.onSuccess(jSONObject2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.rec2.get104", "h", "java/lang/Exception", ProfileManager.VERSION);
                    if (iReturn != null) {
                        iReturn.onFailed(-1, e.getMessage());
                    }
                }
            }
        });
        final IESJsBridge iesJsBridge4 = bridge.getIesJsBridge();
        bridge.registerJavaMethod("getPersonalRecommendSwitchShowSubtitle", new BaseCommonJavaMethod(iesJsBridge4) { // from class: X.0Keg
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("enable", 0);
                    if (iReturn != null) {
                        iReturn.onSuccess(jSONObject2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.rec2.get63", "h", "java/lang/Exception", ProfileManager.VERSION);
                    if (iReturn != null) {
                        iReturn.onFailed(-1, e.getMessage());
                    }
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final void openGuestMode(String str) throws JSONException {
        GuestModeUtils.LIZIZ(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.business.guestmode.GuestModeUtils$openGuestMode$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        }, true);
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            DmtToast.makeNegativeToast(ApplicationHolder.getApplication(), ApplicationHolder.getApplication().getString(R.string.__res_0x7f111de5)).show();
        } else {
            boolean zLIZ = C3234017d.LIZ();
            if (AccountProxyService.userService().isLogin()) {
                if (!NetworkStateManager.getInstance().LIZ()) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "GuestModeUtils_openGuestModeInternal_handler");
                    transmitHandler.post(new Runnable() { // from class: X.08N9
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            DmtToast.makeNegativeToast(ApplicationHolder.getApplication(), ApplicationHolder.getApplication().getString(R.string.__res_0x7f118c28)).show();
                        }
                    });
                } else {
                    ComplianceManager complianceManager = ComplianceManager.LIZ;
                    ComplianceManager.LJIILL(true);
                    ComplianceManager.LJIILLIIL(str);
                    PrivacyDialogManager.LIZ.LIZ();
                    SecApiImpl.LIZ().setCollectMode(true, ComplianceServiceProvider.teenModeService().isTeenModeON(), true);
                    EventBusWrapper.postSticky(new GuestModeChangeEvent(true));
                    AppLog.setTouristMode(true);
                    AppLog.setEnableEventInTouristMode(zLIZ);
                    AccountProxyService.userService().logoutBackgroundUsersAndLogout("open_guest_mode");
                }
            } else {
                ComplianceManager complianceManager2 = ComplianceManager.LIZ;
                ComplianceManager.LJIILL(true);
                ComplianceManager.LJIILLIIL(str);
                PrivacyDialogManager.LIZ.LIZ();
                SecApiImpl.LIZ().setCollectMode(true, ComplianceServiceProvider.teenModeService().isTeenModeON(), true);
                EventBusWrapper.postSticky(new GuestModeChangeEvent(true));
                AppLog.setTouristMode(true);
                AppLog.setEnableEventInTouristMode(zLIZ);
                HomepageCommonService.LJII().openGuestMode();
                if (AppContextManager.INSTANCE.isPreinstall() && Intrinsics.areEqual(str, "enter_from_preinstall_privacy_dialog")) {
                    ComplianceServiceProvider.businessService().restartAppForPreinstall();
                } else {
                    ComplianceServiceProvider.businessService().restartApp();
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", 1);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("basic_mode_status", jSONObject, "com.ss.android.ugc.aweme.compliance.business.guestmode.GuestModeUtils", "com.ss.android.ugc.aweme.compliance.business.guestmode.GuestModeUtils", "report", "(Z)V", "0");
        }
        ISearchWidgetService iSearchWidgetServiceLIZ = DySearchWidgetServiceImpl.LIZ();
        if (iSearchWidgetServiceLIZ != null) {
            Bundle bundle = new Bundle();
            bundle.putString("refresh_type", "type_task_base_mode");
            iSearchWidgetServiceLIZ.refreshSearchWidgets(bundle);
        }
    }

    /* JADX WARN: Type inference failed for: r0v54, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final void reportApiEvent(Map<String, Object> event) {
        Intrinsics.checkNotNullParameter(event, "event");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            try {
                ApiCallMonitorImpl value = ApiCallMonitor.LIZ.getValue();
                value.getClass();
                try {
                    C025V c025vLIZ = ApiCallMonitor.LIZ(event);
                    if (c025vLIZ != null) {
                        value.consume(c025vLIZ);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.bu.api.mon.api33", "rapie", "java/lang/Throwable", ProfileManager.VERSION);
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com6.bu.com327", "rapie", "java/lang/Throwable", ProfileManager.VERSION);
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        C544320LGh.LIZ.onApiCalledEvent(event);
        Object obj = event.get("apiId");
        if (!Intrinsics.areEqual(obj, (Object) 9000001) && !Intrinsics.areEqual(obj, (Object) 9000002)) {
            if (Intrinsics.areEqual(obj, (Object) 101700)) {
                C1786620wU5.LIZ.LIZLLL(2);
                return;
            }
            if (Intrinsics.areEqual(obj, (Object) 101602)) {
                C1786620wU5.LIZ.LIZLLL(4);
                return;
            }
            if (Intrinsics.areEqual(obj, (Object) 101500)) {
                C1786620wU5.LIZ.LIZLLL(3);
                return;
            }
            if (!Intrinsics.areEqual(obj, (Object) 102002) && !Intrinsics.areEqual(obj, (Object) 101200)) {
                String string = null;
                if (!Intrinsics.areEqual(obj, (Object) 102003) && !Intrinsics.areEqual(obj, (Object) 102004)) {
                    if (Intrinsics.areEqual(obj, (Object) 240004)) {
                        Object obj2 = event.get("cpAuthority");
                        if (obj2 != null) {
                            string = obj2.toString();
                        }
                        if (!StringsKt__StringsJVMKt.equals(string, "com.android.contacts", false)) {
                            return;
                        }
                        C1786620wU5.LIZ.LIZLLL(7);
                        return;
                    }
                    if (!Intrinsics.areEqual(obj, (Object) 101900)) {
                        return;
                    }
                    C1786620wU5.LIZ.LIZLLL(8);
                    return;
                }
                Object obj3 = event.get("settingsKey");
                if (obj3 != null) {
                    string = obj3.toString();
                }
                if (!StringsKt__StringsJVMKt.equals(string, "android_id", false)) {
                    return;
                }
                C1786620wU5.LIZ.LIZLLL(6);
                return;
            }
            C1786620wU5.LIZ.LIZLLL(5);
            return;
        }
        C1786620wU5.LIZ.LIZLLL(1);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final void postBasicFuncToPrivacySetting(boolean z, IBDNetworkTagContextProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        GuestModeUtils.LIZIZ(provider, z);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final Observable<Boolean> changePersonalRecommendStatusObservable(boolean z, IBDNetworkTagContextProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        RecommendSwitchManager.LIZLLL.getClass();
        return C18NV.LIZ().LJFF(provider, z);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final void addAudioModeChangedListener(AudioManager manager, final C18BI listener) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (Build.VERSION.SDK_INT >= 31) {
            AudioManager.OnModeChangedListener onModeChangedListener = new AudioManager.OnModeChangedListener() { // from class: X.18BJ
                @Override // android.media.AudioManager.OnModeChangedListener
                public final void onModeChanged(int i) {
                    listener.onModeChanged(i);
                }
            };
            manager.addOnModeChangedListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(), onModeChangedListener);
            this.LIZ.put(Integer.valueOf(listener.hashCode()), onModeChangedListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final void removeOnModeChangedListener(AudioManager manager, C18BI listener) {
        AudioManager.OnModeChangedListener onModeChangedListenerRemove;
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (Build.VERSION.SDK_INT >= 31 && (onModeChangedListenerRemove = this.LIZ.remove(Integer.valueOf(listener.hashCode()))) != null) {
            manager.removeOnModeChangedListener(onModeChangedListenerRemove);
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService
    public final void setCurrentJsbUrl(String str, String str2, String str3) {
        if (!CollectionsKt___CollectionsKt.contains(C21315818Nd.LIZJ, str3)) {
            if (str == null || C21315818Nd.LIZ.contains(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(" : ");
                sb.append(str2);
                ALog.d("IDLXBridgeMethod", StringBuilderCache.release(sb));
                C21315818Nd.LIZIZ = str2;
            }
        }
    }
}
