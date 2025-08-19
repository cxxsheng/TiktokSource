package com.ss.android.ugc.aweme.ml.impl.feed;

import X.AnonymousClass1362;
import X.AnonymousClass1363;
import X.AnonymousClass1365;
import X.C03W1;
import X.C131R;
import X.C131T;
import X.C136E;
import X.C1760140vnN;
import X.C19947612uV;
import X.C19948512ue;
import X.C19951012v3;
import X.C19975512z0;
import X.C199875132g;
import X.C20010613Bd;
import X.InterfaceC19936012sd;
import X.InterfaceC19956812vz;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.ab.OnePlaytimePredictRealConfig;
import com.ss.android.ugc.aweme.ml.ab.PreloadStrategyV2Config;
import com.ss.android.ugc.aweme.ml.ab.SmartPreloadExperiment;
import com.ss.android.ugc.aweme.ml.api.ISmartFeedPreloadResultListener;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.api.SmartFeedPreloadService;
import com.ss.android.ugc.aweme.ml.impl.feed.SmartFeedPreloadServiceImpl;
import com.ss.android.ugc.aweme.ml.infra.BlockTimeConfigItem;
import com.ss.android.ugc.aweme.ml.infra.FeaturePlayTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.MlSdkConfig;
import com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSdkConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.IABParcelWrapperService;
import com.ss.android.ugc.aweme.video.preload.model.PreloadStrategyConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes36.dex */
public final class SmartFeedPreloadServiceImpl extends SmartFeedPreloadService implements InterfaceC19936012sd {
    public static volatile SmartFeedPreloadServiceImpl n;
    public int a;
    public boolean b;
    public boolean c;
    public SmartService d;
    public int e;
    public long f;
    public boolean g;
    public SmartPreloadExperiment.SmartPreloadModel h;
    public boolean i;
    public String j;
    public float k;
    public final HashSet<ISmartFeedPreloadResultListener> l;

    /* renamed from: m, reason: collision with root package name */
    public final AnonymousClass1362 f11318m;

