package com.ss.android.ugc.aweme.ml.impl.feed;

import X.AnonymousClass1367;
import X.C03W1;
import X.C1294080jff;
import X.C131R;
import X.C131T;
import X.C134Q;
import X.C19948512ue;
import X.C19951012v3;
import X.C19975512z0;
import X.C199875132g;
import X.C20010613Bd;
import X.InterfaceC1232230i3u;
import X.InterfaceC19936012sd;
import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.ab.FeedLoadMorePlan;
import com.ss.android.ugc.aweme.ml.ab.LoadMoreCheckOptExperiment;
import com.ss.android.ugc.aweme.ml.ab.OnePlaytimePredictRealConfig;
import com.ss.android.ugc.aweme.ml.ab.SmartFeedLoadMoreExperiment;
import com.ss.android.ugc.aweme.ml.ab.SmartFeedLoadMoreStrategyConfig;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.api.SmartFeedLoadMoreService;
import com.ss.android.ugc.aweme.ml.infra.BlockTimeConfigItem;
import com.ss.android.ugc.aweme.ml.infra.FeaturePlayTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.MlSdkConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSdkConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.IABParcelWrapperService;
import com.ss.android.ugc.aweme.video.preload.model.PreloadStrategyConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes36.dex */
public final class SmartFeedLoadMoreServiceImpl extends SmartFeedLoadMoreService implements InterfaceC19936012sd {

    /* renamed from: t, reason: collision with root package name */
    public static volatile SmartFeedLoadMoreServiceImpl f11316t;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f;
    public boolean g;
    public FeedLoadMorePlan h;
    public long i;
    public SmartFeedLoadMoreExperiment.SmartFeedLoadMoreMLModel j;
    public String k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11317m;
    public float n;
    public int o;
    public WeakReference<InterfaceC1232230i3u> p;
    public boolean r;
    public SmartService s;
    public final int a = 3;
    public final int b = 100;
    public int q = 100;

