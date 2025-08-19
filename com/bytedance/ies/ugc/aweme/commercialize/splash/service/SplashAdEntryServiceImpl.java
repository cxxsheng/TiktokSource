package com.bytedance.ies.ugc.aweme.commercialize.splash.service;

import X.C017D;
import X.C03HC;
import X.C1007470cDO;
import X.C1270060j2v;
import X.C1279030jHO;
import X.C1544500qBZ;
import X.C1565020qif;
import X.C1570200qr1;
import X.C1572920qvP;
import X.C1572940qvR;
import X.C18MI;
import X.C18NE;
import X.C18TJ;
import X.C18U5;
import X.C18UD;
import X.C18UT;
import X.C18VN;
import X.C18W1;
import X.C18WQ;
import X.C18WR;
import X.C18WS;
import X.C18WZ;
import X.C18YD;
import X.C21288218Cn;
import X.C21334318Ug;
import X.C21344018Xz;
import X.C777590UVm;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdBlockBrandExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdHotStartActivityCreateAB;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashSmartStartUpAb;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashSmartStartUpModel;
import com.bytedance.ies.ugc.aweme.commercialize.splash.constant.TopViewSlideType;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.InnerService;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.SplashAdAsyncTask;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.SplashSDKManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.pitaya.SplashSmartHelper;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdDowngradeController;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdRealtimeHelper;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import com.ss.android.ugc.aweme.routemonitorapi.LaunchMode;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class SplashAdEntryServiceImpl implements ISplashAdEntryService {
    public static volatile SplashAdEntryServiceImpl LIZJ;
    public boolean LIZ;
    public boolean LIZIZ;

    public static SplashAdEntryServiceImpl LIZJ() {
        if (LIZJ == null) {
            synchronized (SplashAdEntryServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new SplashAdEntryServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdEntryService
    public final boolean LJIIL() {
        return SplashAdInterceptorManager.LJIIIZ(false);
    }

    public SplashAdEntryServiceImpl() {
        InnerService.LIZIZ.LIZ();
        this.LIZIZ = true;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdEntryService
    public final SplashAdAsyncTask LJIILJJIL() {
        if (SplashAdRealtimeHelper.LIZIZ(false)) {
            return new SplashAdAsyncTask();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
    public static void LIZLLL() {
        SplashAdServices.getSplashAdService().LJJIJ().onNext(TopViewSlideType.NO_RESULT);
        Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
        C03HC.LIZ().LJ.setValue(new C1270060j2v(false));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdEntryService
    public final void LJIILLIIL() {
        InnerService.LIZIZ.LIZ().getClass();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdEntryService
    public final void onAppEnterBackground() {
        SplashAdServices.getSplashServiceV2().onAppEnterBackground();
        SplashAdServices.getSplashAdService().LJJIJ().onNext(TopViewSlideType.DEFAULT);
        Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
        C03HC.LIZ().LJ.setValue(new C1270060j2v(false));
        this.LIZ = true;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdEntryService
    public final void LIZ() {
        Lazy lazy = SplashSmartHelper.LIZ;
        if (C017D.LIZ()) {
            AdALogHelper.LIZIZ("SplashSmartHelper", "注册搜索追投");
            PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).registerApplogRunEventCallback("ad_splash_request", new PTYTaskResultCallback() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.pitaya.SplashSmartHelper$register$1
                @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                    JSONObject params;
                    JSONObject jSONObjectOptJSONObject;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("success, ");
                    sb.append(pTYTaskData);
                    AdALogHelper.LIZIZ("SplashSmartHelper", StringBuilderCache.release(sb));
                    if (z) {
                        if (pTYTaskData != null && (params = pTYTaskData.getParams()) != null && (jSONObjectOptJSONObject = params.optJSONObject("result_json")) != null) {
                            if (jSONObjectOptJSONObject.optString("trigger_source").equals("search")) {
                                String strOptString = jSONObjectOptJSONObject.optString("search_keyword");
                                Intrinsics.checkNotNull(strOptString);
                                if (strOptString.length() > 0 && !Intrinsics.areEqual(strOptString, "null")) {
                                    Lazy lazy2 = SplashSmartHelper.LIZ;
                                    if (((Boolean) SplashSmartHelper.LIZ.getValue()).booleanValue()) {
                                        SplashSmartHelper.LIZLLL = 2;
                                        C18UD c18udLJIJJ = SplashAdServices.getSplashServiceV2().LJIJJ();
                                        if (c18udLJIJJ != null) {
                                            c18udLJIJJ.LIZ(strOptString);
                                        }
                                        SplashSmartHelper.LIZJ = System.currentTimeMillis();
                                    }
                                }
                            } else {
                                AdALogHelper.LIZIZ("SplashSmartHelper", "fail, triggerMethod非search");
                            }
                        } else {
                            AdALogHelper.LIZIZ("SplashSmartHelper", "fail, result_json为空");
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("success, ");
                        sb2.append(pTYTaskData);
                        AdALogHelper.LIZIZ("SplashSmartHelper", StringBuilderCache.release(sb2));
                        return;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("fail, ");
                    sb3.append(pTYError);
                    AdALogHelper.LIZIZ("SplashSmartHelper", StringBuilderCache.release(sb3));
                }
            });
        }
        AdALogHelper.LIZIZ("SplashSmartHelper", "准备注册启动模型");
        SplashSmartStartUpModel.SplashIntelligentRequestConfig splashIntelligentRequestConfig = ((SplashSmartStartUpModel) SplashSmartStartUpAb.LIZIZ.getValue()).getSplashIntelligentRequestConfig();
        if (splashIntelligentRequestConfig != null && splashIntelligentRequestConfig.getEnable()) {
            AdALogHelper.LIZIZ("SplashSmartHelper", "注册启动模型");
            PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).registerMessageHandler("startupAds", new PTYMessageHandler() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.pitaya.SplashSmartHelper$register$2
                @Override // com.bytedance.pitaya.api.PTYMessageHandler
                public JSONObject onMessage(JSONObject message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("启动模型返回数据：");
                    sb.append(message);
                    AdALogHelper.LIZIZ("SplashSmartHelper", StringBuilderCache.release(sb));
                    Lazy lazy2 = SplashSmartHelper.LIZ;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    SplashSmartStartUpModel.SplashIntelligentRequestConfig splashIntelligentRequestConfig2 = ((SplashSmartStartUpModel) SplashSmartStartUpAb.LIZIZ.getValue()).getSplashIntelligentRequestConfig();
                    if (splashIntelligentRequestConfig2 != null) {
                        long frequencyControl = splashIntelligentRequestConfig2.getFrequencyControl();
                        if (jCurrentTimeMillis - SplashSmartHelper.LIZIZ > 1000 * frequencyControl) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("启动模型，满足频控");
                            sb2.append(frequencyControl);
                            AdALogHelper.LIZIZ("SplashSmartHelper", StringBuilderCache.release(sb2));
                            SplashSmartHelper.LIZLLL = 4;
                            AppContextManager.INSTANCE.getApplicationContext();
                            C18WQ c18wq = C18VN.LIZLLL;
                            final HashMap map = new HashMap();
                            map.put(Scene.SCENE_SERVICE, "4");
                            c18wq.getClass();
                            C18WZ.LIZIZ().submit(new Runnable() { // from class: X.18WC
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    SplashAdLogger.REQUEST.aLogD("SplashAdManagerImpl", "发起一次端智能请求", 0L);
                                    C18WD c18wdLIZ = C18WD.LIZ();
                                    final HashMap map2 = map;
                                    c18wdLIZ.getClass();
                                    new C18WK(map2) { // from class: X.18WF
                                        @Override // X.C18WK, com.ss.android.ad.splash.core.network.AbsSplashRequest
                                        public final boolean LIZIZ() {
                                            return true;
                                        }

                                        @Override // X.C18WK
                                        public final void LJII(long j) {
                                        }

                                        {
                                            if (map2 != null) {
                                                this.LJII.putAll(map2);
                                            }
                                        }
                                    }.LIZ();
                                    C18WI.LIZIZ = true;
                                }
                            });
                            C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "splash_intelligent_request", null, null, null, null, null, 124));
                            c1570200qr1LIZ.LJIILIIL.LIZJ(4, Scene.SCENE_SERVICE);
                            c1570200qr1LIZ.LIZIZ();
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("启动模型，不满足频控");
                            sb3.append(frequencyControl);
                            AdALogHelper.LIZIZ("SplashSmartHelper", StringBuilderCache.release(sb3));
                        }
                        SplashSmartHelper.LIZIZ = System.currentTimeMillis();
                        return null;
                    }
                    return null;
                }
            });
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdEntryService
    public final void LJIIZILJ() {
        C1279030jHO c1279030jHO = SplashSDKManager.LIZJ;
        SplashSDKManager splashSDKManager = C777590UVm.LIZ;
        splashSDKManager.getClass();
        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            splashSDKManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            if (!Keva.getRepo("splash_keva_repo").getBoolean("key_has_request_splash_after_agree_privacy_policy", false)) {
                Keva.getRepo("splash_keva_repo").storeBoolean("key_has_request_splash_after_agree_privacy_policy", true);
                if (splashSDKManager.LIZ != null) {
                    com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger.PICK.i("SplashSDKManager", "requestSplashAfterAgreePrivacyPolicy request v14 by 非实时");
                    splashSDKManager.LIZ.LJIIL();
                }
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdEntryService
    public final void LJFF(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        InnerService.LIZIZ.LIZ().LIZLLL = true;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdEntryService
    public final void LJIIJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        InnerService.LIZIZ.LIZ().LIZLLL = false;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdEntryService
    public final void setStartWithoutSplash(boolean z) {
        InnerService.LIZIZ.LIZ().LJIILIIL = z;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdEntryService
    public final void LIZIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        SplashAdServices.getSplashServiceV2().LIZIZ(activity);
        InnerService.LIZIZ.LIZ().LJI(null);
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdEntryService
    public final void LJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        InnerService.LIZIZ.LIZ().LJI(activity);
        SplashAdServices.getSplashServiceV2().LJ(activity);
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdEntryService
    public final void LJII(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1279030jHO c1279030jHOLIZ = InnerService.LIZIZ.LIZ();
        c1279030jHOLIZ.getClass();
        c1279030jHOLIZ.LJIIJ = new WeakReference<>(fragment);
        SplashAdServices.getSplashServiceV2().LJII(fragment);
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdEntryService
    public final void LJIIIIZZ(Context context) {
        LaunchMode launchMode;
        boolean z;
        String strName;
        String strName2;
        Intrinsics.checkNotNullParameter(context, "context");
        IRouteMonitorApi iRouteMonitorApiLJJJJLL = RouteMonitor.LJJJJLL();
        if (iRouteMonitorApiLJJJJLL != null) {
            launchMode = iRouteMonitorApiLJJJJLL.getLaunchMode();
        } else {
            launchMode = null;
        }
        if (launchMode == LaunchMode.MAIN) {
            z = true;
        } else {
            z = false;
        }
        this.LIZIZ = z;
        if (launchMode == null || (strName = launchMode.name()) == null) {
            strName = "NONE";
        }
        C18NE.LIZ(new C21288218Cn("lm", strName));
        if (launchMode != null) {
            strName2 = launchMode.name();
        } else {
            strName2 = null;
        }
        C18TJ.LIZLLL("init_sdk", strName2);
        if (!SplashAdInterceptorManager.LJIIIZ(false)) {
            if (this.LIZIZ) {
                if (SplashAdDowngradeController.LIZ()) {
                    C18TJ.LIZLLL("downgrade", null);
                }
                LIZLLL();
                C18NE.LIZIZ(1);
                return;
            }
            return;
        }
        C18UT c18utLIZ = C18U5.LIZ(new ALambdaS870S0100000_39(context, 438));
        AFLambdaS342S0000000_44 block = AFLambdaS342S0000000_44.get$arr$(63);
        Intrinsics.checkNotNullParameter(block, "block");
        c18utLIZ.LIZIZ = block;
        AFLambdaS403S0000000_44 block2 = AFLambdaS403S0000000_44.get$arr$(8);
        Intrinsics.checkNotNullParameter(block2, "block");
        c18utLIZ.LIZJ = block2;
        c18utLIZ.LIZ();
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdEntryService
    public final void LJIIJJI(Context context, boolean z) {
        if (context == null) {
            return;
        }
        if (z && !SplashAdInterceptorManager.LJIIIZ(false)) {
            return;
        }
        if (((Boolean) SplashAdBlockBrandExperiment.LIZIZ.getValue()).booleanValue() && !SplashAdInterceptorManager.LJIIIZ(false)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath());
        sb.append("/stopUdpFlagFile");
        if (!new File(StringBuilderCache.release(sb)).exists()) {
            return;
        }
        C18WQ c18wq = C18VN.LIZLLL;
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        if (c18wq != null) {
            String[] stringArray = Keva.getRepo("AWESOME_SPLASH").getStringArray("STOP_UDP_ADDRESS", new String[0]);
            JSONArray jSONArray = new JSONArray((Collection) CollectionsKt__CollectionsKt.listOf(Arrays.copyOf(stringArray, stringArray.length)));
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            C18WS.LJIIJ(jSONArray, appContextManager.getAppId(), (int) appContextManager.getBussinessVersionCode(), true, iOExecutor);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdEntryService
    public final boolean LJIILIIL(FragmentActivity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (SplashAdHotStartActivityCreateAB.LIZ()) {
            InnerService innerService = InnerService.LIZIZ;
            innerService.LIZ().LJI(activity);
            if (!innerService.LIZ().LIZIZ && this.LIZ) {
                C18NE.LIZLLL(false);
                SplashAdServices.LIZ.getClass();
                SplashAdServices.LIZIZ = false;
            }
            if (!SplashAdInterceptorManager.LJIIIZ(this.LIZ)) {
                LIZLLL();
                C18NE.LIZIZ(0);
                this.LIZ = false;
                return false;
            }
            this.LIZ = false;
            return SplashAdServices.getSplashServiceV2().LJIILJJIL(activity);
        }
        InnerService.LIZIZ.LIZ().LJI(activity);
        if (!SplashAdInterceptorManager.LJIIIZ(false)) {
            LIZLLL();
            C18NE.LIZIZ(0);
            return false;
        }
        return SplashAdServices.getSplashServiceV2().LJIILJJIL(activity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.util.List] */
    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdEntryService
    public final void LJIIIZ(Context context, String crash) {
        Object arrayList;
        String strSubstring;
        String strSubstring2;
        IHostContextDepend iHostContextDepend;
        String deviceId;
        int iIndexOf$default;
        String str = "";
        Intrinsics.checkNotNullParameter(crash, "crash");
        if (context == null) {
            return;
        }
        C18WQ c18wq = C18VN.LIZLLL;
        c18wq.getClass();
        try {
            if (!TextUtils.isEmpty(crash)) {
                ArrayList arrayList2 = new ArrayList();
                Package r0 = C18VN.class.getPackage();
                if (r0 != null) {
                    arrayList2.add(r0.getName());
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    if (!TextUtils.isEmpty(str2) && crash.contains(str2)) {
                        SplashAdLogger splashAdLogger = SplashAdLogger.DEFAULT;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("发生了崩溃，广告数据为：");
                        C18W1 c18w1LIZIZ = C18W1.LIZIZ();
                        if (c18w1LIZIZ.LIZ == null) {
                            arrayList = Collections.EMPTY_LIST;
                        } else {
                            arrayList = new ArrayList();
                            Iterator it2 = new ArrayList(c18w1LIZIZ.LIZ).iterator();
                            while (it2.hasNext()) {
                                C18YD c18yd = (C18YD) it2.next();
                                if (c18yd != null) {
                                    arrayList.add(String.valueOf(c18yd.k));
                                }
                            }
                        }
                        sb.append(arrayList);
                        sb.append("\n崩溃信息为：");
                        sb.append(crash);
                        splashAdLogger.aLogE("SplashAdManagerImpl", StringBuilderCache.release(sb), 84378473382L);
                        if (C18WR.LJII().LIZ.getInt("key_exception_time") + 1 >= C18WZ.LIZLLL().LIZ) {
                            c18wq.LJIIIIZZ();
                            C21344018Xz c21344018Xz = C18WR.LJII().LIZ;
                            c21344018Xz.LIZ(0, "key_exception_time");
                            c21344018Xz.commit();
                        } else {
                            C18WR c18wrLJII = C18WR.LJII();
                            C21344018Xz c21344018Xz2 = c18wrLJII.LIZ;
                            c21344018Xz2.LIZ(c18wrLJII.LIZ.getInt("key_exception_time") + 1, "key_exception_time");
                            c21344018Xz2.commit();
                        }
                        try {
                        } catch (Throwable th) {
                            th = th;
                            strSubstring = "";
                        }
                        if (TextUtils.isEmpty(crash)) {
                            strSubstring2 = "";
                            strSubstring = "";
                        } else {
                            strSubstring = crash.substring(0, CameraPositionSearchWaitTime.DEFAULT);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            try {
                                String name = C18VN.class.getPackage().getName();
                                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) crash, name, 0, false, 6, (Object) null);
                            } catch (Throwable th2) {
                                th = th2;
                                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.se.spl65", "appcra", "java/lang/Throwable", ProfileManager.VERSION);
                                strSubstring2 = "";
                                C1007470cDO c1007470cDO = new C1007470cDO();
                                iHostContextDepend = C1544500qBZ.LIZLLL;
                                if (iHostContextDepend != null) {
                                    str = deviceId;
                                }
                                c1007470cDO.LJFF("id", str);
                                c1007470cDO.LIZIZ(System.currentTimeMillis(), "event_time");
                                c1007470cDO.LJFF("err_msg", strSubstring);
                                c1007470cDO.LJFF("invoke_method", strSubstring2);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("splash_ad_handle_exception_event", c1007470cDO.LIZ, "com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdEntryServiceImpl", "com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdEntryServiceImpl", "appCrash", "(Landroid/content/Context;Ljava/lang/String;)V", "0");
                                return;
                            }
                            if (iIndexOf$default < 0) {
                                strSubstring2 = "";
                            } else {
                                strSubstring2 = crash.substring(iIndexOf$default, CameraPositionSearchWaitTime.DEFAULT);
                                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            }
                        }
                        C1007470cDO c1007470cDO2 = new C1007470cDO();
                        iHostContextDepend = C1544500qBZ.LIZLLL;
                        if (iHostContextDepend != null && (deviceId = iHostContextDepend.getDeviceId()) != null) {
                            str = deviceId;
                        }
                        c1007470cDO2.LJFF("id", str);
                        c1007470cDO2.LIZIZ(System.currentTimeMillis(), "event_time");
                        c1007470cDO2.LJFF("err_msg", strSubstring);
                        c1007470cDO2.LJFF("invoke_method", strSubstring2);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("splash_ad_handle_exception_event", c1007470cDO2.LIZ, "com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdEntryServiceImpl", "com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdEntryServiceImpl", "appCrash", "(Landroid/content/Context;Ljava/lang/String;)V", "0");
                        return;
                    }
                }
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.ad.spl.co.spl6", "oexc", "java/lang/Throwable", ProfileManager.VERSION);
            SplashAdLogger.DEFAULT.aLogE("SplashAdManagerImpl", "崩溃兜底中出现了二次崩溃", 84378473382L);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdEntryService
    public final void LJIILL(int i, Activity activity, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        boolean z3 = true;
        if (z) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.ab.SplashAdAppSessionMonitorSettings", "g", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (SettingsManager.getInstance().getBooleanValue("splash_ad_app_session_monitor", true)) {
                TeaAgent.addSessionHook(C21334318Ug.LJIIIIZZ);
                C21334318Ug.LIZ = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(C21334318Ug.LJIIIZ);
                Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
                C03HC.LIZ().LIZ.observeForever(C21334318Ug.LJIIJ);
                if (Build.VERSION.SDK_INT >= 34) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(AppContextManager.INSTANCE.getApplicationContext(), C21334318Ug.LJI, C21334318Ug.LJII, null, null, 4);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(AppContextManager.INSTANCE.getApplicationContext(), C21334318Ug.LJI, C21334318Ug.LJII, null, null);
                }
                C1565020qif.LIZJ(C21334318Ug.LJIIJJI);
            }
        }
        if (SplashAdHotStartActivityCreateAB.LIZ()) {
            if (!z && this.LIZ) {
                C18NE.LIZLLL(false);
                SplashAdServices.LIZ.getClass();
                SplashAdServices.LIZIZ = false;
            }
            if (i >= 0) {
                z3 = false;
                C18NE.LIZ(new C18MI("entry", i));
                C18NE.LIZIZ(0);
            }
            if (!SplashAdInterceptorManager.LJIIIZ(this.LIZ)) {
                if (!this.LIZIZ && SplashAdDowngradeController.LIZ()) {
                    C18TJ.LIZLLL("downgrade", null);
                }
                if (!z || !this.LIZIZ) {
                    LIZLLL();
                }
                C18NE.LIZIZ(0);
                this.LIZ = false;
                return;
            }
            SplashAdServices.getSplashServiceV2().LJIILIIL(activity, z2, z3);
            this.LIZ = false;
            return;
        }
        if (!z) {
            SplashAdServices.LIZ.getClass();
            SplashAdServices.LIZIZ = false;
        }
        if (i >= 0) {
            z3 = false;
            C18NE.LIZ(new C18MI("entry", i));
            C18NE.LIZIZ(0);
        }
        if (!SplashAdInterceptorManager.LJIIIZ(!z)) {
            if (!this.LIZIZ && SplashAdDowngradeController.LIZ()) {
                C18TJ.LIZLLL("downgrade", null);
            }
            if (!z || !this.LIZIZ) {
                LIZLLL();
            }
            C18NE.LIZIZ(0);
            return;
        }
        SplashAdServices.getSplashServiceV2().LJIILIIL(activity, z2, z3);
    }
}