    public static SmartFeedPreloadServiceImpl LIZ() {
        if (n == null) {
            synchronized (SmartFeedPreloadServiceImpl.class) {
                if (n == null) {
                    n = new SmartFeedPreloadServiceImpl();
                }
            }
        }
        return n;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartFeedPreloadService, com.ss.android.ugc.aweme.ml.api.ISmartFeedPreloadService
    public final String getPredictLabelResult() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartFeedPreloadService
    public final float getPredictProbabilityResult() {
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartFeedPreloadService
    public final void ensureEvaluatorAvailable() {
        SmartService smartService = this.d;
        if (smartService != null) {
            smartService.LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartFeedPreloadService
    public final PreloadStrategyV2Config getSmartPreloadStrategyV2ExperimentValue() {
        return AnonymousClass1363.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartFeedPreloadService
    public final boolean enable() {
        SmartService smartService = this.d;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartFeedPreloadService, com.ss.android.ugc.aweme.ml.api.ISmartFeedPreloadService
    public final String getSmartPreloadStrategyV2ExperimentJsonString() {
        AnonymousClass1363.LIZ();
        if (AnonymousClass1363.LIZJ == null) {
            return null;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("smart_preload_strategy_v2", AnonymousClass1363.LIZJ);
        return jsonObject.toString();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1362] */
    public SmartFeedPreloadServiceImpl() {
        new LruCache(8);
        this.e = 2;
        this.j = "";
        this.k = -1.0f;
        this.l = new HashSet<>();
        this.f11318m = new InterfaceC19956812vz() { // from class: X.1362
            @Override // X.InterfaceC19956812vz
            public final void LJIIZILJ(SmartOutputData smartOutputData) {
                if (this.a.enable() && this.a.LIZIZ() && smartOutputData != null) {
                    String mtcfTaskName = AnonymousClass1365.LJII;
                    Intrinsics.checkNotNullExpressionValue(mtcfTaskName, "mtcfTaskName");
                    SmartOutputData smartOutputDataLJI = smartOutputData.LJI(mtcfTaskName);
                    if (smartOutputDataLJI != null && AnonymousClass1365.LJI) {
                        String label = smartOutputDataLJI.getLabel();
                        Float value = smartOutputDataLJI.getValue();
                        if (label != null && value != null) {
                            SmartFeedPreloadServiceImpl smartFeedPreloadServiceImpl = this.a;
                            smartFeedPreloadServiceImpl.j = label;
                            smartFeedPreloadServiceImpl.k = value.floatValue();
                            this.a.LIZJ(value.floatValue(), label);
                        } else {
                            SmartFeedPreloadServiceImpl smartFeedPreloadServiceImpl2 = this.a;
                            smartFeedPreloadServiceImpl2.j = "";
                            smartFeedPreloadServiceImpl2.k = -1.0f;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("sSmartMTCFResultListener called label:");
                        sb.append(label);
                        sb.append(" probability:");
                        sb.append(value);
                        StringBuilderCache.release(sb);
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartFeedPreloadService, com.ss.android.ugc.aweme.ml.api.ISmartFeedPreloadService
    public final List<PreloadStrategyConfig> getSmartPreloadStrategyExperimentValue() {
        if (!C136E.LIZ) {
            Object[] objArr = (Object[]) ABManager.getInstance().getValueSafely(true, "smart_preload_strategy", 31744, PreloadStrategyConfig[].class, null);
            if (objArr != null) {
                C136E.LIZIZ = Arrays.asList(objArr);
            }
            C136E.LIZ = true;
        }
        return C136E.LIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
    @Override // com.ss.android.ugc.aweme.ml.api.SmartFeedPreloadService, com.ss.android.ugc.aweme.ml.api.ISmartFeedPreloadService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.video.preload.model.PreloadStrategyConfig getCurrentSmartPreloadStrategyConfig() {
        /*
            r9 = this;
            r8 = 0
            X.136F r0 = com.ss.android.ugc.aweme.ml.api.SmartFeedLoadMoreService.Companion     // Catch: java.lang.Throwable -> L6d
            r0.getClass()     // Catch: java.lang.Throwable -> L6d
            X.136C r0 = X.C136C.LIZ     // Catch: java.lang.Throwable -> L6d
            r0.getClass()     // Catch: java.lang.Throwable -> L6d
            com.ss.android.ugc.aweme.ml.api.ISmartFeedLoadMoreService r0 = X.C136C.LIZIZ     // Catch: java.lang.Throwable -> L6d
            com.ss.android.ugc.aweme.video.preload.model.PreloadStrategyConfig r7 = r0.getLoadMorePreloadStrategyConfig()     // Catch: java.lang.Throwable -> L6d
            if (r7 == 0) goto L17
            r7.toString()     // Catch: java.lang.Throwable -> L6b
            return r7
        L17:
            java.lang.String r6 = r9.j     // Catch: java.lang.Throwable -> L6b
            boolean r0 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> L6b
            if (r0 != 0) goto L6a
            boolean r0 = r9.i     // Catch: java.lang.Throwable -> L6b
            if (r0 != 0) goto L6a
            com.ss.android.ugc.aweme.ml.ab.PreloadStrategyV2Config r1 = X.AnonymousClass1363.LIZ()     // Catch: java.lang.Throwable -> L6b
            if (r1 == 0) goto L65
            com.ss.android.ugc.aweme.video.preload.model.PreloadStrategyConfig[] r0 = r1.getPlans()     // Catch: java.lang.Throwable -> L6b
            if (r0 == 0) goto L65
            com.ss.android.ugc.aweme.video.preload.model.PreloadStrategyConfig[] r0 = r1.getPlans()     // Catch: java.lang.Throwable -> L6b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L6b
            int r0 = r0.length     // Catch: java.lang.Throwable -> L6b
            r5 = 0
            if (r0 == 0) goto L65
            com.ss.android.ugc.aweme.video.preload.model.PreloadStrategyConfig[] r4 = r1.getPlans()     // Catch: java.lang.Throwable -> L6b
            java.util.List r3 = r1.getLableIndexMapping()     // Catch: java.lang.Throwable -> L6b
            int r2 = r1.getDefaultIndex()     // Catch: java.lang.Throwable -> L6b
            if (r3 == 0) goto L60
            boolean r0 = kotlin.collections.CollectionsKt.contains(r3, r6)     // Catch: java.lang.Throwable -> L6b
            if (r0 == 0) goto L60
            int r1 = kotlin.collections.CollectionsKt.indexOf(r3, r6)     // Catch: java.lang.Throwable -> L6b
            if (r4 != 0) goto L5e
            com.ss.android.ugc.aweme.video.preload.model.PreloadStrategyConfig[] r0 = new com.ss.android.ugc.aweme.video.preload.model.PreloadStrategyConfig[r5]     // Catch: java.lang.Throwable -> L6b
        L56:
            int r0 = r0.length     // Catch: java.lang.Throwable -> L6b
            if (r1 >= r0) goto L60
            int r2 = kotlin.collections.CollectionsKt.indexOf(r3, r6)     // Catch: java.lang.Throwable -> L6b
            goto L60
        L5e:
            r0 = r4
            goto L56
        L60:
            if (r4 == 0) goto L66
            r8 = r4[r2]     // Catch: java.lang.Throwable -> L6b
            goto L66
        L65:
            r8 = r7
        L66:
            java.util.Objects.toString(r8)     // Catch: java.lang.Throwable -> L6d
            return r8
        L6a:
            return r7
        L6b:
            r4 = move-exception
            goto L6f
        L6d:
            r4 = move-exception
            r7 = r8
        L6f:
            java.lang.String r3 = "c.s.a.u.aw.ml.im.f.sma68"
            java.lang.String r2 = "gcusmaprestr3con"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.impl.feed.SmartFeedPreloadServiceImpl.getCurrentSmartPreloadStrategyConfig():com.ss.android.ugc.aweme.video.preload.model.PreloadStrategyConfig");
    }

    public final boolean LIZIZ() {
        int i;
        List<BlockTimeConfigItem> blockTimeList;
        BlockTimeConfigItem blockTimeConfigItemLIZLLL;
        String label;
        PortraitFilterConfig filters;
        SmartPreloadExperiment.SmartPreloadModel smartPreloadModel = this.h;
        if (smartPreloadModel != null && (filters = smartPreloadModel.getFilters()) != null) {
            PortraitFilterConfig.Companion.getClass();
            if (!C1760140vnN.LIZ(filters)) {
                this.i = true;
                return false;
            }
            this.i = false;
        }
        SmartPreloadExperiment.SmartPreloadModel smartPreloadModel2 = this.h;
        if (smartPreloadModel2 != null && (blockTimeList = smartPreloadModel2.getBlockTimeList()) != null && (blockTimeConfigItemLIZLLL = C19975512z0.LIZLLL(blockTimeList)) != null && (label = blockTimeConfigItemLIZLLL.getLabel()) != null) {
            this.j = label;
            this.k = 1.0f;
            LIZJ(1.0f, label);
            return false;
        }
        if (AnonymousClass1365.LIZJ && AppMonitor.INSTANCE.isAppBackground()) {
            return false;
        }
        int i2 = AnonymousClass1365.LJFF;
        if (i2 > 0 && (i = this.a) < i2) {
            int i3 = i + 1;
            this.a = i3;
            if (i3 == i2 && !AnonymousClass1365.LJI && !this.c) {
                this.c = true;
                final Ref.LongRef longRef = new Ref.LongRef();
                SmartFeedPreloadService.Companion.getClass();
                if (SmartFeedPreloadService.debug) {
                    longRef.element = System.currentTimeMillis();
                }
                C20010613Bd.LIZJ(AnonymousClass1365.LIZLLL, new Runnable() { // from class: X.1364
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        long jCurrentTimeMillis;
                        C1665880tLL c1665880tLL = SmartFeedPreloadService.Companion;
                        c1665880tLL.getClass();
                        boolean z = SmartFeedPreloadService.debug;
                        if (z) {
                            jCurrentTimeMillis = System.currentTimeMillis();
                        } else {
                            jCurrentTimeMillis = 0;
                        }
                        this.a.ensureEvaluatorAvailable();
                        c1665880tLL.getClass();
                        if (z) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            long jCurrentTimeMillis3 = System.currentTimeMillis() - longRef.element;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("checkAndEnsureEvaluatorAvailable called cost:");
                            sb.append(jCurrentTimeMillis2);
                            sb.append(" costTotal:");
                            sb.append(jCurrentTimeMillis3);
                            StringBuilderCache.release(sb);
                        }
                    }
                });
            }
            return false;
        }
        if (AnonymousClass1365.LIZLLL > 0 && this.b) {
            return false;
        }
        if (AnonymousClass1365.LJ > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f < AnonymousClass1365.LJ) {
                return false;
            }
            this.f = jCurrentTimeMillis;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartFeedPreloadService, com.ss.android.ugc.aweme.ml.api.ISmartFeedPreloadService
    public final void checkAndInit() {
        C131T c131tLIZ;
        if (this.g) {
            return;
        }
        this.g = true;
        if (!AnonymousClass1365.LIZ) {
            SmartPreloadExperiment.SmartPreloadModel smartPreloadModel = (SmartPreloadExperiment.SmartPreloadModel) IABParcelWrapperService.CC.get().LIZIZ(false, SmartPreloadExperiment.class, SmartPreloadExperiment.SmartPreloadModel.class, null);
            AnonymousClass1365.LIZIZ = smartPreloadModel;
            if (smartPreloadModel == null) {
                AnonymousClass1365.LIZIZ = (SmartPreloadExperiment.SmartPreloadModel) ABManager.getInstance().getValueSafely(true, "playtime_ml", 31744, SmartPreloadExperiment.SmartPreloadModel.class, null);
            }
            SmartPreloadExperiment.SmartPreloadModel smartPreloadModel2 = AnonymousClass1365.LIZIZ;
            if (smartPreloadModel2 != null) {
                AnonymousClass1365.LIZJ = smartPreloadModel2.notRunWhenPause;
                AnonymousClass1365.LIZLLL = smartPreloadModel2.runDelay;
                AnonymousClass1365.LJ = smartPreloadModel2.runTimeGap;
                AnonymousClass1365.LJFF = smartPreloadModel2.skipCount;
                AnonymousClass1365.LJI = smartPreloadModel2.useMTCFResult;
                AnonymousClass1365.LJII = smartPreloadModel2.mtcfTaskName;
                if (smartPreloadModel2.getSdkConfig() == null) {
                    SmartSdkConfig smartSdkConfig = new SmartSdkConfig();
                    MlSdkConfig mlSdkConfig = new MlSdkConfig();
                    mlSdkConfig.setPackageUrl(AnonymousClass1365.LIZIZ.packageUrl);
                    smartSdkConfig.setMlSdkConfig(mlSdkConfig);
                    AnonymousClass1365.LIZIZ.setSdkConfig(smartSdkConfig);
                }
                if (AnonymousClass1365.LIZIZ.getFeatures() == null) {
                    FeaturePlayTypeConfig featurePlayTypeConfig = new FeaturePlayTypeConfig();
                    featurePlayTypeConfig.setEnable(true);
                    featurePlayTypeConfig.setRange(10);
                    featurePlayTypeConfig.setSubType("");
                    featurePlayTypeConfig.setRangeExcludeThis(false);
                    InputFeaturesConfig inputFeaturesConfig = new InputFeaturesConfig();
                    inputFeaturesConfig.setFTypePlay(featurePlayTypeConfig);
                    AnonymousClass1365.LIZIZ.setFeatures(inputFeaturesConfig);
                }
            }
            AnonymousClass1365.LIZ = true;
        }
        SmartPreloadExperiment.SmartPreloadModel smartPreloadModel3 = AnonymousClass1365.LIZIZ;
        if (smartPreloadModel3 == null) {
            return;
        }
        this.h = smartPreloadModel3;
        String scene = smartPreloadModel3.getScene();
        if (scene == null) {
            scene = "playtime_ml";
        }
        SmartServiceManager.Companion companion = SmartServiceManager.Companion;
        SmartService smartServiceLIZIZ = companion.instance().LIZIZ(scene);
        if (smartServiceLIZIZ == null) {
            return;
        }
        this.d = smartServiceLIZIZ;
        smartServiceLIZIZ.LJFF(smartPreloadModel3.toSmartServiceConfig(scene));
        if (enable()) {
            int i = smartPreloadModel3.triggerMode;
            this.e = i;
            if (smartPreloadModel3.useMTCFResult) {
                SmartService service = companion.instance().getService("smart_multi_task_client_feeds");
                if (service != null) {
                    service.LIZIZ(this.f11318m);
                }
            } else if (i == 1) {
                MLCommonService.Companion.getClass();
                C03W1.LIZ.addCommonEventListener("play_first_frame", this);
            } else {
                this.e = 2;
                MLCommonService.Companion.getClass();
                C03W1.LIZ.addCommonEventListener("play_call_playtime", this);
            }
            OnePlaytimePredictRealConfig onePlaytimePredictRealConfig = smartPreloadModel3.realConfig;
            if (onePlaytimePredictRealConfig != null && (c131tLIZ = C19951012v3.LIZ("playtime_ml")) != null) {
                c131tLIZ.LJIIIIZZ(smartPreloadModel3, new C131R(onePlaytimePredictRealConfig, smartPreloadModel3));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartFeedPreloadService, com.ss.android.ugc.aweme.ml.api.ISmartFeedPreloadService
    public final void addResultListener(ISmartFeedPreloadResultListener iSmartFeedPreloadResultListener) {
        if (iSmartFeedPreloadResultListener != null) {
            synchronized (this.l) {
                this.l.add(iSmartFeedPreloadResultListener);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartFeedPreloadService
    public final void removeResultListener(ISmartFeedPreloadResultListener iSmartFeedPreloadResultListener) {
        if (iSmartFeedPreloadResultListener != null) {
            synchronized (this.l) {
                this.l.remove(iSmartFeedPreloadResultListener);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartFeedPreloadService
    public final void startSmartPreloadV2Judge(final Aweme aweme, String str) {
        if (aweme == null || !enable() || !LIZIZ()) {
            return;
        }
        this.b = true;
        SmartInputData smartInputDataLJFF = C199875132g.LJFF(aweme, str);
        SmartService smartService = this.d;
        if (smartService != null) {
            smartService.LJIIJJI(AnonymousClass1365.LIZLLL, smartInputDataLJFF, new SmartService.Callback() { // from class: X.1361
                @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                public final void onSmartResult(SmartOutputData smartOutputData) {
                    boolean z = false;
                    this.LIZ.b = false;
                    if (smartOutputData != null && smartOutputData.success()) {
                        z = true;
                    }
                    String nickname = null;
                    float fFloatValue = -1.0f;
                    String str2 = "";
                    if (z && smartOutputData != null && smartOutputData.getLabel() != null) {
                        String label = smartOutputData.getLabel();
                        if (label != null) {
                            str2 = label;
                        }
                        Float fLIZ = smartOutputData.LIZ();
                        if (fLIZ != null) {
                            fFloatValue = fLIZ.floatValue();
                        }
                        SmartFeedPreloadServiceImpl smartFeedPreloadServiceImpl = this.LIZ;
                        smartFeedPreloadServiceImpl.j = str2;
                        smartFeedPreloadServiceImpl.k = fFloatValue;
                        smartFeedPreloadServiceImpl.LIZJ(fFloatValue, str2);
                    } else {
                        SmartFeedPreloadServiceImpl smartFeedPreloadServiceImpl2 = this.LIZ;
                        smartFeedPreloadServiceImpl2.j = "";
                        smartFeedPreloadServiceImpl2.k = -1.0f;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("startSmartPreloadV2Judge end aid:");
                    sb.append(aweme.getAid());
                    sb.append('-');
                    User author = aweme.getAuthor();
                    if (author != null) {
                        nickname = author.getNickname();
                    }
                    sb.append(nickname);
                    sb.append(" predictLabelResult:");
                    sb.append(this.LIZ.j);
                    sb.append(" predictProbabilityResult:");
                    sb.append(this.LIZ.k);
                    sb.append(" result:");
                    sb.append(smartOutputData);
                    StringBuilderCache.release(sb);
                }
            });
        }
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        Aweme awemeLIZ;
        Aweme awemeLIZ2;
        Intrinsics.checkNotNullParameter(type, "type");
        String strLJIIIZ = null;
        if (Intrinsics.areEqual(type, "play_first_frame")) {
            if (this.e == 1) {
                if (c19948512ue != null) {
                    awemeLIZ2 = C19947612uV.LIZ(c19948512ue);
                    strLJIIIZ = c19948512ue.LJIIIZ("enterType");
                } else {
                    awemeLIZ2 = null;
                }
                startSmartPreloadV2Judge(awemeLIZ2, strLJIIIZ);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(type, "play_call_playtime") || this.e != 2) {
            return;
        }
        if (c19948512ue != null) {
            awemeLIZ = C19947612uV.LIZ(c19948512ue);
            strLJIIIZ = c19948512ue.LJIIIZ("enterType");
        } else {
            awemeLIZ = null;
        }
        startSmartPreloadV2Judge(awemeLIZ, strLJIIIZ);
    }

    public final void LIZJ(float f, String str) {
        long jCurrentTimeMillis;
        if (this.l.isEmpty()) {
            return;
        }
        SmartFeedPreloadService.Companion.getClass();
        if (SmartFeedPreloadService.debug) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        String str2 = "";
        if (!TextUtils.isEmpty(str)) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, "lt", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, "fast", false, 2, null)) {
                str2 = "lt";
            } else if (StringsKt__StringsJVMKt.startsWith$default(str, "gt", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, "slow", false, 2, null)) {
                str2 = "gt";
            } else {
                str2 = "nor";
            }
        }
        synchronized (this.l) {
            Iterator<ISmartFeedPreloadResultListener> it = this.l.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                ISmartFeedPreloadResultListener next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                next.onSmartFeedPreloadResult(str2, str, f);
            }
        }
        SmartFeedPreloadService.Companion.getClass();
        if (SmartFeedPreloadService.debug) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onResultUpdate labelShort:");
            sb.append(str2);
            sb.append(" label:");
            sb.append(str);
            sb.append(" probability:");
            sb.append(f);
            sb.append(" cost:");
            sb.append(jCurrentTimeMillis2);
            StringBuilderCache.release(sb);
        }
    }
}
