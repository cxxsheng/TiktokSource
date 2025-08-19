package com.ss.android.ugc.aweme.commercialize.service;

import X.AbstractC21622219cv;
import X.C09AI;
import X.C09DQ;
import X.C0LN9;
import X.C1032370crY;
import X.C13E0;
import X.C13HQ;
import X.C145Q;
import X.C145S;
import X.C1561420qcr;
import X.C1570050qqm;
import X.C1573630qwY;
import X.C1573670qwc;
import X.C1662890tGW;
import X.C1663620tHh;
import X.C1673830tYA;
import X.C192H;
import X.C193J;
import X.C193K;
import X.C193T;
import X.C195J;
import X.C197U;
import X.C1IW5;
import X.C21353818aj;
import X.C21354018al;
import X.C21393218h5;
import X.C21415818kj;
import X.C21417318ky;
import X.C21417818l3;
import X.C215293197g;
import X.C411150FxW;
import X.C773620UGf;
import X.C791302wG;
import X.C890603Th;
import X.InterfaceC1072330du0;
import X.InterfaceC1183840gnr;
import X.InterfaceC1232480i4J;
import X.InterfaceC1259470ilq;
import X.InterfaceC1259800imN;
import X.InterfaceC1271790j5i;
import X.InterfaceC1293300jeP;
import X.InterfaceC1293360jeV;
import X.InterfaceC1293380jeX;
import X.InterfaceC1293500jej;
import X.InterfaceC1561150qcQ;
import X.InterfaceC1570150qqw;
import X.InterfaceC1572460quf;
import X.InterfaceC19913312oy;
import X.InterfaceC20013713Ci;
import X.InterfaceC20021313Fg;
import X.InterfaceC20022213Fp;
import X.InterfaceC20022313Fq;
import X.InterfaceC215167192k;
import X.InterfaceC2205301BCr;
import X.InterfaceC2205381BCz;
import X.InterfaceC930380aD3;
import X.InterfaceC951840alf;
import X.InterfaceC951870ali;
import X.InterfaceC951890alk;
import X.InterfaceC976940bQ9;
import Y.ACListenerS16S0200000_2;
import Y.AConsumerS127S0100000_40;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.aweme.smart_client_api.SmartClientManager;
import com.bytedance.aweme.smart_client_api.SmartClientPackageBuffer;
import com.bytedance.aweme.smart_client_api.SmartClientPackageExtraParam;
import com.bytedance.aweme.smart_client_api.SmartClientTaskResultCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdOptAB;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ttnet.TTNetInit;
import com.google.common.util.concurrent.ListenableFuture;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.mannor.api.download.IMannorDownloadHandler;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.button.Ads4AdsDualButtonView;
import com.ss.android.ugc.aweme.ad.c2.C2AdInnerDelegate;
import com.ss.android.ugc.aweme.ad.c2.C2AdOuterDelegate;
import com.ss.android.ugc.aweme.ad.c2.C2DislikePanel;
import com.ss.android.ugc.aweme.ad.card.AdNativeCardModule;
import com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager;
import com.ss.android.ugc.aweme.ad.feed.UnshowAdMobAB;
import com.ss.android.ugc.aweme.ad.feed.ad3dvideo.IAdFeed3dVideoService;
import com.ss.android.ugc.aweme.ad.feed.detail.DetailAdUpdateSlotOpt;
import com.ss.android.ugc.aweme.ad.feed.detail.PlayletAdHandler;
import com.ss.android.ugc.aweme.ad.feed.exp.OtherFeedDetailAdRequestCountExp;
import com.ss.android.ugc.aweme.ad.feed.feedback.AdFeedbackManager;
import com.ss.android.ugc.aweme.ad.feed.feedback.AdFeedbackManagerV3;
import com.ss.android.ugc.aweme.ad.feed.quickpendant.uimodule.PendantModule;
import com.ss.android.ugc.aweme.ad.feed.summercharge.IAdSummerChargeService;
import com.ss.android.ugc.aweme.ad.feed.vibrator.model.VibratorAdModel;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import com.ss.android.ugc.aweme.ad.preload.PreloadAdWebHelper;
import com.ss.android.ugc.aweme.ad.video.AdVideoRootModule;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.client.AddHttpRttMsParamSetting;
import com.ss.android.ugc.aweme.commercialize.experiment.ReleaseSimilarAdComponentSetting;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card.FeedTopComplianceDialogFragment;
import com.ss.android.ugc.aweme.commercialize.feed.photo.AdFeedPhotoComponent;
import com.ss.android.ugc.aweme.commercialize.feed.photo.components.SlidesProgressDecoratorModule;
import com.ss.android.ugc.aweme.commercialize.feed.photo.slide.horizon.holder.HorizonAdPhotosDetailVHPresenter;
import com.ss.android.ugc.aweme.commercialize.feed.util.AwemeAdPreloadConfigService;
import com.ss.android.ugc.aweme.commercialize.har.AdHARService;
import com.ss.android.ugc.aweme.commercialize.log.FeedAdTraceLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.pitaya.candidate.CandidateAwemeManagerV2;
import com.ss.android.ugc.aweme.commercialize.pitaya.delegate.SimilarPipelineDelegate;
import com.ss.android.ugc.aweme.commercialize.pitaya.refactor.AwemeAdPitayaRefactorService;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.AdModelServiceImpl;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeAdRankPitayaService;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.CandidateAwemeManager;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.RecentFeedRecorderService;
import com.ss.android.ugc.aweme.commercialize.pitaya.similar.SimilarAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.pitaya.similar.video.LynxSharedVideoView;
import com.ss.android.ugc.aweme.commercialize.pitaya.utils.PitayaPipelineThread;
import com.ss.android.ugc.aweme.commercialize.rank.AdPitayaReRankClientAb;
import com.ss.android.ugc.aweme.commercialize.rank.api.DouplusEcpApi;
import com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.CommerceAlertInterceptStrategy;
import com.ss.android.ugc.aweme.commercialize.service.IAdViewPreloadService;
import com.ss.android.ugc.aweme.commercialize.util.LogAdGapInteractiveUtils;
import com.ss.android.ugc.aweme.commercialize.util.UnShowAdMobHelper;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.exp.PlayletInsertAdStrategyExp;
import com.ss.android.ugc.aweme.feed.component.RecDislikeQueryComponent;
import com.ss.android.ugc.aweme.feed.experiment.FeedDetailAdSetting;
import com.ss.android.ugc.aweme.feed.experiment.FeedDolphinRerankRefactoringV2;
import com.ss.android.ugc.aweme.feed.experiment.FeedLoadLatestFixSettings;
import com.ss.android.ugc.aweme.feed.experiment.PitayaRefactoringAB;
import com.ss.android.ugc.aweme.feed.experiment.PlayletAdInsertExp;
import com.ss.android.ugc.aweme.feed.model.AdAlphaVideoResource;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdStatus;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CommerceConfigData;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.SimilarAdGapType;
import com.ss.android.ugc.aweme.feed.model.SimilarAdInfo;
import com.ss.android.ugc.aweme.feed.model.SimilarAdModel;
import com.ss.android.ugc.aweme.feed.model.SimilarAdStatus;
import com.ss.android.ugc.aweme.feed.model.TwistInfo;
import com.ss.android.ugc.aweme.feed.model.VibrationMaterial;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.playable.FeedPlayableModel;
import com.ss.android.ugc.aweme.feed.model.playable.InteractiveVideoInfo;
import com.ss.android.ugc.aweme.feed.model.playable.UrlSectionInfo;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ad.FeedPlayablePreRenderGapSettings;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.AutoPlayViewModel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayExperiment;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.landpage.AdLandPageServiceImpl;
import com.ss.android.ugc.aweme.ml.api.SmartHARService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rank.api.feed.AsyncRequestSimilarAdParams;
import com.ss.android.ugc.aweme.rank.impl.feature.AdFeatureDelegate;
import com.ss.android.ugc.aweme.rank.impl.feature.AdFeatureServiceImpl;
import com.ss.android.ugc.aweme.rank.impl.feed.impl.FeedAsyncFetchAdStrategy;
import com.ss.android.ugc.aweme.rank.impl.recommend.RFRServiceImpl;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.AlbumAdInfo;
import com.ss.ugc.aweme.AlbumAdScene;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS151S0110000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class CommercializeFeedServiceImpl implements ICommercializeFeedService {
    public static volatile CommercializeFeedServiceImpl LIZIZ;
    public boolean LIZ;

    public static CommercializeFeedServiceImpl LJJJLIIL() {
        if (LIZIZ == null) {
            synchronized (CommercializeFeedServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CommercializeFeedServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final void LJJJJI(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC19913312oy LIZJ() {
        return C21415818kj.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC1293380jeX LIZLLL() {
        return new InterfaceC1293380jeX() { // from class: X.13E5
            public static boolean LIZIZ = true;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v89, types: [T, kotlin.Unit] */
            /* JADX WARN: Type inference failed for: r8v6 */
            @Override // X.InterfaceC1293380jeX
            public final String LIZ(int i) throws JSONException {
                Object jSONObject;
                JSONObject jSONObjectPut;
                HashMap map;
                Map<String, JSONObject> mapLIZIZ;
                Set<Map.Entry<String, JSONObject>> setEntrySet;
                JSONObject jSONObjectOptJSONObject;
                Object obj;
                JSONObject jSONObject2 = new JSONObject();
                AdHARService adHARService = AdHARService.LIZ;
                if (((C1238640iEF) SplashAdOptAB.LIZIZ.getValue()).LIZ()) {
                    C1200820hFF c1200820hFF = (C1200820hFF) AdHARService.LIZIZ.getValue();
                    c1200820hFF.LIZ();
                    Pair pair = new Pair(Boolean.valueOf(c1200820hFF.LIZJ), Integer.valueOf(c1200820hFF.LIZLLL));
                    jSONObject2.put("charging", ((Boolean) pair.getFirst()).booleanValue());
                    jSONObject2.put("qoe", ((Number) pair.getSecond()).intValue());
                } else {
                    Lazy lazy = AdHARService.LIZIZ;
                    C1200820hFF c1200820hFF2 = (C1200820hFF) lazy.getValue();
                    c1200820hFF2.LIZ();
                    jSONObject2.put("charging", c1200820hFF2.LIZJ ? 1 : 0);
                    C1200820hFF c1200820hFF3 = (C1200820hFF) lazy.getValue();
                    c1200820hFF3.LIZ();
                    jSONObject2.put("qoe", c1200820hFF3.LIZLLL);
                }
                SmartHARService.Companion.getClass();
                Map<String, Float> lastResult = C135L.LIZ.getLastResult();
                if (lastResult == null) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject(lastResult);
                }
                jSONObject2.put("har_info", jSONObject);
                C962250b2S c962250b2SLIZ = C1212510hY6.LIZ.LIZ();
                if (c962250b2SLIZ != null) {
                    jSONObject2.put("leftPercent", Float.valueOf(c962250b2SLIZ.LIZ));
                }
                jSONObject2.put("launch_mode", RouteMonitor.LJJJJLL().getLaunchMode().name());
                if (C1259640im7.LIZJ == 0) {
                    C1259640im7.LIZJ = System.currentTimeMillis();
                }
                jSONObject2.put("session_begin_time", C1259640im7.LIZJ);
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                if (((Boolean) AddHttpRttMsParamSetting.LIZ.getValue()).booleanValue()) {
                    try {
                        C13B7 networkQuality = TTNetInit.getNetworkQuality();
                        if (networkQuality != null) {
                            jSONObjectPut = jSONObject2.put("network_http_rtt", networkQuality.LIZIZ);
                        } else {
                            jSONObjectPut = null;
                        }
                        Result.m1866constructorimpl(jSONObjectPut);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.cli.fee47", "gcliex", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                jSONObject2.put("feed_fetch_count", C1259640im7.LIZIZ);
                if (!IPadCommonServiceDelegate.INSTANCE.isPad()) {
                    int i2 = 0;
                    i2 = 0;
                    i2 = 0;
                    boolean zZk1 = 0;
                    if (LIZIZ) {
                        LIZIZ = false;
                    } else {
                        AutoPlayExperiment.LIZ.getClass();
                        if (!AutoPlayExperiment.LIZJ()) {
                            try {
                                ActivityUtil.INSTANCE.getClass();
                                AutoPlayViewModel autoPlayViewModelLIZ = C1093450eS4.LIZ(ActivityStack.getMainActivity());
                                if (autoPlayViewModelLIZ != null) {
                                    zZk1 = autoPlayViewModelLIZ.Zk1();
                                    i2 = zZk1;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.cli.fee47", "isautplena", "java/lang/Exception", ProfileManager.VERSION);
                                i2 = zZk1;
                            }
                        }
                    }
                    jSONObject2.put("aweme_autoplay", i2);
                }
                try {
                    if (PitayaRefactoringAB.LIZ()) {
                        RFRServiceImpl.LJIIIIZZ().LJI();
                        obj = "{}";
                    } else {
                        obj = RecentFeedRecorderService.LJIJ;
                        if (obj == null) {
                            obj = "";
                        }
                    }
                    jSONObject2.put("pitaya_param_for_sati", obj);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.cli.fee47", "gcliex", "org/json/JSONException", ProfileManager.VERSION);
                }
                JSONArray jSONArray = new JSONArray();
                if (UnshowAdMobAB.LIZ().getEnableUnshowDetailReport() && UnshowAdMobAB.LIZ().getEnableNewUnshowMob()) {
                    if (i != 0 && i != 4 && ((i != 3 || !FeedLoadLatestFixSettings.LIZ()) && i != 1)) {
                        if (i == 2) {
                            for (JSONObject jSONObject3 : UnShowAdMobHelper.LJIIIZ) {
                                long jOptLong = jSONObject3.optLong("local_creative_time");
                                JSONObject jSONObjectOptJSONObject2 = jSONObject3.optJSONObject("server_side_info");
                                if (jSONObjectOptJSONObject2 != null && jSONObject3.optInt("type", -1) == 1) {
                                    jSONObjectOptJSONObject2.put("type", 4);
                                    jSONObjectOptJSONObject2.put("time", jOptLong);
                                    jSONArray.put(jSONObjectOptJSONObject2);
                                }
                            }
                            UnShowAdMobHelper unShowAdMobHelper = UnShowAdMobHelper.LIZ;
                            InterfaceC938200aPf interfaceC938200aPfLJIIJJI = UnShowAdMobHelper.LJIIJJI();
                            if (interfaceC938200aPfLJIIJJI != null && (mapLIZIZ = interfaceC938200aPfLJIIJJI.LIZIZ()) != null && (setEntrySet = mapLIZIZ.entrySet()) != null) {
                                Iterator<T> it = setEntrySet.iterator();
                                while (it.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it.next();
                                    long jOptLong2 = ((JSONObject) entry.getValue()).optLong("show_time");
                                    if (System.currentTimeMillis() - jOptLong2 < UnshowAdMobAB.LIZ().getPreShowReportThreshold() && (jSONObjectOptJSONObject = ((JSONObject) entry.getValue()).optJSONObject("server_side_info")) != null) {
                                        jSONObjectOptJSONObject.put("type", 4);
                                        jSONObjectOptJSONObject.put("time", jOptLong2);
                                        jSONArray.put(jSONObjectOptJSONObject);
                                    }
                                }
                            }
                        }
                    } else {
                        for (JSONObject jSONObject4 : UnShowAdMobHelper.LJIIIZ) {
                            JSONObject jSONObjectOptJSONObject3 = jSONObject4.optJSONObject("server_side_info");
                            if (jSONObjectOptJSONObject3 != null) {
                                jSONObjectOptJSONObject3.put("type", jSONObject4.optInt("type", 1));
                                jSONArray.put(jSONObjectOptJSONObject3);
                            }
                        }
                    }
                }
                if (jSONArray.length() > 0) {
                    jSONObject2.put("unshow_cids_info", jSONArray);
                }
                List<T> listDropOverDueElement = RecDislikeQueryComponent.j.dropOverDueElement();
                if (listDropOverDueElement.isEmpty()) {
                    map = null;
                } else {
                    map = new HashMap();
                    for (T t2 : listDropOverDueElement) {
                        if (StringExtKt.isNotNullOrEmpty(t2.LIZIZ)) {
                            String str = t2.LIZ;
                            String str2 = t2.LIZIZ;
                            Intrinsics.checkNotNull(str2);
                            map.put(str, str2);
                        }
                    }
                }
                if (map != null) {
                    try {
                        Result.m1866constructorimpl(jSONObject2.put("search_query_dislike", FormatExtensionKtKt.toJSONObject(map)));
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com1.cli.fee47", "gcliex", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final C09AI LJIIIIZZ() {
        return FeedOptionDialogCommentAdImpl.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC20013713Ci LJIIIZ() {
        return AdModelServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC215167192k LJIILIIL() {
        return C890603Th.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC1570150qqw LJIILL() {
        return C1570050qqm.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final C197U LJIILLIIL() {
        return new C197U() { // from class: X.197T
            @Override // X.C197U
            public final PendantModule LIZJ() {
                return new PendantModule();
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [X.197S] */
            @Override // X.C197U
            public final C197S LIZLLL(C929070aAw params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return new C197Q(params.LIZ) { // from class: X.197S
                    public final Function1<Integer, Unit> j;

                    @Override // X.C197Q, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        Intrinsics.checkNotNullParameter(onClick, "onClick");
                        this.j = onClick;
                        new C14DB(true, onClick);
                    }
                };
            }

            @Override // X.C197U
            public final SlidesProgressDecoratorModule LJ(ViewGroup viewGroup) {
                if (viewGroup == null) {
                    return null;
                }
                return new SlidesProgressDecoratorModule(viewGroup);
            }

            @Override // X.C197U
            public final AdFeedPhotoComponent LJFF(Object obj) {
                if (obj instanceof InterfaceC1659530tB6) {
                    return new AdFeedPhotoComponent((InterfaceC1659530tB6) obj);
                }
                return null;
            }

            @Override // X.C197U
            public final AdNativeCardModule LJI(C1673080tWx params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return new AdNativeCardModule(params.LIZ);
            }

            @Override // X.C197U
            public final AdFeedbackManager LIZIZ(C197V params) {
                Intrinsics.checkNotNullParameter(params, "params");
                ViewStub viewStub = params.LIZIZ;
                if (viewStub != null) {
                    return new AdFeedbackManager(params.LIZ, viewStub, params.LIZJ, params.LIZLLL);
                }
                return null;
            }

            @Override // X.C197U
            public final C192Y LIZ(C215161192e params) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(params, "params");
                ViewStub viewStub = params.LJII;
                if (viewStub != null) {
                    viewStub.setLayoutResource(R.layout.__res_0x7f0d1e00);
                    try {
                        if (viewStub.getContext() instanceof Activity) {
                            IAdViewPreloadService iAdViewPreloadServiceLJ = AdViewPreloadServiceImpl.LJ();
                            Context context = viewStub.getContext();
                            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                            View viewLIZJ = iAdViewPreloadServiceLJ.LIZJ((Activity) context, viewStub);
                            Intrinsics.checkNotNull(viewLIZJ, "null cannot be cast to non-null type android.view.ViewGroup");
                            objCreateFailure = (ViewGroup) viewLIZJ;
                        } else {
                            View viewInflate = viewStub.inflate();
                            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                            objCreateFailure = (ViewGroup) viewInflate;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.se.adv10", "cadmasv", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                        View viewInflate2 = viewStub.inflate();
                        Intrinsics.checkNotNull(viewInflate2, "null cannot be cast to non-null type android.view.ViewGroup");
                        objCreateFailure = (ViewGroup) viewInflate2;
                    }
                    return new C192Y((ViewGroup) objCreateFailure);
                }
                return null;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC1572460quf LJIIZILJ() {
        return new InterfaceC1572460quf() { // from class: X.19AR
            @Override // X.InterfaceC1572460quf
            public final boolean LIZ(FragmentActivity activity) {
                boolean z;
                Intrinsics.checkNotNullParameter(activity, "activity");
                boolean zIsAtLeast = activity.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED);
                C788130Up6.LIZ.getClass();
                InterfaceC1005800cAh interfaceC1005800cAh = (InterfaceC1005800cAh) C788130Up6.LJFF(InterfaceC1005800cAh.class, activity);
                if (interfaceC1005800cAh != null && interfaceC1005800cAh.isUnderRecommendFeed() && !MainActivityTabServiceImpl.LJI().LJFF(activity)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!zIsAtLeast || !z) {
                    return false;
                }
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC930380aD3 LJIJI() {
        return UnShowAdMobHelper.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final C13E0 LJJIFFI() {
        return new C13E0() { // from class: X.13Eg
            @Override // X.C13E0
            public final void LIZ() {
                if (!PitayaRefactoringAB.LIZ()) {
                    if (FeedDolphinRerankRefactoringV2.LIZ()) {
                        AwemeAdPitayaRefactorService awemeAdPitayaRefactorService = AwemeAdPitayaRefactorService.LIZ;
                        FeedAsyncFetchAdStrategy.LJ().LIZ();
                    } else {
                        AwemeAdRankPitayaService awemeAdRankPitayaService = AwemeAdRankPitayaService.LIZ;
                        if (awemeAdRankPitayaService.LJIIIIZZ().LJIIJ() || awemeAdRankPitayaService.LJIIIIZZ().LJIIJJI()) {
                            Observable.create(new ObservableOnSubscribe() { // from class: X.13Eh
                                @Override // io.reactivex.ObservableOnSubscribe
                                public final void subscribe(final ObservableEmitter<C780460Ucj> emitter) {
                                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                                    SmartClientManager smartClientManager = SmartClientManager.INSTANCE;
                                    String strLJJII = AwemeAdRankPitayaService.LIZ.LJIIIIZZ().LJJII();
                                    if (strLJJII == null) {
                                        strLJJII = "";
                                    }
                                    String str = AwemeAdRankPitayaService.LJIIIIZZ;
                                    str.toString();
                                    smartClientManager.runPackageByBusinessName(strLJJII, "", new SmartClientPackageExtraParam(str, null, null), new SmartClientTaskResultCallback() { // from class: X.0V7B
                                        @Override // com.bytedance.aweme.smart_client_api.SmartClientTaskResultCallback
                                        public final void onTaskResult(String str2, int i, String str3, List<SmartClientPackageBuffer> list, JSONObject jSONObject) {
                                            if (i == 0) {
                                                emitter.onNext(new C780460Ucj(str2, i, str3, list, jSONObject));
                                            }
                                        }
                                    });
                                }
                            }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).doOnError(new AConsumerS127S0100000_40((Function1) AFLambdaS383S0000000_25.get$arr$(286), 17)).subscribe(new AConsumerS127S0100000_40((Function1) AFLambdaS380S0000000_22.get$arr$(145), 17));
                            SmartClientManager smartClientManager = SmartClientManager.INSTANCE;
                            String strLJJII = awemeAdRankPitayaService.LJIIIIZZ().LJJII();
                            if (strLJJII == null) {
                                strLJJII = "";
                            }
                            smartClientManager.registerAttributeProvider(strLJJII, AFLambdaS398S0000000_40.get$arr$(24));
                            PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).registerApplogRunEventCallback(awemeAdRankPitayaService.LJIIIIZZ().LJJII(), new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeAdRankPitayaService$onPitayaPluginInstall$2
                                @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                                public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                                    Lazy lazy = PitayaPipelineThread.LIZ;
                                    PitayaPipelineThread.LIZ(new ALambdaS151S0110000_40(z, pTYTaskData, 0));
                                }
                            });
                        }
                    }
                }
                SplashAdServices.LJFF().LIZ();
                AdFeatureServiceImpl.LJ().LIZIZ();
                AdFeatureDelegate.LIZ.LIZ();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC1293300jeP LJJIIJ() {
        return LogAdGapInteractiveUtils.a;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC20021313Fg<Aweme> LJJIJIIJI() {
        return AwemeAdRankPitayaService.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC20022313Fq LJJIJIIJIL() {
        return SimilarPipelineDelegate.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC1183840gnr LJJIJLIJ() {
        return AdHARService.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC1232480i4J LJJIL() {
        return CommerceFeedRankDelegateWrapper.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC1293360jeV LJJIZ() {
        return RecentFeedRecorderService.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final C13HQ LJJJ() {
        return new C13HQ() { // from class: X.13HC
            @Override // X.C13HQ
            public final boolean LIZ() {
                return ((Boolean) ReleaseSimilarAdComponentSetting.LIZ.getValue()).booleanValue();
            }

            @Override // X.C13HQ
            public final List<Object> getLynxBehaviors() {
                return CollectionsKt__CollectionsKt.mutableListOf(new Behavior() { // from class: X.13Hk
                    @Override // com.lynx.tasm.behavior.Behavior
                    public final LynxUI<?> createUI(LynxContext context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return new LynxSharedVideoView(context);
                    }
                });
            }

            @Override // X.C13HQ
            public final boolean LJ() {
                AsyncRequestSimilarAdParams asyncRequestSimilarAdParamsLIZLLL = AdPitayaReRankClientAb.LIZ().LIZ().LIZLLL();
                if (asyncRequestSimilarAdParamsLIZLLL == null || asyncRequestSimilarAdParamsLIZLLL.getAsyncGetAdType() != 2) {
                    return false;
                }
                return true;
            }

            @Override // X.C13HQ
            public final int LJFF() {
                AsyncRequestSimilarAdParams asyncRequestSimilarAdParamsLIZLLL = AdPitayaReRankClientAb.LIZ().LIZ().LIZLLL();
                if (asyncRequestSimilarAdParamsLIZLLL != null) {
                    return asyncRequestSimilarAdParamsLIZLLL.getSimilarAdGap();
                }
                return -1;
            }

            @Override // X.C13HQ
            public final SimilarAdFeedComponent LIZLLL(C146D provider) {
                Intrinsics.checkNotNullParameter(provider, "provider");
                return new SimilarAdFeedComponent(provider);
            }

            @Override // X.C13HQ
            public final void LJII(BaseAdFeedComponent baseAdFeedComponent) {
                SimilarAdFeedComponent similarAdFeedComponent;
                if ((baseAdFeedComponent instanceof SimilarAdFeedComponent) && (similarAdFeedComponent = (SimilarAdFeedComponent) baseAdFeedComponent) != null) {
                    long jCurrentTimeMillis = -1;
                    if (similarAdFeedComponent.W != -1) {
                        jCurrentTimeMillis = System.currentTimeMillis() - similarAdFeedComponent.W;
                    }
                    similarAdFeedComponent.LJJLIIIJJIZ("preload_result", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", 1), TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis))));
                }
            }

            @Override // X.C13HQ
            public final void LJI(BaseAdFeedComponent baseAdFeedComponent) {
                SimilarAdFeedComponent similarAdFeedComponent;
                SimilarAdGapType similarAdGapType;
                SimilarAdGapType similarAdGapType2;
                SimilarAdGapType similarAdGapType3;
                SimilarAdStatus asyncSimilarStatus;
                SimilarAdStatus asyncSimilarStatus2 = null;
                if ((baseAdFeedComponent instanceof SimilarAdFeedComponent) && (similarAdFeedComponent = (SimilarAdFeedComponent) baseAdFeedComponent) != null) {
                    similarAdFeedComponent.T = true;
                    long jCurrentTimeMillis = -1;
                    if (similarAdFeedComponent.W != -1) {
                        jCurrentTimeMillis = System.currentTimeMillis() - similarAdFeedComponent.W;
                    }
                    similarAdFeedComponent.LJJLIIIJJIZ("preload_result", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", 0), TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis))));
                    SimilarAdInfo similarAdInfoLJJLIIIJL = similarAdFeedComponent.LJJLIIIJL();
                    if (similarAdInfoLJJLIIIJL != null) {
                        similarAdGapType = similarAdInfoLJJLIIIJL.getSimilarAdGapType();
                    } else {
                        similarAdGapType = null;
                    }
                    if (similarAdGapType != SimilarAdGapType.GAP_N) {
                        SimilarAdInfo similarAdInfoLJJLIIIJL2 = similarAdFeedComponent.LJJLIIIJL();
                        if (similarAdInfoLJJLIIIJL2 != null) {
                            similarAdGapType3 = similarAdInfoLJJLIIIJL2.getSimilarAdGapType();
                        } else {
                            similarAdGapType3 = null;
                        }
                        if (similarAdGapType3 == SimilarAdGapType.GAP_0) {
                            SimilarAdInfo similarAdInfoLJJLIIIJL3 = similarAdFeedComponent.LJJLIIIJL();
                            if (similarAdInfoLJJLIIIJL3 != null) {
                                asyncSimilarStatus = similarAdInfoLJJLIIIJL3.getAsyncSimilarStatus();
                            } else {
                                asyncSimilarStatus = null;
                            }
                            if (asyncSimilarStatus != SimilarAdStatus.GAP_0_SUCCESS) {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("on render success: type ");
                    SimilarAdInfo similarAdInfoLJJLIIIJL4 = similarAdFeedComponent.LJJLIIIJL();
                    if (similarAdInfoLJJLIIIJL4 != null) {
                        similarAdGapType2 = similarAdInfoLJJLIIIJL4.getSimilarAdGapType();
                    } else {
                        similarAdGapType2 = null;
                    }
                    sb.append(similarAdGapType2);
                    sb.append(", status: ");
                    SimilarAdInfo similarAdInfoLJJLIIIJL5 = similarAdFeedComponent.LJJLIIIJL();
                    if (similarAdInfoLJJLIIIJL5 != null) {
                        asyncSimilarStatus2 = similarAdInfoLJJLIIIJL5.getAsyncSimilarStatus();
                    }
                    sb.append(asyncSimilarStatus2);
                    StringBuilderCache.release(sb);
                    similarAdFeedComponent.LJJLIIIJLLLLLLLZ();
                }
            }

            @Override // X.C13HQ
            public final void LIZJ(BaseAdFeedComponent baseAdFeedComponent, C191Z c191z) {
                SimilarAdFeedComponent similarAdFeedComponent;
                if ((baseAdFeedComponent instanceof SimilarAdFeedComponent) && (similarAdFeedComponent = (SimilarAdFeedComponent) baseAdFeedComponent) != null) {
                    if (!(c191z instanceof C191Z)) {
                        c191z = null;
                    }
                    similarAdFeedComponent.A = c191z;
                    similarAdFeedComponent.LJJIIZ();
                }
            }

            @Override // X.C13HQ
            public final void LIZIZ(BaseAdFeedComponent baseAdFeedComponent, Object lokiComponent) {
                SimilarAdFeedComponent similarAdFeedComponent;
                String string;
                String creativeIdStr;
                String creativeIdStr2;
                String creativeIdStr3;
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                if ((baseAdFeedComponent instanceof SimilarAdFeedComponent) && (similarAdFeedComponent = (SimilarAdFeedComponent) baseAdFeedComponent) != null) {
                    similarAdFeedComponent.W = System.currentTimeMillis();
                    similarAdFeedComponent.LJJLIIIJJIZ("preload_start", null);
                    if (lokiComponent instanceof InterfaceC21510018zv) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(SimilarAdFeedComponent.v1);
                        sb.append(" onStartLoad; similarAdInfo: ");
                        SimilarAdInfo similarAdInfoLJJLIIIJL = similarAdFeedComponent.LJJLIIIJL();
                        if (similarAdInfoLJJLIIIJL == null || (string = similarAdInfoLJJLIIIJL.toString()) == null) {
                            string = "null";
                        }
                        sb.append(string);
                        StringBuilderCache.release(sb);
                        SimilarAdInfo similarAdInfoLJJLIIIJL2 = similarAdFeedComponent.LJJLIIIJL();
                        if (similarAdInfoLJJLIIIJL2 != null) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            SimilarAdModel similarAdModel = similarAdInfoLJJLIIIJL2.getSimilarAdModel();
                            SimilarAdGapType similarAdGapType = similarAdInfoLJJLIIIJL2.getSimilarAdGapType();
                            SimilarAdGapType similarAdGapType2 = SimilarAdGapType.GAP_0;
                            String str = "";
                            if (similarAdGapType == similarAdGapType2 && similarAdInfoLJJLIIIJL2.getAsyncSimilarStatus() == SimilarAdStatus.NONE) {
                                linkedHashMap.put("need_animation", Boolean.TRUE);
                                linkedHashMap.put("auto_animation", Boolean.FALSE);
                                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(similarAdFeedComponent.a.getAweme());
                                if (awemeRawAdLIZIZ != null && (creativeIdStr3 = awemeRawAdLIZIZ.getCreativeIdStr()) != null) {
                                    str = creativeIdStr3;
                                }
                                linkedHashMap.put("similar_ad_cid", str);
                                ((InterfaceC21510018zv) lokiComponent).setGlobalProps(linkedHashMap);
                                similarAdFeedComponent.S = true;
                                return;
                            }
                            if (similarAdInfoLJJLIIIJL2.getSimilarAdGapType() == similarAdGapType2 && similarAdInfoLJJLIIIJL2.getAsyncSimilarStatus() == SimilarAdStatus.GAP_0_SUCCESS && similarAdModel != null) {
                                Boolean bool = Boolean.TRUE;
                                linkedHashMap.put("need_animation", bool);
                                linkedHashMap.put("auto_animation", bool);
                                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(similarAdFeedComponent.a.getAweme());
                                if (awemeRawAdLIZIZ2 != null && (creativeIdStr2 = awemeRawAdLIZIZ2.getCreativeIdStr()) != null) {
                                    str = creativeIdStr2;
                                }
                                linkedHashMap.put("similar_ad_cid", str);
                                linkedHashMap.put("similar_ad_data", similarAdModel.getMaterials());
                                ((InterfaceC21510018zv) lokiComponent).setGlobalProps(linkedHashMap);
                                similarAdFeedComponent.S = true;
                                return;
                            }
                            if (similarAdInfoLJJLIIIJL2.getSimilarAdGapType() != SimilarAdGapType.GAP_N || similarAdModel == null) {
                                return;
                            }
                            Boolean bool2 = Boolean.FALSE;
                            linkedHashMap.put("need_animation", bool2);
                            linkedHashMap.put("auto_animation", bool2);
                            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(similarAdFeedComponent.a.getAweme());
                            if (awemeRawAdLIZIZ3 != null && (creativeIdStr = awemeRawAdLIZIZ3.getCreativeIdStr()) != null) {
                                str = creativeIdStr;
                            }
                            linkedHashMap.put("similar_ad_cid", str);
                            linkedHashMap.put("similar_ad_data", similarAdModel.getMaterials());
                            ((InterfaceC21510018zv) lokiComponent).setGlobalProps(linkedHashMap);
                            similarAdFeedComponent.S = true;
                        }
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC976940bQ9 LJJJIL() {
        return AdFeedbackManagerV3.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final boolean LJJJJLI() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC1259800imN LJJJJZ() {
        return new InterfaceC1259800imN() { // from class: X.0imM
            @Override // X.InterfaceC1259800imN
            public final void LIZ(VibrationMaterial vibrationMaterial) {
                UrlModel urlModelLIZ;
                try {
                    VibratorAdModel.RetrofitApi retrofitApi = VibratorAdModel.LIZ;
                    if (vibrationMaterial != null) {
                        urlModelLIZ = vibrationMaterial.LIZ();
                    } else {
                        urlModelLIZ = null;
                    }
                    VibratorAdModel.LIZ(urlModelLIZ, null, null);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.f.vib5.vib6", "previb2d", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final C09DQ LJIJJLI() {
        return new C09DQ() { // from class: X.0tlO
            public QUIManager LIZ;
            public AdVideoRootModule LIZIZ;

            @Override // X.C09DQ
            public final C08NI LIZJ() {
                QUIManager qUIManager = this.LIZ;
                if (qUIManager != null) {
                    return (C08NI) C09CR.LIZ(qUIManager, C08NI.class);
                }
                return null;
            }

            @Override // X.C09DQ
            public final void hide() throws JSONException {
                QUIManager qUIManager = this.LIZ;
                if (qUIManager != null) {
                    qUIManager.unbind(AdVideoRootModule.class);
                }
                this.LIZ = null;
            }

            @Override // X.C09DQ
            public final void LIZ(Aweme aweme) throws JSONException {
                QUIManager qUIManager;
                C08NI c08ni;
                QArchLiveData<Integer> qArchLiveData;
                if (aweme == null) {
                    QUIManager qUIManager2 = this.LIZ;
                    if (qUIManager2 != null && (c08ni = (C08NI) C09CR.LIZ(qUIManager2, C08NI.class)) != null && (qArchLiveData = c08ni.c) != null) {
                        qArchLiveData.setValue(0);
                    }
                    QUIManager qUIManager3 = this.LIZ;
                    if (qUIManager3 != null) {
                        qUIManager3.unbind(AdVideoRootModule.class);
                        return;
                    }
                    return;
                }
                LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
                String aid = aweme.getAid();
                if (aid == null) {
                    aid = "";
                }
                C1682040tlP c1682040tlP = new C1682040tlP(lVideoBriefStruct, aid);
                if (this.LIZIZ != null && (qUIManager = this.LIZ) != null) {
                    qUIManager.bind(AdVideoRootModule.class, c1682040tlP);
                }
            }

            @Override // X.C09DQ
            public final void LIZIZ(LifecycleOwner lifecycleOwner, View view) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                if (view == null) {
                    return;
                }
                if (this.LIZIZ == null) {
                    this.LIZIZ = new AdVideoRootModule(lifecycleOwner, view);
                }
                QUIManager qUIManager = new QUIManager();
                this.LIZ = qUIManager;
                AdVideoRootModule adVideoRootModule = this.LIZIZ;
                if (adVideoRootModule != null) {
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    qUIManager.init((QUIModule) adVideoRootModule, context, true);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC1271790j5i LJIL() {
        return new InterfaceC1271790j5i() { // from class: X.0XcA
            @Override // X.InterfaceC1271790j5i
            public final String getId() {
                return "AD_INTERCEPTOR";
            }

            @Override // X.InterfaceC1271790j5i
            public final void LIZJ(C112J context, Trigger trigger) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(trigger, "trigger");
            }

            public static boolean LJ(FragmentActivity fragmentActivity, String str) {
                VideoItemParams videoItemParams;
                Aweme aweme;
                if (fragmentActivity == null || !((List) CommerceAlertInterceptStrategy.LIZIZ.getValue()).contains(str)) {
                    return false;
                }
                Object objTryGetCurVideoItemParams = CommonFeedServiceImpl.LJJJ().tryGetCurVideoItemParams(fragmentActivity);
                if (!(objTryGetCurVideoItemParams instanceof VideoItemParams) || (videoItemParams = (VideoItemParams) objTryGetCurVideoItemParams) == null || videoItemParams.getPageType() != 0 || (aweme = videoItemParams.getAweme()) == null || !aweme.isAd()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1271790j5i
            public final boolean LIZLLL(C112J context, String id, Trigger trigger, AbstractC19823412aT condition) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                Intrinsics.checkNotNullParameter(condition, "condition");
                return LJ(context.LIZJ(), id);
            }

            @Override // X.InterfaceC1271790j5i
            public final Map<String, String> LIZIZ(C112J context, String id, int i, Trigger trigger, AbstractC19823412aT condition) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                Intrinsics.checkNotNullParameter(condition, "condition");
                if (LJ(context.LIZJ(), id)) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, "ad"));
                }
                return null;
            }

            @Override // X.InterfaceC1271790j5i
            public final boolean LIZ(C112J context, String id, int i, Trigger trigger, AbstractC19823412aT condition, C856490Xc4 interceptorHandler) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                Intrinsics.checkNotNullParameter(condition, "condition");
                Intrinsics.checkNotNullParameter(interceptorHandler, "interceptorHandler");
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC2205301BCr LJJIII() {
        return new C2AdOuterDelegate();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC1293500jej LJJJI() {
        return new InterfaceC1293500jej() { // from class: X.148u
            @Override // X.InterfaceC1293500jej
            public final void LIZ() {
            }

            @Override // X.InterfaceC1293500jej
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1293500jej
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1293500jej
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1293500jej
            public final void LJ(C13F5 fragmentPanel) {
                Intrinsics.checkNotNullParameter(fragmentPanel, "fragmentPanel");
            }

            @Override // X.InterfaceC1293500jej
            public final void LJFF() {
            }

            @Override // X.InterfaceC1293500jej
            public final void LJI() {
            }

            @Override // X.InterfaceC1293500jej
            public final void LJII() {
            }

            @Override // X.InterfaceC1293500jej
            public final void onPlaying() {
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC1072330du0 LJJJJIZL() {
        return new C2AdInnerDelegate();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC1259470ilq LJJJJJL() {
        return new InterfaceC1259470ilq() { // from class: X.14CD
            @Override // X.InterfaceC1259470ilq
            public final void LIZ(List<Aweme> list) {
                int size;
                C193J.LIZIZ.getClass();
                if (list == null || list.isEmpty() || list.size() - 1 < 0) {
                    return;
                }
                while (true) {
                    int i = size - 1;
                    Aweme aweme = list.get(size);
                    if (aweme != null && aweme.isAd()) {
                        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                        if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getHideIfExists() == 1 && awemeRawAdLIZIZ.isAppAd()) {
                            AppContextManager appContextManager = AppContextManager.INSTANCE;
                            if (ToolUtils.isInstalledApp(appContextManager.getApplicationContext(), awemeRawAdLIZIZ.getPackageName())) {
                                FeedRawAdLogServiceImpl.LJLLI().onRawAdHideAppEvent(appContextManager.getApplicationContext(), awemeRawAdLIZIZ, "feed_download_ad");
                                list.remove(size);
                                C938320aPr.LIZIZ.LIZJ(13, aweme);
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    if (i >= 0) {
                        size = i;
                    } else {
                        return;
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC951840alf LJIJ() {
        if (FeedDolphinRerankRefactoringV2.LIZ()) {
            return AwemeAdPitayaRefactorService.LIZ;
        }
        return AwemeAdRankPitayaService.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC20022213Fp LJJJJL() {
        CandidateAwemeManagerV2 candidateAwemeManagerV2 = CandidateAwemeManagerV2.LIZ;
        if (!CandidateAwemeManagerV2.LIZJ()) {
            return CandidateAwemeManager.LIZ;
        }
        return candidateAwemeManagerV2;
    }

    public static ICommercializeFeedService LJJJJZI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommercializeFeedService.class, false);
        if (serviceFromMap != null) {
            return (ICommercializeFeedService) serviceFromMap;
        }
        return LJJJLIIL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final void LIZIZ(boolean z) {
        this.LIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final void LJ(AwemeRawAd awemeRawAd) {
        C1032370crY.LIZIZ(awemeRawAd);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final JSONObject LJJIJIL(Aweme aweme) {
        return C192H.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC2205381BCz LJJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C2DislikePanel(context);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final IMannorDownloadHandler LJJII(IJsAppDownloadManager jsDownloadManager) {
        Intrinsics.checkNotNullParameter(jsDownloadManager, "jsDownloadManager");
        return new C1IW5(jsDownloadManager);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final boolean LJJIIJZLJL(AwemeRawAd awemeRawAd) {
        C193J.LIZIZ.getClass();
        return C193J.LJ(awemeRawAd);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC1561150qcQ LJJIIZ(C1561420qcr config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new AwemeAdPreloadConfigService(config);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final boolean LJJIJ(C21417318ky c21417318ky) {
        return !Intrinsics.areEqual(C21417818l3.LIZ(c21417318ky), "");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final void LJII(Context context) {
        if (context == null) {
            return;
        }
        C773620UGf.LIZ.getClass();
        C773620UGf.LIZIZ = KevaSpAopHook.getSharedPreferences(context, "ad_feedback_long_press", 0).getBoolean("ad_feedback_long_press_guide_has_show", false) ? 1 : 0;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final boolean LJIIL(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        AlbumAdInfo albumAdInfo;
        AlbumAdScene albumAdScene;
        if (aweme == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || (albumAdInfo = albumInfoStruct.adInfo) == null || (albumAdScene = albumAdInfo.adBefore) == null || !albumAdScene.open || albumAdScene.skipAdType != 0) {
            return false;
        }
        C145S.LIZ.getClass();
        if (!Intrinsics.areEqual(C145S.LIZ().LIZLLL, aweme.getAid())) {
            C145Q c145qLIZ = C145S.LIZ();
            String str = "";
            c145qLIZ.LIZLLL = "";
            c145qLIZ.LJFF = false;
            c145qLIZ.LJ = null;
            c145qLIZ.LJI = 0;
            c145qLIZ.LJII = 0;
            c145qLIZ.LJIIIIZZ = 0;
            c145qLIZ.LJIIIZ = 0;
            c145qLIZ.LJIIJ = 0;
            c145qLIZ.LJIIJJI = 0L;
            c145qLIZ.LJIIL = false;
            C145Q c145qLIZ2 = C145S.LIZ();
            String aid = aweme.getAid();
            if (aid != null) {
                str = aid;
            }
            c145qLIZ2.LIZLLL = str;
        }
        if (C145S.LIZ().LJFF) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final void LIZ(C1663620tHh groupPresenter, C1662890tGW vhContext) {
        Intrinsics.checkNotNullParameter(groupPresenter, "groupPresenter");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        groupPresenter.LIZ(new HorizonAdPhotosDetailVHPresenter(vhContext));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC951870ali LJI(ViewStub viewStub, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        viewStub.setLayoutResource(R.layout.__res_0x7f0d1f7b);
        View viewInflate = viewStub.inflate();
        if (viewInflate instanceof Ads4AdsDualButtonView) {
            return (Ads4AdsDualButtonView) viewInflate;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC951890alk LJIJJ(ViewStub viewStub, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        viewStub.setLayoutResource(R.layout.__res_0x7f0d1f7c);
        KeyEvent.Callback callbackInflate = viewStub.inflate();
        if (callbackInflate instanceof InterfaceC951890alk) {
            return (InterfaceC951890alk) callbackInflate;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final boolean LJJJJLL(Aweme aweme, String str) {
        if (Intrinsics.areEqual("others_homepage", str) && aweme != null && aweme.isAd() && aweme.isLive()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final C193T LJIILJJIL(Context context, LinearLayout introContainer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(introContainer, "introContainer");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, (int) UIUtils.sp2px(context, 52.0f));
        layoutParams.leftMargin = (int) UIUtils.dip2Px(context, 10.0f);
        layoutParams.bottomMargin = (int) UIUtils.dip2Px(context, 8.0f);
        C193K c193k = new C193K(context);
        c193k.setVisibility(8);
        introContainer.addView(c193k, 0, layoutParams);
        return c193k;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final C0LN9 LJIIJ(final Fragment fragment, final FeedParam feedParam) {
        String eventType;
        String eventType2;
        String eventType3;
        C791302wG c791302wG;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (feedParam != null) {
            eventType = feedParam.getEventType();
        } else {
            eventType = null;
        }
        if (Intrinsics.areEqual("others_homepage", eventType)) {
            Bundle arguments = fragment.getArguments();
            if (arguments == null || arguments.getInt("is_sharing_profile_user", 0) == 0) {
                return null;
            }
            return new AbstractC21622219cv(fragment, feedParam) { // from class: X.19ct
                public String LJIJ;
                public int LJIJI;
                public int LJIJJ;
                public int LJIJJLI;
                public int LJIL;
                public boolean LJJ;
                public int LJJI;
                public int LJJIFFI;
                public final Lazy LJJII;

                @Override // X.AbstractC21622219cv
                public final String LJ() {
                    return "aweme_personal_page_inflow";
                }

                @Override // X.AbstractC21622219cv
                public final boolean LJIIL() {
                    return FeedDetailAdSetting.LIZ().LIZJ();
                }

                @Override // X.AbstractC21622219cv
                public final int LJI() {
                    C21622519cy c21622519cy = (C21622519cy) OtherFeedDetailAdRequestCountExp.LIZIZ.getValue();
                    if (c21622519cy != null) {
                        return c21622519cy.LIZIZ();
                    }
                    return 12;
                }

                @Override // X.AbstractC21622219cv
                public final int LJII() {
                    C21622519cy c21622519cy = (C21622519cy) OtherFeedDetailAdRequestCountExp.LIZIZ.getValue();
                    if (c21622519cy != null) {
                        return c21622519cy.LIZJ();
                    }
                    return 20;
                }

                @Override // X.AbstractC21622219cv
                public final boolean LJIIJJI() {
                    String eventType4;
                    FeedParam feedParam2 = this.LIZIZ;
                    if (feedParam2 != null) {
                        eventType4 = feedParam2.getEventType();
                    } else {
                        eventType4 = null;
                    }
                    return Intrinsics.areEqual("others_homepage", eventType4);
                }

                @Override // X.AbstractC21622219cv, X.C0LN9
                public final void close() {
                    super.close();
                    int i = this.LJIJJ + 1;
                    this.LJIJJ = i;
                    if (i > ((Keva) this.LJJII.getValue()).getInt("session_id", 0)) {
                        ((Keva) this.LJJII.getValue()).storeInt("session_id", this.LJIJJ);
                    }
                    C1007470cDO c1007470cDO = new C1007470cDO();
                    c1007470cDO.LIZ(this.LJIJI, "show_rank");
                    c1007470cDO.LIZ(this.LJIJJ, "session_id");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("others_video_exit", c1007470cDO.LIZ, "com.ss.android.ugc.aweme.ad.feed.detail.OtherFeedDetailAdHandler", "com.ss.android.ugc.aweme.ad.feed.detail.OtherFeedDetailAdHandler", "close", "()V", "0");
                }

                @Override // X.AbstractC21622219cv
                public final JSONObject LJIIIIZZ() throws JSONException {
                    String feedsAwemeId;
                    String aid;
                    int size;
                    FeedParam feedParam2 = this.LIZIZ;
                    String previousPage = null;
                    if (feedParam2 != null) {
                        feedsAwemeId = feedParam2.getFeedsAwemeId();
                    } else {
                        feedsAwemeId = null;
                    }
                    FeedParam feedParam3 = this.LIZIZ;
                    if (feedParam3 != null) {
                        aid = feedParam3.getAid();
                    } else {
                        aid = null;
                    }
                    JSONArray jSONArray = new JSONArray();
                    if (feedsAwemeId != null && feedsAwemeId.length() > 0) {
                        jSONArray.put(feedsAwemeId);
                    }
                    if (aid != null && aid.length() > 0) {
                        jSONArray.put(aid);
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("is_followed", this.LJJIFFI);
                    jSONObject.put("entrance_ids", jSONArray);
                    FeedParam feedParam4 = this.LIZIZ;
                    if (feedParam4 != null) {
                        previousPage = feedParam4.getPreviousPage();
                    }
                    jSONObject.put("entrance_type", previousPage);
                    jSONObject.put("user_relation", this.LJJI);
                    List<Aweme> list = this.LJI;
                    if (list != null && (size = list.size()) > 0) {
                        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((this.LJIIJ - 1) - 5, 0);
                        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost((this.LJIIJ - 1) + 5, size - 1);
                        JSONArray jSONArray2 = new JSONArray();
                        if (iCoerceAtLeast <= iCoerceAtMost) {
                            while (true) {
                                jSONArray2.put(list.get(iCoerceAtLeast).getAid());
                                if (iCoerceAtLeast == iCoerceAtMost) {
                                    break;
                                }
                                iCoerceAtLeast++;
                            }
                        }
                        jSONObject.put("enter_ids", jSONArray2);
                    }
                    return jSONObject;
                }

                @Override // X.AbstractC21622219cv
                public final void LJIIJ(List<Aweme> list) {
                    if (list != null && !list.isEmpty()) {
                        this.LJIIIZ = list.get(0).getSecAuthorUid();
                        this.LJIJ = list.get(0).getAuthorUid();
                        this.LJII = 1;
                    }
                }

                @Override // X.AbstractC21622219cv
                public final void LJIILJJIL(int i) {
                    String aid;
                    String logExtra;
                    if (i == this.LJIJJLI) {
                        return;
                    }
                    if (this.LJJ) {
                        this.LJIJJ = ((Keva) this.LJJII.getValue()).getInt("session_id", 0);
                    }
                    if (this.LJJ) {
                        this.LJIJI = 0;
                        this.LJIJJLI = i;
                    } else {
                        this.LJIJJLI = i;
                        if (this.LJIL > i) {
                            this.LJIJI--;
                        } else {
                            this.LJIJI++;
                        }
                    }
                    this.LJIL = i;
                    C1007470cDO c1007470cDO = new C1007470cDO();
                    c1007470cDO.LIZ(this.LJIJI, "show_rank");
                    c1007470cDO.LIZ(this.LJIJJ, "session_id");
                    List<Aweme> list = this.LJI;
                    if (list != null && i >= 0 && i < list.size()) {
                        Aweme aweme = list.get(i);
                        if (aweme.isAd()) {
                            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                            if (awemeRawAdLIZIZ != null) {
                                aid = awemeRawAdLIZIZ.getCreativeIdStr();
                            } else {
                                aid = null;
                            }
                        } else {
                            aid = aweme.getAid();
                        }
                        String authorUid = this.LJIJ;
                        if (authorUid == null) {
                            authorUid = aweme.getAuthorUid();
                        }
                        c1007470cDO.LJFF("author_id", authorUid);
                        c1007470cDO.LIZ(aweme.isAd() ? 1 : 0, "is_ad");
                        String str = "";
                        if (aid == null) {
                            aid = "";
                        }
                        c1007470cDO.LIZLLL("id", aid);
                        if (aweme.isAd()) {
                            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                            if (awemeRawAdLIZIZ2 != null && (logExtra = awemeRawAdLIZIZ2.getLogExtra()) != null) {
                                str = logExtra;
                            }
                            c1007470cDO.LIZLLL("log_extra", str);
                        }
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("others_video_play", c1007470cDO.LIZ, "com.ss.android.ugc.aweme.ad.feed.detail.OtherFeedDetailAdHandler", "com.ss.android.ugc.aweme.ad.feed.detail.OtherFeedDetailAdHandler", "logVideoShow", "(I)V", "0");
                    this.LJJ = false;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fragment, feedParam);
                    Intrinsics.checkNotNullParameter(fragment, "mFragment");
                    this.LJIJJLI = -1;
                    this.LJIL = -1;
                    this.LJJ = true;
                    this.LJJII = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(156));
                }

                @Override // X.AbstractC21622219cv, X.C0LN9
                public final void LIZ(List<Aweme> list, boolean z) {
                    boolean z2;
                    int i;
                    if (list != null && !list.isEmpty()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (!z2) {
                        User author = list.get(0).getAuthor();
                        if (author != null && C19315810an.LIZIZ(author)) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        this.LJJIFFI = i;
                        User author2 = list.get(0).getAuthor();
                        if (author2 != null) {
                            if (C19315810an.LIZJ(author2)) {
                                this.LJJI = 1;
                            } else if (C19315810an.LIZIZ(author2)) {
                                this.LJJI = 3;
                                this.LJJIFFI = 1;
                            } else if (C19315810an.LJIIJ(author2)) {
                                this.LJJI = 2;
                            }
                        }
                    }
                    super.LIZ(list, z);
                    if (this.LJIIJ != -1 && this.LJI != null && this.LJII == 1 && LJIIJJI() && LJIIL()) {
                        if (DetailAdUpdateSlotOpt.LIZ() != 1 && DetailAdUpdateSlotOpt.LIZ() != 3) {
                            z = true;
                        }
                        AbstractC21622219cv.LJIILL(this, z, false, 2);
                    }
                }
            };
        }
        if (feedParam != null) {
            eventType2 = feedParam.getEventType();
        } else {
            eventType2 = null;
        }
        if (Intrinsics.areEqual("compilation_play", eventType2)) {
            return new AbstractC21622219cv(fragment, feedParam) { // from class: X.19cu
                @Override // X.AbstractC21622219cv
                public final String LJ() {
                    return "aweme_aggregated_page_inflow";
                }

                @Override // X.AbstractC21622219cv
                public final int LJFF() {
                    return 2;
                }

                @Override // X.AbstractC21622219cv
                public final int LJI() {
                    return 15;
                }

                @Override // X.AbstractC21622219cv
                public final int LJII() {
                    return 15;
                }

                @Override // X.AbstractC21622219cv
                public final boolean LJIIJJI() {
                    String eventType4;
                    FeedParam feedParam2 = this.LIZIZ;
                    if (feedParam2 != null) {
                        eventType4 = feedParam2.getEventType();
                    } else {
                        eventType4 = null;
                    }
                    return Intrinsics.areEqual(eventType4, "compilation_play");
                }

                @Override // X.AbstractC21622219cv, X.C0LN9
                public final void LIZIZ(C0LNZ c0lnz) {
                    this.LJFF = new WeakReference<>(c0lnz);
                }

                @Override // X.AbstractC21622219cv
                public final void LJIIJ(List<Aweme> list) {
                    ActivityResultCaller activityResultCaller = this.LIZJ;
                    if (activityResultCaller instanceof InterfaceC1699590uDi) {
                        this.LJII = ((InterfaceC1699590uDi) activityResultCaller).ba();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fragment, feedParam);
                    Intrinsics.checkNotNullParameter(fragment, "mFragment");
                }
            };
        }
        if (feedParam != null) {
            eventType3 = feedParam.getEventType();
        } else {
            eventType3 = null;
        }
        if (!Intrinsics.areEqual("playlet", eventType3) || !((Boolean) PlayletAdInsertExp.LIZ.getValue()).booleanValue() || ((c791302wG = (C791302wG) PlayletInsertAdStrategyExp.LIZIZ.getValue()) != null && c791302wG.LIZ())) {
            return null;
        }
        return new PlayletAdHandler(fragment, feedParam);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final void LJJIIZI(Context context, Aweme aweme) {
        List<CommerceConfigData> commerceConfigDataList = aweme.getCommerceConfigDataList();
        if (!CollectionUtils.isEmpty(commerceConfigDataList)) {
            Intrinsics.checkNotNull(commerceConfigDataList);
            for (CommerceConfigData commerceConfigData : commerceConfigDataList) {
                if (commerceConfigData.getType() == 14) {
                    try {
                        C215293197g.LIZIZ.LJJJJZ().LIZ((VibrationMaterial) commerceConfigData.getData(VibrationMaterial.class));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.se.com180", "previb1add", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        }
        C21393218h5.LIZ.getClass();
        if (context != null) {
            String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            C21393218h5.LIZJ(context, aweme, absolutePath, "40071");
        }
        IAdSummerChargeService.LIZ.getClass();
        IAdSummerChargeService value = IAdSummerChargeService.Companion.LIZIZ.getValue();
        if (value != null) {
            value.LIZ(aweme, "40071");
        }
        TwistInfo twistInfoLIZJ = C21354018al.LIZJ(aweme);
        if (twistInfoLIZJ != null) {
            C21354018al.LIZ(aweme, C21353818aj.LIZ(FormatExtensionKtKt.toJSONObject(twistInfoLIZJ)));
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final void LJFF(Context context, FeedItemList feedItemList) {
        boolean z;
        List<Aweme> items;
        String str;
        Object objCreateFailure;
        AdAlphaVideoResource adAlphaVideoResourceLJIIIIZZ;
        AdAlphaVideoResource adAlphaVideoResourceLJIIIIZZ2;
        AwemeRawAd awemeRawAdLIZIZ;
        FeedPlayableModel feedPlayable;
        Integer playablePreRenderGap;
        int iIntValue;
        int i;
        Aweme aweme;
        String aid;
        AwemeRawAd awemeRawAdLIZIZ2;
        InteractiveVideoInfo interactiveVideoInfo;
        List<UrlSectionInfo> alphaVideoModel;
        AwemeRawAd awemeRawAdLIZIZ3;
        FeedPlayableModel feedPlayable2;
        List<UrlSectionInfo> alphaVideoModel2;
        if (feedItemList == null) {
            return;
        }
        IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
        if (iAdLandPagePreloadServiceLJIILL != null) {
            iAdLandPagePreloadServiceLJIILL.LIZLLL();
            PreloadAdWebHelper.LIZ.LJIIJ(feedItemList.getItems());
        }
        List<Aweme> items2 = feedItemList.getItems();
        if (items2 != null && !items2.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            for (Aweme aweme2 : items2) {
                if (aweme2 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && awemeRawAdLIZIZ3.isFeedPlayable() && (feedPlayable2 = awemeRawAdLIZIZ3.getFeedPlayable()) != null && (alphaVideoModel2 = feedPlayable2.getAlphaVideoModel()) != null) {
                    C411150FxW.LIZ(alphaVideoModel2, aweme2.getGroupId(), awemeRawAdLIZIZ3);
                }
            }
            for (Aweme aweme3 : items2) {
                if (aweme3 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && awemeRawAdLIZIZ2.isInteractiveVideo() && (interactiveVideoInfo = awemeRawAdLIZIZ2.getInteractiveVideoInfo()) != null && (alphaVideoModel = interactiveVideoInfo.getAlphaVideoModel()) != null) {
                    C411150FxW.LIZ(alphaVideoModel, aweme3.getGroupId(), awemeRawAdLIZIZ2);
                }
            }
            if (((Boolean) FeedPlayablePreRenderGapSettings.LIZ.getValue()).booleanValue()) {
                int i2 = 0;
                for (Object obj : items2) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Aweme aweme4 = (Aweme) obj;
                    if (aweme4 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme4)) != null && awemeRawAdLIZIZ.isFeedPlayable() && (feedPlayable = awemeRawAdLIZIZ.getFeedPlayable()) != null && (playablePreRenderGap = feedPlayable.getPlayablePreRenderGap()) != null && (iIntValue = playablePreRenderGap.intValue()) > 1 && (i = i2 - iIntValue) >= 0 && i <= items2.size() - 1 && (aweme = items2.get(i)) != null && (aid = aweme.getAid()) != null) {
                        C411150FxW.LIZ.put(aid, aweme4);
                    }
                    i2 = i3;
                }
            }
        }
        IAdFeed3dVideoService.LIZ.getClass();
        IAdFeed3dVideoService iAdFeed3dVideoServiceLIZ = IAdFeed3dVideoService.Companion.LIZ();
        if (iAdFeed3dVideoServiceLIZ != null) {
            if (feedItemList.getItems() != null) {
                List<Aweme> items3 = feedItemList.getItems();
                Intrinsics.checkNotNull(items3);
                for (Aweme aweme5 : items3) {
                    if (CommonAdDataBaseUtils.LJIIIIZZ(aweme5) != null && (adAlphaVideoResourceLJIIIIZZ2 = CommonAdDataBaseUtils.LJIIIIZZ(aweme5)) != null && adAlphaVideoResourceLJIIIIZZ2.getFeed3dResources() != null) {
                        String groupId = aweme5.getGroupId();
                        UrlModel feed3dResources = adAlphaVideoResourceLJIIIIZZ2.getFeed3dResources();
                        Intrinsics.checkNotNull(feed3dResources);
                        iAdFeed3dVideoServiceLIZ.LIZ(groupId, feed3dResources.getUrlList());
                    }
                }
            }
            if (feedItemList.getPreloadAds() != null) {
                List<Aweme> preloadAds = feedItemList.getPreloadAds();
                Intrinsics.checkNotNull(preloadAds);
                for (Aweme aweme6 : preloadAds) {
                    if (CommonAdDataBaseUtils.LJIIIIZZ(aweme6) != null && (adAlphaVideoResourceLJIIIIZZ = CommonAdDataBaseUtils.LJIIIIZZ(aweme6)) != null && adAlphaVideoResourceLJIIIIZZ.getFeed3dResources() != null) {
                        String groupId2 = aweme6.getGroupId();
                        UrlModel feed3dResources2 = adAlphaVideoResourceLJIIIIZZ.getFeed3dResources();
                        Intrinsics.checkNotNull(feed3dResources2);
                        iAdFeed3dVideoServiceLIZ.LIZ(groupId2, feed3dResources2.getUrlList());
                    }
                }
            }
        }
        List<Aweme> items4 = feedItemList.getItems();
        if (items4 != null) {
            for (Aweme aweme7 : items4) {
                TwistInfo twistInfoLIZJ = C21354018al.LIZJ(aweme7);
                if (twistInfoLIZJ != null) {
                    C21354018al.LIZ(aweme7, C21353818aj.LIZ(FormatExtensionKtKt.toJSONObject(twistInfoLIZJ)));
                }
                C21393218h5.LIZ.getClass();
                if (context != null) {
                    String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    C21393218h5.LIZJ(context, aweme7, absolutePath, "40001");
                }
                IAdSummerChargeService.LIZ.getClass();
                IAdSummerChargeService value = IAdSummerChargeService.Companion.LIZIZ.getValue();
                if (value != null) {
                    value.LIZ(aweme7, "40001");
                }
                if (aweme7.isAd() && (str = aweme7.itemPitayaParam) != null && str.length() > 0) {
                    try {
                        String str2 = aweme7.itemPitayaParam;
                        if (str2 == null) {
                            str2 = "";
                        }
                        aweme7.itemPitayaParamJson = new JSONObject(str2);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.se.com180", "ofeiterec3", "java/lang/Exception", ProfileManager.VERSION);
                        AdALogHelper.LIZLLL("CommercializeFeedServiceImpl", "parse itemPitayaParam error", e);
                    }
                    if (aweme7.itemPitayaParamJson == null) {
                        try {
                            String str3 = aweme7.extraInfo;
                            if (str3 == null) {
                                str3 = "{}";
                            }
                            objCreateFailure = new JSONObject(new JSONObject(str3).optString("item_pitaya_param"));
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.se.com180", "ofeiterec3", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        aweme7.itemPitayaParamJson = (JSONObject) objCreateFailure;
                    }
                }
            }
        }
        AdComponentMonitorLogService.LJ().LIZ(feedItemList.getItems());
        feedItemList.isEnableReRank();
        feedItemList.getItems();
        IFeedAdTraceLogService iFeedAdTraceLogServiceLJ = FeedAdTraceLogServiceImpl.LJ();
        if (iFeedAdTraceLogServiceLJ != null) {
            List<Aweme> items5 = feedItemList.getItems();
            Intrinsics.checkNotNull(items5);
            iFeedAdTraceLogServiceLJ.LIZ(items5);
            iFeedAdTraceLogServiceLJ.LIZLLL(feedItemList.getItems());
        }
        if (AdLandPageServiceImpl.LIZ() != null && (items = feedItemList.getItems()) != null && !items.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            List<Aweme> items6 = feedItemList.getItems();
            Intrinsics.checkNotNull(items6);
            for (Aweme aweme8 : items6) {
                if (aweme8 != null && AwemeRawAdExtensions.LIZIZ(aweme8) != null) {
                    arrayList.add(AwemeRawAdExtensions.LIZIZ(aweme8));
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final AwemeAdStatus LJJ(int i, int i2, String str) {
        ListenableFuture<AwemeAdStatus> douplusShopUrl;
        try {
            DouplusEcpApi.RealApi realApi = DouplusEcpApi.LIZ;
            if (realApi != null && (douplusShopUrl = realApi.getDouplusShopUrl(str, i, i2)) != null) {
                return douplusShopUrl.get();
            }
            return null;
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ra.api.dou55", "gdou4sho1ur", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0098 A[PHI: r2
      0x0098: PHI (r2v4 java.lang.String) = (r2v0 java.lang.String), (r2v5 java.lang.String) binds: [B:13:0x0024, B:23:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0099 A[PHI: r1
      0x0099: PHI (r1v6 java.lang.String) = (r1v5 java.lang.String), (r1v2 java.lang.String), (r1v7 java.lang.String) binds: [B:39:0x0098, B:15:0x0027, B:19:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009c A[PHI: r2
      0x009c: PHI (r2v3 java.lang.String) = (r2v0 java.lang.String), (r2v5 java.lang.String) binds: [B:11:0x0021, B:23:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a2 A[FALL_THROUGH, PHI: r2
      0x00a2: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v5 java.lang.String), (r2v6 java.lang.String) binds: [B:7:0x001a, B:23:0x003b, B:43:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIJL(android.content.Context r18, com.ss.android.ugc.aweme.feed.model.Aweme r19, int r20) {
        /*
            r17 = this;
            java.lang.String r0 = "context"
            r5 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r4 = 0
            r6 = r19
            if (r6 == 0) goto La4
            boolean r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LJIIJ(r6)
            if (r0 == 0) goto La4
            r0 = 2
            r14 = 1
            java.lang.String r2 = "title"
            java.lang.String r3 = "draw_ad"
            r12 = r20
            if (r12 == r14) goto La2
            java.lang.String r1 = "button"
            if (r12 == r0) goto L3f
            r0 = 4
            if (r12 == r0) goto L9c
            r0 = 5
            if (r12 == r0) goto L98
            r0 = 6
            if (r12 == r0) goto L99
            r0 = 35
            java.lang.String r1 = "name"
            if (r12 == r0) goto L9d
            r0 = 36
            if (r12 == r0) goto L99
            r0 = 77
            java.lang.String r1 = ""
            if (r12 == r0) goto L3f
            java.lang.String r2 = "photo"
            switch(r12) {
                case 71: goto L98;
                case 72: goto L9c;
                case 73: goto La2;
                case 74: goto La0;
                default: goto L3e;
            }
        L3e:
            r3 = r1
        L3f:
            int r0 = X.C1672940tWj.LIZ
            com.ss.android.ugc.aweme.feed.model.ImageProductData r2 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJ(r0, r6)
            if (r2 == 0) goto La4
            X.0qkm r13 = new X.0qkm
            r10 = 0
            r13.<init>(r3, r1, r4, r10)
            com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService r4 = com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService.LIZ()
            com.ss.android.ugc.aweme.feed.model.wechat.WeChatMiniAppInfo r7 = r2.LJ()
            java.lang.String r8 = r2.LIZJ()
            java.lang.String r9 = r2.LIZ()
            com.ss.android.ugc.aweme.commercialize.model.NativeSiteConfig r0 = r2.LIZIZ()
            if (r0 == 0) goto L67
            java.lang.String r10 = r0.getLynxScheme()
        L67:
            java.lang.String r11 = r2.LIZLLL()
            r15 = 0
            r16 = r15
            boolean r0 = r4.LJJIJIIJIL(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            if (r0 == 0) goto La4
            if (r12 == r14) goto L89
            r0 = 2
            if (r12 != r0) goto L87
            com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService r0 = com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl.LJLLI()
            r0.LJIJJ(r5, r6, r1)
            com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService r0 = com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl.LJLLI()
            r0.LJJIJ(r5, r6)
        L87:
            r0 = 1
            return r0
        L89:
            com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService r0 = com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl.LJLLI()
            r0.LJIJJ(r5, r6, r1)
            com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService r0 = com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl.LJLLI()
            r0.LJIJI(r5, r6)
            goto L87
        L98:
            r1 = r2
        L99:
            java.lang.String r3 = "comment_end_ad"
            goto L3f
        L9c:
            r1 = r2
        L9d:
            java.lang.String r3 = "comment_first_ad"
            goto L3f
        La0:
            java.lang.String r2 = "link"
        La2:
            r1 = r2
            goto L3f
        La4:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl.LJJIJL(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, int):boolean");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final void LJIIJJI(Context context, Aweme aweme, int i, C195J c195j) {
        FragmentActivity fragmentActivity;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            FeedTopComplianceDialogFragment.Companion.getClass();
            if (FeedTopComplianceDialogFragment.complianceUserSelect == 1) {
                C1573630qwY c1573630qwY = new C1573630qwY(1, i, 1);
                C1573670qwc.LIZ(context, aweme, c1573630qwY);
                if (c195j != null) {
                    C1673830tYA<Boolean> c1673830tYA = c195j.o;
                    if (c1673830tYA != null) {
                        c1673830tYA.setValue(Boolean.FALSE);
                    }
                    C1673830tYA<C1573630qwY> c1673830tYA2 = c195j.f4491t;
                    if (c1673830tYA2 != null) {
                        c1673830tYA2.postValue(c1573630qwY);
                        return;
                    }
                    return;
                }
                return;
            }
            FeedTopComplianceDialogFragment feedTopComplianceDialogFragment = new FeedTopComplianceDialogFragment();
            feedTopComplianceDialogFragment.setAweme(aweme);
            feedTopComplianceDialogFragment.setClickFrom(i);
            feedTopComplianceDialogFragment.setV1CardVM(c195j);
            feedTopComplianceDialogFragment.show(fragmentActivity.getSupportFragmentManager(), "feed_top_dialog");
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final void LJJJJJ(Aweme aweme, ViewGroup viewGroup, Context context, String str) throws Throwable {
        if (aweme != null && aweme.isAd()) {
            if (viewGroup != null) {
                if (Intrinsics.areEqual(str, "others_homepage") && context != null && FeedDetailAdSetting.LIZ().LJ() == 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                    viewGroup.setVisibility(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2252, viewGroup, true);
                    ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.arrow);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.tv_tips);
                    String strLIZIZ = FeedDetailAdSetting.LIZ().LIZIZ();
                    if (strLIZIZ == null) {
                        strLIZIZ = "";
                    }
                    textView.setText(strLIZIZ);
                    imageView.setColorFilter(-1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS16S0200000_2(aweme, context, 394));
                    return;
                }
            } else {
                return;
            }
        } else if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJ(com.ss.android.ugc.aweme.feed.model.AwemeRawAd r15, android.view.ViewGroup r16, android.content.Context r17, final X.AnonymousClass1930 r18) {
        /*
            r14 = this;
            java.lang.String r0 = "callback"
            r10 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r11 = r17
            if (r11 != 0) goto Lc
            return
        Lc:
            if (r15 != 0) goto Lf
            return
        Lf:
            X.0UGf r0 = X.C773620UGf.LIZ
            r0.getClass()
            java.lang.String r9 = "context"
            boolean r0 = r15.showAdFeedbackMaskGuideEnable()
            r8 = 0
            r7 = 1
            if (r0 != r7) goto Le1
            r0 = 1
        L1f:
            java.lang.String r6 = "ad_feedback_long_press_guide_has_show"
            java.lang.String r4 = "ad_feedback_long_press"
            if (r0 == 0) goto L2c
            int r1 = X.C773620UGf.LIZIZ
            r0 = -1
            if (r1 == r0) goto L2d
            if (r1 != r7) goto Lb5
        L2c:
            return
        L2d:
            android.content.SharedPreferences r0 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r11, r4, r8)
            boolean r0 = r0.getBoolean(r6, r8)
            if (r0 == 0) goto Lb5
            r0 = r0 ^ 1
            if (r0 == 0) goto L2c
        L3b:
            X.197h r5 = new X.197h
            r0 = r16
            r5.<init>(r0, r11, r15)
            android.view.View r3 = r5.LJI
            if (r3 == 0) goto L54
            X.197o r2 = new X.197o
            r2.<init>()
            Y.ATListenerS217S0300000_44 r1 = new Y.ATListenerS217S0300000_44
            r0 = 1
            r1.<init>(r3, r5, r2, r0)
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(r3, r1)
        L54:
            android.view.View r0 = r5.LJFF
            if (r0 == 0) goto L5b
            r0.setVisibility(r8)
        L5b:
            com.ss.android.ugc.aweme.base.ui.AnimationImageView r1 = r5.LJII
            if (r1 == 0) goto L64
            java.lang.String r0 = "ad_feedback_images/"
            r1.setImageAssetsFolder(r0)
        L64:
            com.ss.android.ugc.aweme.base.ui.AnimationImageView r1 = r5.LJII
            if (r1 == 0) goto L6d
            java.lang.String r0 = "lottie_ad_feedback_long_press_guide.json"
            r1.setAnimation(r0)
        L6d:
            com.ss.android.ugc.aweme.base.ui.AnimationImageView r0 = r5.LJII
            if (r0 == 0) goto L74
            r0.loop(r7)
        L74:
            com.ss.android.ugc.aweme.base.ui.AnimationImageView r0 = r5.LJII
            if (r0 == 0) goto L7b
            r0.playAnimation()
        L7b:
            android.content.Context r0 = r5.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r9)
            android.content.SharedPreferences r0 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r0, r4, r8)
            android.content.SharedPreferences$Editor r0 = r0.edit()
            r0.putBoolean(r6, r7)
            r0.apply()
            X.C773620UGf.LIZIZ = r7
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r4 = r5.LIZJ
            com.ss.android.ugc.aweme.commercialize.log.IAdLogService r3 = com.ss.android.ugc.aweme.commercialize.log.AdLogService.LJI()
            r2 = 0
            java.lang.String r1 = "draw_ad"
            java.lang.String r0 = "othershow"
            X.12Zc r2 = r3.LJ(r1, r4, r0, r2)
            java.lang.String r1 = "refer"
            java.lang.String r0 = "guide_longpress"
            r2.LIZLLL(r0, r1)
            r2.LJIIIZ()
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r3 = r5.LIZLLL
            if (r3 == 0) goto L2c
            X.197p r2 = r5.LJ
            r0 = 6000(0x1770, double:2.9644E-320)
            r3.postDelayed(r2, r0)
            return
        Lb5:
            android.content.SharedPreferences r13 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r11, r4, r8)
            java.lang.String r12 = "ad_feedback_first_check_time"
            r2 = 0
            long r0 = r13.getLong(r12, r2)
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 != 0) goto Ld3
            long r0 = java.lang.System.currentTimeMillis()
            android.content.SharedPreferences$Editor r2 = r13.edit()
            r2.putLong(r12, r0)
            r2.apply()
        Ld3:
            long r12 = java.lang.System.currentTimeMillis()
            long r12 = r12 - r0
            r1 = 259200000(0xf731400, double:1.280618154E-315)
            int r0 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r0 <= 0) goto L2c
            goto L3b
        Le1:
            r0 = 0
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl.LJJJJ(com.ss.android.ugc.aweme.feed.model.AwemeRawAd, android.view.ViewGroup, android.content.Context, X.1930):void");
    }
}
