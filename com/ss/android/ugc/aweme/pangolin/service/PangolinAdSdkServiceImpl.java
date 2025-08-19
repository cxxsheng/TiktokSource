package com.ss.android.ugc.aweme.pangolin.service;

import X.C19569211aZ;
import X.C2230691CCi;
import X.C709802j7;
import X.C916603bN;
import Y.AConsumerS134S0100000_47;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.mobsec.metasec.ml.MSManager;
import com.bytedance.mobsec.metasec.ml.MSManagerUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdConfig;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTCustomController;
import com.bytedance.sdk.openadsdk.TTDownloadEventLogger;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.download.api.config.DownloadConfigureInterceptor;
import com.ss.android.download.api.config.DownloadEventLogger;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.personality.IPersonalityAdStatus;
import com.ss.android.ugc.aweme.ad.personality.PersonalityAdStatus;
import com.ss.android.ugc.aweme.experiment.DLiteBadDex2oatAB;
import com.ss.android.ugc.aweme.pangolin.api.IPangolinAdSdkService;
import com.ss.android.ugc.aweme.pangolin.api.PangolinAdSdkServiceInitCallback;
import com.ss.android.ugc.aweme.pangolin.listener.PangolinRewardVideoAdLoadListener;
import com.ss.android.ugc.aweme.pangolin.listener.PangolinRewardVideoAdRewardAgainListener;
import com.ss.android.ugc.aweme.pangolin.listener.PangolinRewardVideoAdShowListener;
import com.ss.android.ugc.aweme.pangolin.p032const.PangolinAppInfo;
import com.ss.android.ugc.aweme.rewarded_ad.ab.EnablePangolinAdSdk;
import com.ss.android.ugc.aweme.rewarded_ad.ab.PangolinAdSdkConfigAb;
import com.ss.android.ugc.aweme.rewarded_ad.model.RewardInfo;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS269S0300000_47;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public final class PangolinAdSdkServiceImpl implements IPangolinAdSdkService {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static Disposable LIZJ;
    public static final IPersonalityAdStatus LIZLLL;
    public static volatile PangolinAdSdkServiceImpl LJ;

    public static PangolinAdSdkServiceImpl LIZJ() {
        if (LJ == null) {
            synchronized (PangolinAdSdkServiceImpl.class) {
                if (LJ == null) {
                    LJ = new PangolinAdSdkServiceImpl();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.pangolin.api.IPangolinAdSdkService
    public final boolean isInitialized() {
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.pangolin.api.IPangolinAdSdkService
    public final List<String> getMiraHookActivityResWhiteList() {
        List<String> list = C2230691CCi.LIZ;
        return C2230691CCi.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pangolin.api.IPangolinAdSdkService
    public final DownloadConfigureInterceptor getDownloadConfigureInterceptor() {
        if (!EnablePangolinAdSdk.INSTANCE.get()) {
            return null;
        }
        return C19569211aZ.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pangolin.api.IPangolinAdSdkService
    public final DownloadEventLogger getDownloadEventLogger() {
        if (!EnablePangolinAdSdk.INSTANCE.get()) {
            return null;
        }
        return C19569211aZ.LIZIZ;
    }

    static {
        IPersonalityAdStatus iPersonalityAdStatusLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPersonalityAdStatus.class, false);
        if (serviceFromMap != null) {
            iPersonalityAdStatusLIZJ = (IPersonalityAdStatus) serviceFromMap;
        } else {
            iPersonalityAdStatusLIZJ = PersonalityAdStatus.LIZJ();
        }
        LIZLLL = iPersonalityAdStatusLIZJ;
    }

    public static IPangolinAdSdkService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPangolinAdSdkService.class, false);
        if (serviceFromMap != null) {
            return (IPangolinAdSdkService) serviceFromMap;
        }
        return LIZJ();
    }

    public static TTAdConfig LIZ() throws JSONException {
        String token;
        String str;
        Boolean boolLIZ;
        Pair<String, String> pair = PangolinAppInfo.INSTANCE.get();
        TTAdConfig.Builder builder = new TTAdConfig.Builder();
        builder.appId(pair.getFirst());
        builder.appName(pair.getSecond());
        builder.useTextureView(true);
        builder.titleBarTheme(1);
        builder.allowShowNotify(true);
        builder.debug(false);
        builder.directDownloadNetworkType(4);
        builder.supportMultiProcess(true);
        builder.asyncInit(true);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "device_id");
        jSONObject.put("value", TeaAgent.getServerDeviceId());
        jSONArray.put(jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("name", "dou_secdid");
        MSManager mSManager = MSManagerUtils.get(String.valueOf(AppContextManager.INSTANCE.getAppId()));
        if (mSManager != null) {
            token = mSManager.getToken();
        } else {
            token = null;
        }
        jSONObject2.put("value", token);
        jSONArray.put(jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("name", "personal_ads_type");
        IPersonalityAdStatus iPersonalityAdStatus = LIZLLL;
        if (iPersonalityAdStatus != null && (boolLIZ = iPersonalityAdStatus.LIZ()) != null && !boolLIZ.booleanValue()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        jSONObject3.put("value", str);
        jSONArray.put(jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("name", "tt_inner_isw");
        jSONObject4.put("value", String.valueOf(C916603bN.LIZ()));
        jSONArray.put(jSONObject4);
        builder.data(jSONArray.toString());
        builder.customController(new TTCustomController() { // from class: X.1CCb
            public static final /* synthetic */ int LIZ = 0;

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public final boolean alist() {
                return false;
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public final boolean isCanUseLocation() {
                return false;
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public final boolean isCanUseWifiState() {
                return false;
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public final boolean isCanUseAndroidId() {
                return C916603bN.LIZ();
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public final boolean isCanUsePhoneState() {
                if (PangolinAdSdkConfigAb.INSTANCE.get().LIZ() && C916603bN.LIZ()) {
                    return true;
                }
                return false;
            }
        });
        if (((Boolean) DLiteBadDex2oatAB.LIZ.getValue()).booleanValue()) {
            builder.setZeusSpName("plugin_oat_info");
        }
        return builder.build();
    }

    @Override // com.ss.android.ugc.aweme.pangolin.api.IPangolinAdSdkService
    public final String getBiddingToken(String codeId) {
        Intrinsics.checkNotNullParameter(codeId, "codeId");
        if (!LIZIZ) {
            return null;
        }
        return TTAdSdk.getAdManager().getBiddingToken(LIZLLL(codeId, null), true, 7);
    }

    public static AdSlot LIZLLL(String str, String str2) {
        int[] intArray;
        AdSlot.Builder builder = new AdSlot.Builder();
        builder.setCodeId(str);
        builder.setExpressViewAcceptedSize(500.0f, 500.0f);
        builder.setAdCount(1);
        builder.setSupportDeepLink(true);
        builder.setImageAcceptedSize(1080, 1920);
        builder.setOrientation(1);
        builder.withBid(str2);
        List<Integer> abVid = PangolinAdSdkConfigAb.INSTANCE.get().getAbVid();
        if (abVid == null || (intArray = CollectionsKt___CollectionsKt.toIntArray(abVid)) == null) {
            intArray = new int[0];
        }
        builder.setExternalABVid(Arrays.copyOf(intArray, intArray.length));
        AdSlot adSlotBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(adSlotBuild, "build(...)");
        return adSlotBuild;
    }

    @Override // com.ss.android.ugc.aweme.pangolin.api.IPangolinAdSdkService
    public final void init(final Application application, final PangolinAdSdkServiceInitCallback pangolinAdSdkServiceInitCallback) {
        Intrinsics.checkNotNullParameter(application, "application");
        if (!EnablePangolinAdSdk.INSTANCE.get()) {
            if (pangolinAdSdkServiceInitCallback != null) {
                pangolinAdSdkServiceInitCallback.onFail(-1, "init: enable_pangolin_ad_sdk = false");
                return;
            }
            return;
        }
        if (C709802j7.LIZIZ() && !C916603bN.LIZ()) {
            Disposable disposable = LIZJ;
            if (disposable != null && !disposable.isDisposed()) {
                disposable.dispose();
            }
            Observable<Long> observableTimer = Observable.timer(10L, TimeUnit.SECONDS);
            final PangolinAdSdkServiceImpl$tryInitAgainLater$2 pangolinAdSdkServiceImpl$tryInitAgainLater$2 = (PangolinAdSdkServiceImpl$tryInitAgainLater$2) new Function1<Long, Boolean>() { // from class: com.ss.android.ugc.aweme.pangolin.service.PangolinAdSdkServiceImpl$tryInitAgainLater$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                    Long it = l;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(!AppMonitor.INSTANCE.isAppBackground());
                }
            };
            LIZJ = observableTimer.filter(new Predicate(pangolinAdSdkServiceImpl$tryInitAgainLater$2) { // from class: X.1CCc
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(pangolinAdSdkServiceImpl$tryInitAgainLater$2, "function");
                    this.a = pangolinAdSdkServiceImpl$tryInitAgainLater$2;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).observeOn(Schedulers.newThread()).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS269S0300000_47(this, application, pangolinAdSdkServiceInitCallback, 8), 22), new AConsumerS134S0100000_47((Function1) PangolinAdSdkServiceImpl$tryInitAgainLater$4.INSTANCE, 22));
            return;
        }
        if (LIZIZ) {
            if (pangolinAdSdkServiceInitCallback != null) {
                pangolinAdSdkServiceInitCallback.onSuccess();
            }
        } else if (LIZ) {
            if (pangolinAdSdkServiceInitCallback != null) {
                pangolinAdSdkServiceInitCallback.onFail(-1, "init: already initializing");
            }
        } else {
            LIZ = true;
            TTAdSdk.init(application, LIZ(), new TTAdSdk.InitCallback() { // from class: com.ss.android.ugc.aweme.pangolin.service.PangolinAdSdkServiceImpl.init.1
                @Override // com.bytedance.sdk.openadsdk.TTAdSdk.InitCallback
                public final void success() {
                    BehaviorSubject behaviorSubjectLIZIZ;
                    Observable<T> observableDistinctUntilChanged;
                    PangolinAdSdkServiceImpl.LIZ = false;
                    PangolinAdSdkServiceImpl.LIZIZ = true;
                    TTAdManager adManager = TTAdSdk.getAdManager();
                    adManager.register(new Object() { // from class: X.1CCf
                    });
                    adManager.register(new TTDownloadEventLogger() { // from class: X.11bU
                        @Override // com.bytedance.sdk.openadsdk.TTDownloadEventLogger
                        public final void onDownloadConfigReady() {
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTDownloadEventLogger
                        public void onEvent(JSONObject jsonObject) {
                            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTDownloadEventLogger
                        public void onV3Event(JSONObject jsonObject) {
                            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTDownloadEventLogger
                        public final boolean shouldFilterOpenSdkLog() {
                            return false;
                        }
                    });
                    adManager.setThemeStatus(TiktokSkinHelper.isNightMode() ? 1 : 0);
                    PangolinAdSdkServiceImpl pangolinAdSdkServiceImpl = PangolinAdSdkServiceImpl.this;
                    Application application2 = application;
                    pangolinAdSdkServiceImpl.getClass();
                    application2.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.12i5
                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityCreated(Activity activity, Bundle bundle) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityDestroyed(Activity activity) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            Intrinsics.checkNotNullParameter(outState, "outState");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityStarted(Activity activity) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityStopped(Activity activity) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityPaused(Activity activity) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            List<String> list = C2230691CCi.LIZ;
                            if (C2230691CCi.LIZ.contains(activity.getClass().getName())) {
                                MobClickCombiner.onPause(activity);
                            }
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityResumed(Activity activity) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            List<String> list = C2230691CCi.LIZ;
                            if (C2230691CCi.LIZ.contains(activity.getClass().getName())) {
                                MobClickCombiner.onResume(activity);
                            }
                        }
                    });
                    C916603bN.LIZIZ().subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(PangolinAdSdkServiceImpl.this, 79), 22), new AConsumerS134S0100000_47((Function1) PangolinAdSdkServiceImpl$init$1$success$3.INSTANCE, 22));
                    IPersonalityAdStatus iPersonalityAdStatus = PangolinAdSdkServiceImpl.LIZLLL;
                    if (iPersonalityAdStatus != null && (behaviorSubjectLIZIZ = iPersonalityAdStatus.LIZIZ()) != null && (observableDistinctUntilChanged = behaviorSubjectLIZIZ.distinctUntilChanged()) != 0) {
                        observableDistinctUntilChanged.subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(PangolinAdSdkServiceImpl.this, 80), 22));
                    }
                    PangolinAdSdkServiceInitCallback pangolinAdSdkServiceInitCallback2 = pangolinAdSdkServiceInitCallback;
                    if (pangolinAdSdkServiceInitCallback2 != null) {
                        pangolinAdSdkServiceInitCallback2.onSuccess();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdSdk.InitCallback
                public final void fail(int i, String str) {
                    PangolinAdSdkServiceImpl.LIZ = false;
                    PangolinAdSdkServiceInitCallback pangolinAdSdkServiceInitCallback2 = pangolinAdSdkServiceInitCallback;
                    if (pangolinAdSdkServiceInitCallback2 != null) {
                        pangolinAdSdkServiceInitCallback2.onFail(i, str);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.pangolin.api.IPangolinAdSdkService
    public final void loadRewardVideoAd(Activity activity, String codeId, String str, final PangolinRewardVideoAdLoadListener pangolinRewardVideoAdLoadListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(codeId, "codeId");
        if (!LIZIZ) {
            if (pangolinRewardVideoAdLoadListener != null) {
                pangolinRewardVideoAdLoadListener.onError(1001, "uninitialized");
                return;
            }
            return;
        }
        TTAdSdk.getAdManager().createAdNative(activity).loadRewardVideoAd(LIZLLL(codeId, str), new TTAdNative.RewardVideoAdListener() { // from class: X.1CCa
            @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
            @Deprecated(message = "deprecated", replaceWith = @ReplaceWith(expression = "com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener.onRewardVideoCached(com.bytedance.sdk.openadsdk.TTRewardVideoAd)", imports = {}))
            public final void onRewardVideoCached() {
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
            public final void onRewardVideoCached(TTRewardVideoAd tTRewardVideoAd) {
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
            public final void onRewardVideoAdLoad(TTRewardVideoAd tTRewardVideoAd) {
                PangolinRewardVideoAdLoadListener pangolinRewardVideoAdLoadListener2 = pangolinRewardVideoAdLoadListener;
                if (pangolinRewardVideoAdLoadListener2 != null) {
                    pangolinRewardVideoAdLoadListener2.onSuccess(tTRewardVideoAd);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener, com.bytedance.sdk.openadsdk.common.CommonListener
            public final void onError(int i, String str2) {
                PangolinRewardVideoAdLoadListener pangolinRewardVideoAdLoadListener2 = pangolinRewardVideoAdLoadListener;
                if (pangolinRewardVideoAdLoadListener2 != null) {
                    pangolinRewardVideoAdLoadListener2.onError(i, str2);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.pangolin.api.IPangolinAdSdkService
    public final void showRewardVideoAd(final Activity activity, final Object ad, final RewardInfo rewardInfo, final PangolinRewardVideoAdShowListener pangolinRewardVideoAdShowListener, final PangolinRewardVideoAdRewardAgainListener pangolinRewardVideoAdRewardAgainListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(ad, "ad");
        if (!LIZIZ) {
            if (pangolinRewardVideoAdShowListener != null) {
                pangolinRewardVideoAdShowListener.onError(1001, "uninitialized");
            }
        } else {
            if (!(ad instanceof TTRewardVideoAd)) {
                if (pangolinRewardVideoAdShowListener != null) {
                    pangolinRewardVideoAdShowListener.onError(1002, "ad is not TTRewardVideoAd");
                    return;
                }
                return;
            }
            TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.18PF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C18PC c18pc = new C18PC(rewardInfo, pangolinRewardVideoAdShowListener, pangolinRewardVideoAdRewardAgainListener);
                    ((TTRewardVideoAd) ad).setRewardAdInteractionListener(c18pc);
                    if (rewardInfo != null && pangolinRewardVideoAdRewardAgainListener != null) {
                        ((TTRewardVideoAd) ad).setRewardPlayAgainController(c18pc);
                        ((TTRewardVideoAd) ad).setRewardPlayAgainInteractionListener(c18pc);
                    }
                    ((TTRewardVideoAd) ad).showRewardVideoAd(activity);
                }
            });
        }
    }
}
