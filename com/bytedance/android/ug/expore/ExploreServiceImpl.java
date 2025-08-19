package com.bytedance.android.ug.expore;

import X.AbstractC1113390eyE;
import X.C0HZA;
import X.C446260HVd;
import X.C457200Hpb;
import X.C460910Hva;
import X.C461730Hwu;
import X.C463140HzB;
import X.C463150HzC;
import X.C463200HzH;
import X.C463340HzV;
import X.C463690I0e;
import X.C464620I3t;
import X.InterfaceC19956812vz;
import Y.ACallableS397S0100000_10;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.UserEngagementManager;
import com.bytedance.android.ug.expore.exp.UGLaunchGuessExperiment;
import com.bytedance.android.ug.expore.suggestion.oppo.card.BaseCardStrategy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.ttsetting.TTSettingDataManager;
import com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.service.SysSuggestionService;
import com.bytedance.user.engagement.service.model.ServiceCard;
import com.example.ug.explore.api.IExploreService;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.example.ug.explore.api.widget.utils.AppWidgetMappingsUtil;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.oplus.pantanal.seedling.util.SeedlingTool;
import com.ss.android.agilelogger.ALog;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.xiaoyi.HwSDKInitRegister;
import com.ss.android.ugc.aweme.xiaoyi.HwSDKInitRegisterImpl;
import com.ss.android.ugc.awemepushapi.RedBadgeScene;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class ExploreServiceImpl implements IExploreService {
    public static volatile ExploreServiceImpl LIZJ;
    public Intent LIZ;
    public final C460910Hva LIZIZ = new C460910Hva();

    public static ExploreServiceImpl LJIIJJI() {
        if (LIZJ == null) {
            synchronized (ExploreServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new ExploreServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.example.ug.explore.api.IExploreService
    public final void LIZIZ() {
        SeedlingTool.setInitSdkOnCreate(C457200Hpb.LIZ());
    }

    @Override // com.example.ug.explore.api.IExploreService
    public final void LJII() {
        int i = UserEngagementManager.LIZ;
        TTSettingDataManager.INSTANCE.registerTTSettingDataJSONObjectCallback(new TTSettingJSONObjectCallback() { // from class: X.0HzQ
            @Override // com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback
            public final void onFailed(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback
            public final void onSuccess(JSONObject jSONObject) {
                if (jSONObject != null) {
                    C463200HzH.LJ(AppContextManager.INSTANCE.getApplicationContext(), jSONObject);
                }
            }
        });
    }

    public static IExploreService LJIIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IExploreService.class, false);
        if (serviceFromMap != null) {
            return (IExploreService) serviceFromMap;
        }
        return LJIIJJI();
    }

    @Override // com.example.ug.explore.api.IExploreService
    public final void LJFF() {
        Intent intent = this.LIZ;
        if (intent != null) {
            int i = UserEngagementManager.LIZ;
            DeviceidManager deviceidManager = DeviceidManager.INSTANCE;
            String strTryGetDeviceId = deviceidManager.tryGetDeviceId();
            String str = "";
            if (strTryGetDeviceId == null) {
                strTryGetDeviceId = "";
            }
            String strTryGetClientId = deviceidManager.tryGetClientId();
            if (strTryGetClientId == null) {
                strTryGetClientId = "";
            }
            String strTryGetInstallId = deviceidManager.tryGetInstallId();
            if (strTryGetInstallId != null) {
                str = strTryGetInstallId;
            }
            C463200HzH.LIZJ().injectIconStartIntent(intent, new C463140HzB(strTryGetDeviceId, strTryGetClientId, str), false);
        }
    }

    @Override // com.example.ug.explore.api.IExploreService
    public final void LJIIIIZZ() {
        final C461730Hwu c461730HwuLIZ = UGLaunchGuessExperiment.LIZ();
        if (c461730HwuLIZ != null && c461730HwuLIZ.LIZ()) {
            CrashlyticsWrapper.log(4, "ExploreServiceImpl", "startLaunchGuessAction() called");
            InterfaceC19956812vz interfaceC19956812vz = new InterfaceC19956812vz() { // from class: X.0Hwt
                @Override // X.InterfaceC19956812vz
                public final void LJIIZILJ(SmartOutputData smartOutputData) {
                    Object extData;
                    List listEmptyList;
                    List predictScoreList;
                    long jLongValue;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("startLaunchGuessAction, onResultChanged() called with: data = ");
                    sb.append(smartOutputData);
                    CrashlyticsWrapper.log(4, "ExploreServiceImpl", StringBuilderCache.release(sb));
                    Object extData2 = null;
                    if (smartOutputData != null) {
                        extData = smartOutputData.getExtData("app_start_predict_list");
                    } else {
                        extData = null;
                    }
                    if (!(extData instanceof List) || (listEmptyList = (List) extData) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (smartOutputData != null) {
                        extData2 = smartOutputData.getExtData("score");
                    }
                    if (!(extData2 instanceof List) || (predictScoreList = (List) extData2) == null) {
                        predictScoreList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (!listEmptyList.isEmpty()) {
                        C460910Hva c460910Hva = this.a.LIZIZ;
                        C461730Hwu launchGuessConfig = c461730HwuLIZ;
                        c460910Hva.getClass();
                        Intrinsics.checkNotNullParameter(launchGuessConfig, "launchGuessConfig");
                        Intrinsics.checkNotNullParameter(predictScoreList, "predictScoreList");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("execLaunchGuessAction() called with: launchGuessConfig = ");
                        sb2.append(launchGuessConfig);
                        sb2.append(", predictList = ");
                        sb2.append(listEmptyList);
                        CrashlyticsWrapper.log(4, "LaunchGuessHandler", StringBuilderCache.release(sb2));
                        if (launchGuessConfig.LIZ() && !listEmptyList.isEmpty()) {
                            if (launchGuessConfig.LIZLLL()) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("getNextLaunchTimestampByMaxScore() called with: predictList = ");
                                sb3.append(listEmptyList);
                                sb3.append(", predictScoreList = ");
                                sb3.append(predictScoreList);
                                CrashlyticsWrapper.log(4, "LaunchGuessHandler", StringBuilderCache.release(sb3));
                                jLongValue = ((Number) listEmptyList.get(0)).longValue();
                                if (!predictScoreList.isEmpty()) {
                                    float fFloatValue = ((Number) predictScoreList.get(0)).floatValue();
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    int size = predictScoreList.size();
                                    for (int i = 0; i < size; i++) {
                                        if (((Number) predictScoreList.get(i)).floatValue() > fFloatValue && i < listEmptyList.size() && ((Number) listEmptyList.get(i)).longValue() > jCurrentTimeMillis) {
                                            fFloatValue = ((Number) predictScoreList.get(i)).floatValue();
                                            jLongValue = ((Number) listEmptyList.get(i)).longValue();
                                        }
                                    }
                                }
                            } else {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("getNextLaunchTimestampFrom0Idx() called with: predictList = ");
                                sb4.append(listEmptyList);
                                CrashlyticsWrapper.log(4, "LaunchGuessHandler", StringBuilderCache.release(sb4));
                                jLongValue = ((Number) listEmptyList.get(0)).longValue();
                            }
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            if (jLongValue <= PageSessionHandleDelay.DEFAULT + jCurrentTimeMillis2) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("execLaunchGuessAction() return with: predict = ");
                                sb5.append(jLongValue);
                                sb5.append(", currentTimeStamp = ");
                                sb5.append(jCurrentTimeMillis2);
                                CrashlyticsWrapper.log(4, "LaunchGuessHandler", StringBuilderCache.release(sb5));
                                return;
                            }
                            long jLIZJ = jLongValue - launchGuessConfig.LIZJ();
                            if (jLIZJ <= jCurrentTimeMillis2) {
                                jLIZJ = jCurrentTimeMillis2 + ((jLongValue - jCurrentTimeMillis2) / 2);
                            }
                            C446830HXi.LIZIZ(ApplicationHolder.getApplication(), jLIZJ, C460910Hva.LIZ);
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("execLaunchGuessAction, next launch time in ");
                            sb6.append((jLIZJ - jCurrentTimeMillis2) / 1000);
                            sb6.append(" seconds");
                            CrashlyticsWrapper.log(4, "LaunchGuessHandler", StringBuilderCache.release(sb6));
                        }
                    }
                }
            };
            SmartService service = SmartServiceManager.Companion.instance().getService("smart_app_start_predict");
            if (service != null && service.enable()) {
                service.LIZIZ(interfaceC19956812vz);
            }
        }
    }

    @Override // com.example.ug.explore.api.IExploreService
    public final void LJI() {
        if (ToolUtils.LJJIIZ(ApplicationHolder.getApplication())) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.exp1.UserEngagementOptimSettings", "isena", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (SettingsManager.getInstance().getBooleanValue("user_engagement_optim", true)) {
                Task.callInBackground(new ACallableS397S0100000_10(this, 10));
                return;
            }
        }
        CrashlyticsWrapper.log("OppoSeedlingCard", "init configuration");
        int i = UserEngagementManager.LIZ;
        C463200HzH.LIZ.LIZIZ().setServiceCardConfiguration(new C463340HzV());
    }

    @Override // com.example.ug.explore.api.IExploreService
    public final void LIZJ() {
        HwSDKInitRegister hwSDKInitRegisterLIZIZ;
        C463690I0e c463690I0e = C463690I0e.LIZ;
        int i = UserEngagementManager.LIZ;
        boolean zIsSysSuggestionEnable = C463200HzH.LIZ.LIZIZ().isSysSuggestionEnable(SysSuggestionService.SuggestionType.OPPO_SYS);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switch status = ");
        sb.append(zIsSysSuggestionEnable);
        C463150HzC.LIZ(4, "OppoSeedlingCard", StringBuilderCache.release(sb));
        if (zIsSysSuggestionEnable || ABManager.getInstance().getIntValue(true, "oppo_seedling_card_enable", 31744, 1) == 2) {
            ComplianceServiceProvider.teenModeService().addTeenModeStatusListener(new TeenModeStatusListener() { // from class: X.0HzW
                @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
                public final void onReceiveServerStatus(boolean z) {
                }

                @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
                public final void onTeenModeStatusChange(boolean z) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("status", z ? 1 : 0);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("report teenMode change, cur status is ");
                        sb2.append(z ? 1 : 0);
                        C463150HzC.LIZ(4, "OppoSeedlingCard", StringBuilderCache.release(sb2));
                        int i2 = UserEngagementManager.LIZ;
                        C463200HzH.LIZ.LIZIZ().sendEvent(new C404620Fmz(16106, "TEEN_MODE_STATUS", jSONObject, 8));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.sug.opp.see3", "utee2mod1sta", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("updateTeemModeStatus: ");
                        sb3.append(e.getMessage());
                        ALog.e("OppoSeedlingCard", StringBuilderCache.release(sb3));
                    }
                }
            }, true);
            EventBusWrapper.register(c463690I0e);
            boolean zIsTeenModeOn = TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn();
            boolean zIsGuestMode = ComplianceServiceProvider.businessService().isGuestMode();
            boolean zIsLogin = AccountProxyService.userService().isLogin();
            boolean zIsUserAgreePrivacyPolicy = PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy();
            if (!zIsTeenModeOn && !zIsGuestMode && zIsLogin && zIsUserAgreePrivacyPolicy) {
                C463150HzC.LIZ(4, "OppoSeedlingCard", "try preload data for dailyRecommend");
                BaseCardStrategy baseCardStrategyLIZIZ = C463690I0e.LIZIZ(new ServiceCard("536875654", null, null, null, null, "preload"));
                if (baseCardStrategyLIZIZ != null) {
                    baseCardStrategyLIZIZ.LJ();
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("isTeenMode: ");
                sb2.append(zIsTeenModeOn);
                sb2.append(", isGuestMode: ");
                sb2.append(zIsGuestMode);
                sb2.append(", isUserLogin: ");
                sb2.append(zIsLogin);
                C463150HzC.LIZ(4, "OppoSeedlingCard", StringBuilderCache.release(sb2));
            }
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(HwSDKInitRegister.class, false);
        if (serviceFromMap != null) {
            hwSDKInitRegisterLIZIZ = (HwSDKInitRegister) serviceFromMap;
        } else {
            hwSDKInitRegisterLIZIZ = HwSDKInitRegisterImpl.LIZIZ();
        }
        hwSDKInitRegisterLIZIZ.LIZ(AFLambdaS306S0000000_10.get$arr$(27));
    }

    @Override // com.example.ug.explore.api.IExploreService
    public final void LIZLLL(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.LIZ = intent;
    }

    @Override // com.example.ug.explore.api.IExploreService
    public final boolean LIZ(long j) {
        C461730Hwu c461730HwuLIZ = UGLaunchGuessExperiment.LIZ();
        if (c461730HwuLIZ != null) {
            if (c461730HwuLIZ.LIZIZ().LIZIZ()) {
                if (C446260HVd.LIZJ().LJII()) {
                    if (C446260HVd.LIZJ().g) {
                        CrashlyticsWrapper.log(4, "ExploreServiceImpl", "[allowInterceptTerminate]return false because hasLaunchDisableInterceptComponent is true");
                        return false;
                    }
                    if (DateUtils.LJI(j, System.currentTimeMillis())) {
                        CrashlyticsWrapper.log(4, "ExploreServiceImpl", "[allowInterceptTerminate]return false because terminate event time is today");
                        return false;
                    }
                    CrashlyticsWrapper.log(4, "ExploreServiceImpl", "[allowInterceptTerminate]return true");
                    return true;
                }
                CrashlyticsWrapper.log(4, "ExploreServiceImpl", "[allowInterceptTerminate]return true because process is not start by pre_launch");
                return true;
            }
            CrashlyticsWrapper.log(4, "ExploreServiceImpl", "[allowInterceptTerminate]return true because fakeDauFixConfig#enable is false");
            return true;
        }
        CrashlyticsWrapper.log(4, "ExploreServiceImpl", "[allowInterceptTerminate]return true because ugLaunchGuessConfig is null");
        return true;
    }

    @Override // com.example.ug.explore.api.IExploreService
    public final void LJIIIZ(String redBadgeScene) {
        String str;
        AbstractC1113390eyE abstractC1113390eyE;
        Intrinsics.checkNotNullParameter(redBadgeScene, "redBadgeScene");
        AppWidgetKey[] appWidgetKeyArrValues = AppWidgetKey.values();
        if (Intrinsics.areEqual(redBadgeScene, RedBadgeScene.SCENE_SWITCH_TO_BACKGROUND.getScene())) {
            str = "onAppBackground";
        } else if (Intrinsics.areEqual(redBadgeScene, RedBadgeScene.SCENE_SWITCH_TO_FOREGROUND.getScene())) {
            str = "onAppForeground";
        } else {
            str = "onAppLaunch";
        }
        for (AppWidgetKey appWidgetKey : appWidgetKeyArrValues) {
            Application application = ApplicationHolder.getApplication();
            AppWidgetUtils.LIZ.getClass();
            AppWidgetUtils.LIZLLL().getClass();
            BaseAppWidgetAction baseAppWidgetActionLIZ = AppWidgetMappingsUtil.LIZ(appWidgetKey);
            if ((baseAppWidgetActionLIZ instanceof AbstractC1113390eyE) && (abstractC1113390eyE = (AbstractC1113390eyE) baseAppWidgetActionLIZ) != null) {
                abstractC1113390eyE.f = true;
                Intrinsics.checkNotNull(application);
                Bundle bundle = new Bundle();
                bundle.putString("data_from", str);
                C464620I3t.LIZJ(application, bundle, appWidgetKey);
            }
        }
    }

    @Override // com.example.ug.explore.api.IExploreService
    public final void LJ(Intent intent, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(intent, "intent");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ExploreServiceImpl$onDeeplinkOpen$1(uri, intent, null), 2, null);
    }

    @Override // com.example.ug.explore.api.IExploreService
    public final void onProviderCall(String method, Uri uri, String str) {
        String authority;
        String strRelease;
        Intrinsics.checkNotNullParameter(method, "method");
        C446260HVd c446260HVdLIZJ = C446260HVd.LIZJ();
        if (!c446260HVdLIZJ.b && !c446260HVdLIZJ.a) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onProviderCall:  ");
        sb.append(method);
        sb.append(" uri:");
        sb.append(uri);
        sb.append(" className:");
        sb.append(str);
        sb.append(" startProcessComponentName：");
        sb.append(c446260HVdLIZJ.e);
        C0HZA.LIZIZ("FakeDauFixHelper", StringBuilderCache.release(sb));
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[r1.length - 1];
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("lastStack:");
        sb2.append(stackTraceElement.getClassName());
        sb2.append(" ");
        sb2.append(stackTraceElement.getMethodName());
        C0HZA.LIZIZ("FakeDauFixHelper", StringBuilderCache.release(sb2));
        if (!TextUtils.equals(stackTraceElement.getClassName(), "android.os.Binder") || !TextUtils.equals(stackTraceElement.getMethodName(), "execTransact")) {
            return;
        }
        if (uri == null) {
            if (TextUtils.isEmpty(str)) {
                C0HZA.LJIIIZ("FakeDauFixHelper", "invalid provider call because uri and class name is null");
                return;
            }
            authority = "null";
        } else {
            authority = uri.getAuthority();
        }
        if (TextUtils.isEmpty(str)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(authority);
            sb3.append("/null");
            strRelease = StringBuilderCache.release(sb3);
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(authority);
            sb4.append("/");
            sb4.append(str);
            strRelease = StringBuilderCache.release(sb4);
        }
        c446260HVdLIZJ.LJ(4, strRelease);
    }
}