    public static SmartFeedLoadMoreServiceImpl LIZIZ() {
        if (f11316t == null) {
            synchronized (SmartFeedLoadMoreServiceImpl.class) {
                if (f11316t == null) {
                    f11316t = new SmartFeedLoadMoreServiceImpl();
                }
            }
        }
        return f11316t;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartFeedLoadMoreService, com.ss.android.ugc.aweme.ml.api.ISmartFeedLoadMoreService
    public final boolean loadMoreCheckOpt() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartFeedLoadMoreService
    public final void ensureEvaluatorAvailable() {
        SmartService smartService = this.s;
        if (smartService != null) {
            smartService.LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartFeedLoadMoreService
    public final boolean enable() {
        SmartService smartService = this.s;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartFeedLoadMoreService, com.ss.android.ugc.aweme.ml.api.ISmartFeedLoadMoreService
    public final PreloadStrategyConfig getLoadMorePreloadStrategyConfig() {
        FeedLoadMorePlan feedLoadMorePlan = this.h;
        if (feedLoadMorePlan != null && feedLoadMorePlan.getPreloadPlan() != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.i;
            Intrinsics.checkNotNull(this.h);
            if (jCurrentTimeMillis < r0.getPreloadDuration()) {
                FeedLoadMorePlan feedLoadMorePlan2 = this.h;
                Intrinsics.checkNotNull(feedLoadMorePlan2);
                return feedLoadMorePlan2.getPreloadPlan();
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartFeedLoadMoreService, com.ss.android.ugc.aweme.ml.api.ISmartFeedLoadMoreService
    public final int getLoadmoreBlockTimeResult() {
        List<BlockTimeConfigItem> blockTimeList;
        BlockTimeConfigItem blockTimeConfigItemLIZLLL;
        String label;
        Integer intOrNull;
        SmartFeedLoadMoreExperiment.SmartFeedLoadMoreMLModel smartFeedLoadMoreMLModel = this.j;
        if (smartFeedLoadMoreMLModel != null && (blockTimeList = smartFeedLoadMoreMLModel.getBlockTimeList()) != null && (blockTimeConfigItemLIZLLL = C19975512z0.LIZLLL(blockTimeList)) != null && (label = blockTimeConfigItemLIZLLL.getLabel()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(label)) != null) {
            return intOrNull.intValue();
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartFeedLoadMoreService, com.ss.android.ugc.aweme.ml.api.ISmartFeedLoadMoreService
    public final void checkAndInit() {
        C131T c131tLIZ;
        if (this.g) {
            return;
        }
        this.g = true;
        this.l = ((Boolean) LoadMoreCheckOptExperiment.LIZ.getValue()).booleanValue();
        if (!AnonymousClass1367.LIZ) {
            SmartFeedLoadMoreExperiment.SmartFeedLoadMoreMLModel smartFeedLoadMoreMLModel = (SmartFeedLoadMoreExperiment.SmartFeedLoadMoreMLModel) IABParcelWrapperService.CC.get().LIZIZ(false, SmartFeedLoadMoreExperiment.class, SmartFeedLoadMoreExperiment.SmartFeedLoadMoreMLModel.class, null);
            AnonymousClass1367.LIZIZ = smartFeedLoadMoreMLModel;
            if (smartFeedLoadMoreMLModel == null) {
                AnonymousClass1367.LIZIZ = (SmartFeedLoadMoreExperiment.SmartFeedLoadMoreMLModel) ABManager.getInstance().getValueSafely(true, "feed_load_more_ml", 31744, SmartFeedLoadMoreExperiment.SmartFeedLoadMoreMLModel.class, null);
            }
            SmartFeedLoadMoreExperiment.SmartFeedLoadMoreMLModel smartFeedLoadMoreMLModel2 = AnonymousClass1367.LIZIZ;
            if (smartFeedLoadMoreMLModel2 != null) {
                AnonymousClass1367.LJFF = smartFeedLoadMoreMLModel2.countWhenExecute;
                AnonymousClass1367.LIZJ = smartFeedLoadMoreMLModel2.runDelay;
                AnonymousClass1367.LIZLLL = smartFeedLoadMoreMLModel2.loadModelBefore;
                AnonymousClass1367.LJ = smartFeedLoadMoreMLModel2.skipCount;
                AnonymousClass1367.LJI = smartFeedLoadMoreMLModel2.modelExecuteConditions;
                AnonymousClass1367.LJII = smartFeedLoadMoreMLModel2.newFilters;
                AnonymousClass1367.LJIIIIZZ = smartFeedLoadMoreMLModel2.preloadTaskCondition;
                AnonymousClass1367.LJIIIZ = smartFeedLoadMoreMLModel2.predictAfter;
                AnonymousClass1367.LJIIJ = smartFeedLoadMoreMLModel2.useMTCFResult;
                AnonymousClass1367.LJIIJJI = smartFeedLoadMoreMLModel2.mtcfTaskName;
                AnonymousClass1367.LJIIL = smartFeedLoadMoreMLModel2.mtcfMultiOutput;
                AnonymousClass1367.LJIILIIL = smartFeedLoadMoreMLModel2.multiOutputThreshold;
                if (smartFeedLoadMoreMLModel2.getSdkConfig() == null) {
                    SmartSdkConfig smartSdkConfig = new SmartSdkConfig();
                    MlSdkConfig mlSdkConfig = new MlSdkConfig();
                    mlSdkConfig.setPackageUrl(AnonymousClass1367.LIZIZ.packageUrl);
                    smartSdkConfig.setMlSdkConfig(mlSdkConfig);
                    AnonymousClass1367.LIZIZ.setSdkConfig(smartSdkConfig);
                }
                if (AnonymousClass1367.LIZIZ.getFeatures() == null) {
                    FeaturePlayTypeConfig featurePlayTypeConfig = new FeaturePlayTypeConfig();
                    featurePlayTypeConfig.setEnable(true);
                    featurePlayTypeConfig.setRange(10);
                    featurePlayTypeConfig.setSubType("");
                    featurePlayTypeConfig.setRangeExcludeThis(true);
                    InputFeaturesConfig inputFeaturesConfig = new InputFeaturesConfig();
                    inputFeaturesConfig.setFTypePlay(featurePlayTypeConfig);
                    AnonymousClass1367.LIZIZ.setFeatures(inputFeaturesConfig);
                }
            }
            AnonymousClass1367.LIZ = true;
        }
        SmartFeedLoadMoreExperiment.SmartFeedLoadMoreMLModel smartFeedLoadMoreMLModel3 = AnonymousClass1367.LIZIZ;
        if (smartFeedLoadMoreMLModel3 == null) {
            return;
        }
        this.j = smartFeedLoadMoreMLModel3;
        String scene = smartFeedLoadMoreMLModel3.getScene();
        if (scene == null) {
            scene = "feed_load_more_ml";
        }
        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
        if (smartServiceLIZIZ == null) {
            return;
        }
        this.s = smartServiceLIZIZ;
        smartFeedLoadMoreMLModel3.setScene(scene);
        smartServiceLIZIZ.LJFF(smartFeedLoadMoreMLModel3.toSmartServiceConfig(scene));
        this.f11317m = smartFeedLoadMoreMLModel3.countWhenExecuteOpt;
        if (enable()) {
            SmartFeedLoadMoreExperiment.PreloadTaskCondition preloadTaskCondition = smartFeedLoadMoreMLModel3.preloadTaskCondition;
            if (preloadTaskCondition != null && preloadTaskCondition.activate) {
                MLCommonService.Companion.getClass();
                C03W1.LIZ.addCommonEventListener("feed_preload_finish", this);
            }
            OnePlaytimePredictRealConfig onePlaytimePredictRealConfig = smartFeedLoadMoreMLModel3.realConfig;
            if (onePlaytimePredictRealConfig != null && (c131tLIZ = C19951012v3.LIZ("feed_load_more_ml")) != null) {
                c131tLIZ.LJIIIIZZ(smartFeedLoadMoreMLModel3, new C131R(onePlaytimePredictRealConfig, smartFeedLoadMoreMLModel3));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartFeedLoadMoreService, com.ss.android.ugc.aweme.ml.api.ISmartFeedLoadMoreService
    public final boolean isSmartFeedLoadMoreScene(String str) {
        List<String> list;
        if (Intrinsics.areEqual("homepage_hot", str)) {
            return true;
        }
        SmartFeedLoadMoreExperiment.SmartFeedLoadMoreMLModel smartFeedLoadMoreMLModel = this.j;
        if (smartFeedLoadMoreMLModel != null && (list = smartFeedLoadMoreMLModel.moreScenes) != null) {
            return list.contains(str);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartFeedLoadMoreService, com.ss.android.ugc.aweme.ml.api.ISmartFeedLoadMoreService
    public final void setLoadMoreWhenPreloadFinishedCallback(InterfaceC1232230i3u callback) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(callback, "callback");
        SmartFeedLoadMoreExperiment.PreloadTaskCondition preloadTaskCondition = AnonymousClass1367.LJIIIIZZ;
        Boolean boolValueOf = null;
        if (preloadTaskCondition != null) {
            numValueOf = Integer.valueOf(preloadTaskCondition.countWhenExecute);
        } else {
            numValueOf = null;
        }
        SmartFeedLoadMoreExperiment.PreloadTaskCondition preloadTaskCondition2 = AnonymousClass1367.LJIIIIZZ;
        if (preloadTaskCondition2 != null) {
            boolValueOf = Boolean.valueOf(preloadTaskCondition2.activate);
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && numValueOf != null) {
            this.p = new WeakReference<>(callback);
        }
    }

    public static float LIZJ(SmartFeedLoadMoreExperiment.ExecuteCondition executeCondition) {
        long jCurrentTimeMillis;
        boolean z;
        SmartFeedLoadMoreService.Companion.getClass();
        if (SmartFeedLoadMoreService.debug) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        List<SmartFeedLoadMoreExperiment.NetSpeedConfig> list = executeCondition.netSpeedRange;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            String string = null;
            Object objLJFF = C134Q.b.LJFF("cur_speed", null);
            if (objLJFF != null) {
                string = objLJFF.toString();
            }
            for (SmartFeedLoadMoreExperiment.NetSpeedConfig netSpeedConfig : list) {
                int i = netSpeedConfig.max;
                int i2 = netSpeedConfig.min;
                if (string != null && Integer.parseInt(string) >= i2) {
                    if (i == -1) {
                        SmartFeedLoadMoreService.Companion.getClass();
                        if (SmartFeedLoadMoreService.debug) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("getActivateProba called costTotal:");
                            sb.append(jCurrentTimeMillis2);
                            StringBuilderCache.release(sb);
                        }
                        return netSpeedConfig.activateProba;
                    }
                    if (Integer.parseInt(string) < i) {
                        SmartFeedLoadMoreService.Companion.getClass();
                        if (SmartFeedLoadMoreService.debug) {
                            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("getActivateProba called costTotal:");
                            sb2.append(jCurrentTimeMillis3);
                            StringBuilderCache.release(sb2);
                        }
                        return netSpeedConfig.activateProba;
                    }
                }
            }
        }
        SmartFeedLoadMoreService.Companion.getClass();
        if (SmartFeedLoadMoreService.debug) {
            long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getActivateProba called costTotal:");
            sb3.append(jCurrentTimeMillis4);
            StringBuilderCache.release(sb3);
        }
        return executeCondition.activateProba;
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        Integer numValueOf;
        WeakReference<InterfaceC1232230i3u> weakReference;
        InterfaceC1232230i3u interfaceC1232230i3u;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "feed_preload_finish")) {
            SmartFeedLoadMoreExperiment.PreloadTaskCondition preloadTaskCondition = AnonymousClass1367.LJIIIIZZ;
            Boolean boolValueOf = null;
            if (preloadTaskCondition != null) {
                numValueOf = Integer.valueOf(preloadTaskCondition.countWhenExecute);
            } else {
                numValueOf = null;
            }
            SmartFeedLoadMoreExperiment.PreloadTaskCondition preloadTaskCondition2 = AnonymousClass1367.LJIIIIZZ;
            if (preloadTaskCondition2 != null) {
                boolValueOf = Boolean.valueOf(preloadTaskCondition2.activate);
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && numValueOf != null && numValueOf.intValue() >= this.q && (weakReference = this.p) != null && (interfaceC1232230i3u = weakReference.get()) != null) {
                interfaceC1232230i3u.LIZ(32, numValueOf.intValue(), true);
            }
        }
    }

    public final boolean LIZ(int i, int i2, boolean z) {
        long jCurrentTimeMillis;
        boolean z2;
        boolean z3 = false;
        this.r = false;
        if (i2 == i) {
            List<JsonObject> list = AnonymousClass1367.LJII;
            if (list != null && !list.isEmpty()) {
                SmartFeedLoadMoreService.Companion.getClass();
                if (SmartFeedLoadMoreService.debug) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                } else {
                    jCurrentTimeMillis = 0;
                }
                Iterator<JsonObject> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        JsonObject next = it.next();
                        Set<String> setKeySet = next.keySet();
                        Intrinsics.checkNotNull(setKeySet);
                        int i3 = 0;
                        boolean z4 = true;
                        for (Object obj : setKeySet) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            String str = (String) obj;
                            C134Q c134q = C134Q.b;
                            Intrinsics.checkNotNull(str);
                            String string = null;
                            Object objLJFF = c134q.LJFF(str, null);
                            if (objLJFF != null) {
                                string = objLJFF.toString();
                            }
                            JsonArray asJsonArray = next.getAsJsonArray(str);
                            if (string != null) {
                                if (asJsonArray.size() > 0) {
                                    int size = asJsonArray.size();
                                    for (int i5 = 0; i5 < size; i5++) {
                                        if (!TextUtils.equals(asJsonArray.get(i5).getAsString(), string)) {
                                        }
                                    }
                                    z4 = false;
                                }
                            } else {
                                z4 = false;
                            }
                            i3 = i4;
                        }
                        if (z4) {
                            z2 = true;
                            break;
                        }
                    } else {
                        z2 = false;
                        break;
                    }
                }
                SmartFeedLoadMoreService.Companion.getClass();
                if (SmartFeedLoadMoreService.debug) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("checkNewFilterSatisfied called costTotal:");
                    sb.append(jCurrentTimeMillis2);
                    StringBuilderCache.release(sb);
                }
                if (!z2) {
                    if (!z && AnonymousClass1367.LJIIIZ) {
                        z3 = true;
                    }
                    this.r = z3;
                    return z3;
                }
            }
            return true;
        }
        if (i2 != i + 1 && i2 != i + 2) {
            if (i2 >= i) {
                return false;
            }
            if ((!this.d && !this.f11317m) || i2 <= this.a) {
                return false;
            }
            boolean z5 = !z;
            this.r = z5;
            return z5;
        }
        if (!AnonymousClass1367.LIZLLL || AnonymousClass1367.LJIIJ || this.e) {
            return false;
        }
        this.e = true;
        final Ref.LongRef longRef = new Ref.LongRef();
        SmartFeedLoadMoreService.Companion.getClass();
        if (SmartFeedLoadMoreService.debug) {
            longRef.element = System.currentTimeMillis();
        }
        C20010613Bd.LIZJ(AnonymousClass1367.LIZJ, new Runnable() { // from class: X.1368
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jCurrentTimeMillis3;
                C136F c136f = SmartFeedLoadMoreService.Companion;
                c136f.getClass();
                boolean z6 = SmartFeedLoadMoreService.debug;
                if (z6) {
                    jCurrentTimeMillis3 = System.currentTimeMillis();
                } else {
                    jCurrentTimeMillis3 = 0;
                }
                this.a.ensureEvaluatorAvailable();
                c136f.getClass();
                if (z6) {
                    long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
                    long jCurrentTimeMillis5 = System.currentTimeMillis() - longRef.element;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("checkAndEnsureEvaluatorAvailable called cost:");
                    sb2.append(jCurrentTimeMillis4);
                    sb2.append(" costTotal:");
                    sb2.append(jCurrentTimeMillis5);
                    StringBuilderCache.release(sb2);
                }
            }
        });
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x013c  */
    @Override // com.ss.android.ugc.aweme.ml.api.SmartFeedLoadMoreService, com.ss.android.ugc.aweme.ml.api.ISmartFeedLoadMoreService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean needCheckLoadMore(int r13, int r14, com.ss.android.ugc.aweme.feed.model.Aweme r15) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.impl.feed.SmartFeedLoadMoreServiceImpl.needCheckLoadMore(int, int, com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartFeedLoadMoreService, com.ss.android.ugc.aweme.ml.api.ISmartFeedLoadMoreService
    public final void startSmartFeedLoadMoreJudge(final Aweme aweme, String str, final InterfaceC1232230i3u callback) {
        String nickname;
        SmartOutputData smartOutputDataLJI;
        Float value;
        String nickname2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (aweme != null && enable()) {
            this.k = aweme.getAid();
            this.c = true;
            this.d = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startSmartFeedLoadMoreJudge aid:");
            sb.append(aweme.getAid());
            sb.append('-');
            User author = aweme.getAuthor();
            String nickname3 = null;
            if (author != null) {
                nickname = author.getNickname();
            } else {
                nickname = null;
            }
            sb.append(nickname);
            sb.append(" useMTCFResult:");
            sb.append(AnonymousClass1367.LJIIJ);
            StringBuilderCache.release(sb);
            if (AnonymousClass1367.LJIIJ) {
                this.c = false;
                SmartService service = SmartServiceManager.Companion.instance().getService("smart_multi_task_client_feeds");
                if (service != null && service.enable()) {
                    List<SmartFeedLoadMoreExperiment.MultiOutputConfig> list = AnonymousClass1367.LJIIL;
                    if (list != null) {
                        int size = list.size();
                        float fFloatValue = 0.0f;
                        for (int i = 0; i < size; i++) {
                            String str2 = list.get(i).mtcfTaskName;
                            if (str2 != null) {
                                SmartOutputData smartOutputDataLJII = service.LJII();
                                if (smartOutputDataLJII != null && (smartOutputDataLJI = smartOutputDataLJII.LJI(str2)) != null && (value = smartOutputDataLJI.getValue()) != null) {
                                    fFloatValue += value.floatValue() * list.get(i).weight;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("startSmartFeedLoadMoreJudge aid:");
                                    sb2.append(aweme.getAid());
                                    sb2.append('-');
                                    User author2 = aweme.getAuthor();
                                    if (author2 != null) {
                                        nickname2 = author2.getNickname();
                                    } else {
                                        nickname2 = null;
                                    }
                                    sb2.append(nickname2);
                                    sb2.append(" outputName:");
                                    sb2.append(str2);
                                    sb2.append(" scoreValue:");
                                    sb2.append(value);
                                    StringBuilderCache.release(sb2);
                                } else {
                                    this.d = true;
                                    return;
                                }
                            } else {
                                this.d = true;
                                return;
                            }
                        }
                        LIZLLL(aweme, "", fFloatValue, callback);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("startSmartFeedLoadMoreJudge aid:");
                        sb3.append(aweme.getAid());
                        sb3.append('-');
                        User author3 = aweme.getAuthor();
                        if (author3 != null) {
                            nickname3 = author3.getNickname();
                        }
                        sb3.append(nickname3);
                        sb3.append(" use mtcf result");
                        StringBuilderCache.release(sb3);
                        return;
                    }
                    SmartOutputData smartOutputDataLJII2 = service.LJII();
                    if (smartOutputDataLJII2 != null) {
                        String mtcfTaskName = AnonymousClass1367.LJIIJJI;
                        Intrinsics.checkNotNullExpressionValue(mtcfTaskName, "mtcfTaskName");
                        SmartOutputData smartOutputDataLJI2 = smartOutputDataLJII2.LJI(mtcfTaskName);
                        if (smartOutputDataLJI2 != null) {
                            String label = smartOutputDataLJI2.getLabel();
                            Float value2 = smartOutputDataLJI2.getValue();
                            if (label != null && value2 != null) {
                                LIZLLL(aweme, label, value2.floatValue(), callback);
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("startSmartFeedLoadMoreJudge aid:");
                                sb4.append(aweme.getAid());
                                sb4.append('-');
                                User author4 = aweme.getAuthor();
                                if (author4 != null) {
                                    nickname3 = author4.getNickname();
                                }
                                sb4.append(nickname3);
                                sb4.append(" use mtcf result score:");
                                sb4.append(value2);
                                sb4.append(" label:");
                                sb4.append(label);
                                StringBuilderCache.release(sb4);
                                return;
                            }
                        }
                    }
                    this.d = true;
                    return;
                }
                this.d = true;
                return;
            }
            SmartInputData smartInputDataLJFF = C199875132g.LJFF(aweme, str);
            SmartService smartService = this.s;
            if (smartService != null) {
                smartService.LJIIJJI(AnonymousClass1367.LIZJ, smartInputDataLJFF, new SmartService.Callback() { // from class: X.1369
                    @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                    public final void onSmartResult(SmartOutputData smartOutputData) {
                        float fFloatValue2;
                        this.LIZ.c = false;
                        if (smartOutputData != null && smartOutputData.success() && smartOutputData.getLabel() != null) {
                            String label2 = smartOutputData.getLabel();
                            if (label2 == null) {
                                label2 = "";
                            }
                            Float value3 = smartOutputData.getValue();
                            if (value3 != null) {
                                fFloatValue2 = value3.floatValue();
                            } else {
                                fFloatValue2 = -1.0f;
                            }
                            this.LIZ.LIZLLL(aweme, label2, fFloatValue2, callback);
                            return;
                        }
                        this.LIZ.d = true;
                    }
                });
            }
        }
    }

    public final void LIZLLL(Aweme aweme, String label, float f, InterfaceC1232230i3u interfaceC1232230i3u) {
        long jCurrentTimeMillis;
        FeedLoadMorePlan planByIndex;
        List<BlockTimeConfigItem> blockTimeList;
        BlockTimeConfigItem blockTimeConfigItemLIZLLL;
        Float threshold;
        String nickname;
        List<BlockTimeConfigItem> blockTimeList2;
        BlockTimeConfigItem blockTimeConfigItemLIZLLL2;
        Float threshold2;
        String nickname2;
        int i;
        String nickname3;
        List<BlockTimeConfigItem> blockTimeList3;
        BlockTimeConfigItem blockTimeConfigItemLIZLLL3;
        Float threshold3;
        SmartFeedLoadMoreService.Companion.getClass();
        boolean z = SmartFeedLoadMoreService.debug;
        if (z) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        int i2 = AnonymousClass1367.LJFF;
        List<SmartFeedLoadMoreExperiment.ExecuteCondition> list = AnonymousClass1367.LJI;
        int i3 = 1;
        if (AnonymousClass1367.LJIIL != null) {
            float fFloatValue = AnonymousClass1367.LJIILIIL;
            SmartFeedLoadMoreExperiment.SmartFeedLoadMoreMLModel smartFeedLoadMoreMLModel = this.j;
            if (smartFeedLoadMoreMLModel != null && (blockTimeList3 = smartFeedLoadMoreMLModel.getBlockTimeList()) != null && (blockTimeConfigItemLIZLLL3 = C19975512z0.LIZLLL(blockTimeList3)) != null && (threshold3 = blockTimeConfigItemLIZLLL3.getThreshold()) != null) {
                fFloatValue = threshold3.floatValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getPlanAndLoadMore mtcfThreshold:");
                sb.append(fFloatValue);
                StringBuilderCache.release(sb);
            }
            if (fFloatValue > f) {
                i = 0;
            } else {
                i = 1;
            }
            if (list != null && (!list.isEmpty())) {
                i2 = list.get(this.o).executeCount;
            }
            C1294080jff.LIZ.getClass();
            SmartFeedLoadMoreStrategyConfig smartFeedLoadMoreStrategyConfigLIZ = C1294080jff.LIZ();
            if (smartFeedLoadMoreStrategyConfigLIZ != null) {
                planByIndex = smartFeedLoadMoreStrategyConfigLIZ.getPlanByIndex(i);
            } else {
                planByIndex = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getPlanAndLoadMore aid:");
            sb2.append(aweme.getAid());
            sb2.append('-');
            User author = aweme.getAuthor();
            if (author != null) {
                nickname3 = author.getNickname();
            } else {
                nickname3 = null;
            }
            sb2.append(nickname3);
            sb2.append(" multiOutputThreshold:");
            sb2.append(AnonymousClass1367.LJIILIIL);
            sb2.append(" out:");
            sb2.append(label);
            sb2.append(" score:");
            sb2.append(f);
            StringBuilderCache.release(sb2);
        } else if (!this.r && list != null && (!list.isEmpty())) {
            float fFloatValue2 = this.n;
            SmartFeedLoadMoreExperiment.SmartFeedLoadMoreMLModel smartFeedLoadMoreMLModel2 = this.j;
            if (smartFeedLoadMoreMLModel2 != null && (blockTimeList2 = smartFeedLoadMoreMLModel2.getBlockTimeList()) != null && (blockTimeConfigItemLIZLLL2 = C19975512z0.LIZLLL(blockTimeList2)) != null && (threshold2 = blockTimeConfigItemLIZLLL2.getThreshold()) != null) {
                fFloatValue2 = threshold2.floatValue();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("getPlanAndLoadMore conditionProb:");
                sb3.append(fFloatValue2);
                StringBuilderCache.release(sb3);
            }
            if (fFloatValue2 > f) {
                i3 = 0;
            }
            i2 = list.get(this.o).executeCount;
            C1294080jff.LIZ.getClass();
            SmartFeedLoadMoreStrategyConfig smartFeedLoadMoreStrategyConfigLIZ2 = C1294080jff.LIZ();
            if (smartFeedLoadMoreStrategyConfigLIZ2 != null) {
                planByIndex = smartFeedLoadMoreStrategyConfigLIZ2.getPlanByIndex(i3);
            } else {
                planByIndex = null;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("getPlanAndLoadMore aid:");
            sb4.append(aweme.getAid());
            sb4.append('-');
            User author2 = aweme.getAuthor();
            if (author2 != null) {
                nickname = author2.getNickname();
            } else {
                nickname = null;
            }
            sb4.append(nickname);
            sb4.append(" activateProba:");
            sb4.append(this.n);
            sb4.append(" out:");
            sb4.append(label);
            sb4.append(" score:");
            sb4.append(f);
            StringBuilderCache.release(sb4);
        } else {
            C1294080jff.LIZ.getClass();
            Intrinsics.checkNotNullParameter(label, "label");
            SmartFeedLoadMoreStrategyConfig smartFeedLoadMoreStrategyConfigLIZ3 = C1294080jff.LIZ();
            if (smartFeedLoadMoreStrategyConfigLIZ3 != null) {
                planByIndex = smartFeedLoadMoreStrategyConfigLIZ3.getPlan(label);
            } else {
                planByIndex = null;
            }
            SmartFeedLoadMoreExperiment.SmartFeedLoadMoreMLModel smartFeedLoadMoreMLModel3 = this.j;
            if (smartFeedLoadMoreMLModel3 != null && (blockTimeList = smartFeedLoadMoreMLModel3.getBlockTimeList()) != null && (blockTimeConfigItemLIZLLL = C19975512z0.LIZLLL(blockTimeList)) != null && (threshold = blockTimeConfigItemLIZLLL.getThreshold()) != null) {
                if (threshold.floatValue() > f) {
                    i3 = 0;
                }
                SmartFeedLoadMoreStrategyConfig smartFeedLoadMoreStrategyConfigLIZ4 = C1294080jff.LIZ();
                if (smartFeedLoadMoreStrategyConfigLIZ4 != null) {
                    planByIndex = smartFeedLoadMoreStrategyConfigLIZ4.getPlanByIndex(i3);
                } else {
                    planByIndex = null;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("getPlanAndLoadMore newPlan:");
                sb5.append(planByIndex);
                StringBuilderCache.release(sb5);
            }
        }
        this.h = planByIndex;
        this.i = System.currentTimeMillis();
        if (planByIndex != null) {
            interfaceC1232230i3u.LIZ(planByIndex.getDelay(), i2, planByIndex.getPreload());
        }
        if (z) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("getPlanAndLoadMore aid:");
            sb6.append(aweme.getAid());
            sb6.append('-');
            User author3 = aweme.getAuthor();
            if (author3 != null) {
                nickname2 = author3.getNickname();
            } else {
                nickname2 = null;
            }
            sb6.append(nickname2);
            sb6.append(" activateProba:");
            sb6.append(this.n);
            sb6.append(" out:");
            sb6.append(label);
            sb6.append(" score:");
            sb6.append(f);
            sb6.append(" outCost:");
            sb6.append(jCurrentTimeMillis2);
            sb6.append(" plan:");
            sb6.append(planByIndex);
            sb6.append(" countWhenExecute:");
            sb6.append(i2);
            StringBuilderCache.release(sb6);
        }
    }
}
