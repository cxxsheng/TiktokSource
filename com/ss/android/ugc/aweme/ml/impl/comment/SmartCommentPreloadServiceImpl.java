package com.ss.android.ugc.aweme.ml.impl.comment;

import X.C03W1;
import X.C131T;
import X.C131V;
import X.C13BX;
import X.C13BY;
import X.C19939612tD;
import X.C19940212tJ;
import X.C19948512ue;
import X.C19948712ug;
import X.C19948912ui;
import X.C19951012v3;
import X.C199875132g;
import X.C199880132l;
import X.C199881132m;
import X.InterfaceC19936012sd;
import X.InterfaceC19961812wn;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig;
import com.ss.android.ugc.aweme.feature.api.MLDataCenterService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.ab.SmartCommentPreloadExperiment$SmartCommentPreloadMLModel;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.api.SmartCommentPreloadService;
import com.ss.android.ugc.aweme.ml.api.SmartCommentPreloadTrainService;
import com.ss.android.ugc.aweme.ml.infra.FeatureCombineTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.MlSdkConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartScenePerformanceConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSdkConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SmartCommentPreloadServiceImpl extends SmartCommentPreloadService implements InterfaceC19961812wn, InterfaceC19936012sd {
    public static volatile SmartCommentPreloadServiceImpl s;
    public boolean a;
    public int b;
    public boolean c;
    public boolean d;
    public boolean e;
    public long f;
    public SmartCommentPreloadExperiment$SmartCommentPreloadMLModel g;
    public FeatureCombineTypeConfig h;
    public int i;
    public C131T j;
    public SmartService k;

    /* renamed from: m, reason: collision with root package name */
    public float f11313m;
    public float n;
    public boolean p;
    public ConcurrentHashMap<String, Integer> q;
    public String r;
    public final C199880132l l = new C199880132l();
    public float o = 30.0f;

    public static SmartCommentPreloadServiceImpl LIZIZ() {
        if (s == null) {
            synchronized (SmartCommentPreloadServiceImpl.class) {
                if (s == null) {
                    s = new SmartCommentPreloadServiceImpl();
                }
            }
        }
        return s;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartCommentPreloadService, com.ss.android.ugc.aweme.ml.api.ISmartCommentPreloadService
    public final boolean enable() {
        SmartService smartService = this.k;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartCommentPreloadService, com.ss.android.ugc.aweme.ml.api.ISmartCommentPreloadService
    public final SmartOutputData lastResult() {
        SmartService smartService = this.k;
        if (smartService != null) {
            return smartService.LJII();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartCommentPreloadService, com.ss.android.ugc.aweme.ml.api.ISmartCommentPreloadService
    public final void checkAndInit() {
        InputFeaturesConfig predict;
        FeatureCombineTypeConfig fTypeCombine;
        if (this.a) {
            return;
        }
        this.a = true;
        if (!C199881132m.LIZ) {
            SmartCommentPreloadExperiment$SmartCommentPreloadMLModel smartCommentPreloadExperiment$SmartCommentPreloadMLModel = (SmartCommentPreloadExperiment$SmartCommentPreloadMLModel) ABManager.getInstance().getValueSafely(true, "comment_preload_ml", 31744, SmartCommentPreloadExperiment$SmartCommentPreloadMLModel.class, null);
            C199881132m.LIZIZ = smartCommentPreloadExperiment$SmartCommentPreloadMLModel;
            if (smartCommentPreloadExperiment$SmartCommentPreloadMLModel != null && smartCommentPreloadExperiment$SmartCommentPreloadMLModel.getSdkConfig() == null) {
                SmartSdkConfig smartSdkConfig = new SmartSdkConfig();
                MlSdkConfig mlSdkConfig = new MlSdkConfig();
                mlSdkConfig.setPackageUrl(C199881132m.LIZIZ.packageUrl);
                smartSdkConfig.setMlSdkConfig(mlSdkConfig);
                C199881132m.LIZIZ.setSdkConfig(smartSdkConfig);
            }
            C199881132m.LIZ = true;
        }
        SmartCommentPreloadExperiment$SmartCommentPreloadMLModel smartCommentPreloadExperiment$SmartCommentPreloadMLModel2 = C199881132m.LIZIZ;
        if (smartCommentPreloadExperiment$SmartCommentPreloadMLModel2 == null) {
            return;
        }
        this.g = smartCommentPreloadExperiment$SmartCommentPreloadMLModel2;
        String scene = smartCommentPreloadExperiment$SmartCommentPreloadMLModel2.getScene();
        if (scene == null) {
            scene = "comment_preload_ml";
        }
        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
        if (smartServiceLIZIZ == null) {
            return;
        }
        this.k = smartServiceLIZIZ;
        smartServiceLIZIZ.LJFF(smartCommentPreloadExperiment$SmartCommentPreloadMLModel2.toSmartServiceConfig(scene));
        SmartScenePerformanceConfig performance = smartCommentPreloadExperiment$SmartCommentPreloadMLModel2.getPerformance();
        if (performance != null) {
            this.e = performance.getEnablePerformance();
            this.f11313m = performance.getMinPrecision();
            this.n = performance.getMinRecall();
            this.o = performance.getMinSamples();
            C13BY.LIZ.put("comment_preload_ml", new C13BX());
            C13BY.LIZLLL = new SimpleDateFormat(C13BY.LIZIZ);
        }
        if (enable()) {
            Object value = SmartCommentPreloadTrainService.Holder.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((SmartCommentPreloadTrainService) value).setup(smartCommentPreloadExperiment$SmartCommentPreloadMLModel2);
            SmartCommentPreloadExperiment$SmartCommentPreloadMLModel smartCommentPreloadExperiment$SmartCommentPreloadMLModel3 = this.g;
            FeatureCombineTypeConfig fTypeCombine2 = null;
            if (smartCommentPreloadExperiment$SmartCommentPreloadMLModel3 != null && smartCommentPreloadExperiment$SmartCommentPreloadMLModel3.adSpecificThreshold != null) {
                this.p = true;
            }
            OneSmartDataTrackConfig track = smartCommentPreloadExperiment$SmartCommentPreloadMLModel2.getTrack();
            if (track != null && (predict = track.getPredict()) != null && (fTypeCombine = predict.getFTypeCombine()) != null) {
                fTypeCombine2 = fTypeCombine;
            } else {
                InputFeaturesConfig features = smartCommentPreloadExperiment$SmartCommentPreloadMLModel2.getFeatures();
                if (features != null) {
                    fTypeCombine2 = features.getFTypeCombine();
                }
            }
            this.h = fTypeCombine2;
            if (fTypeCombine2 != null) {
                MLCommonService.Companion.getClass();
                C03W1.LIZ.addCommonEventListener("enter_comment_board", this);
            }
            C131T c131tLIZ = C19951012v3.LIZ("comment_preload_ml");
            if (c131tLIZ != null) {
                this.j = c131tLIZ;
                if (smartCommentPreloadExperiment$SmartCommentPreloadMLModel2.getRealTriggerType() == 200) {
                    smartCommentPreloadExperiment$SmartCommentPreloadMLModel2.setRealTriggerType(103);
                }
                c131tLIZ.LJIIIIZZ(smartCommentPreloadExperiment$SmartCommentPreloadMLModel2, this);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartCommentPreloadService, com.ss.android.ugc.aweme.ml.api.ISmartCommentPreloadService
    public final boolean isMoreScene(String str) {
        List<String> list;
        SmartCommentPreloadExperiment$SmartCommentPreloadMLModel smartCommentPreloadExperiment$SmartCommentPreloadMLModel = this.g;
        if (smartCommentPreloadExperiment$SmartCommentPreloadMLModel != null && (list = smartCommentPreloadExperiment$SmartCommentPreloadMLModel.moreScenes) != null) {
            return list.contains(str);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartCommentPreloadService, com.ss.android.ugc.aweme.ml.api.ISmartCommentPreloadService
    public final void preloadRealResult(String str, int i) {
        ConcurrentHashMap<String, Integer> concurrentHashMap;
        if (str == null) {
            return;
        }
        if (this.q == null) {
            this.q = new ConcurrentHashMap<>();
        }
        ConcurrentHashMap<String, Integer> concurrentHashMap2 = this.q;
        if (concurrentHashMap2 != null && concurrentHashMap2.size() > 8 && (concurrentHashMap = this.q) != null) {
            concurrentHashMap.clear();
        }
        ConcurrentHashMap<String, Integer> concurrentHashMap3 = this.q;
        if (concurrentHashMap3 != null) {
            concurrentHashMap3.put(str, Integer.valueOf(i));
        }
        SmartCommentPreloadService.Companion.getClass();
    }

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) throws JSONException {
        String aid;
        String str;
        Integer num;
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        SmartInputData smartInputData = monitorData.LIZIZ;
        JSONObject jSONObject = monitorData.LIZJ;
        Aweme awemeLIZ = C199875132g.LIZ(smartInputData);
        if (awemeLIZ != null && (aid = awemeLIZ.getAid()) != null) {
            if (C19948712ug.LIZJ(C19939612tD.LJ(aid), UGCMonitor.EVENT_COMMENT, 0.0f) > 0.0f) {
                str = "true";
            } else {
                str = "false";
            }
            jSONObject.put("ss_result", str);
            ConcurrentHashMap<String, Integer> concurrentHashMap = this.q;
            if (concurrentHashMap != null && (num = concurrentHashMap.get(aid)) != null) {
                jSONObject.put("ff_result", Float.valueOf(num.intValue()));
                ConcurrentHashMap<String, Integer> concurrentHashMap2 = this.q;
                if (concurrentHashMap2 != null) {
                    concurrentHashMap2.remove(aid);
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        FeatureCombineTypeConfig featureCombineTypeConfig;
        String strLJIIIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "enter_comment_board") && (featureCombineTypeConfig = this.h) != null && c19948512ue != null && (strLJIIIZ = c19948512ue.LJIIIZ("awemeId")) != null) {
            if (!Intrinsics.areEqual(this.r, strLJIIIZ)) {
                SmartInputData smartInputDataLJFF = C199875132g.LJFF(C19948912ui.LIZ(strLJIIIZ), null);
                MLDataCenterService.Companion.getClass();
                C19940212tJ.LIZ.updateCombineTrackInfo("comment_preload_ml", featureCombineTypeConfig, smartInputDataLJFF, true);
            }
            this.r = strLJIIIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onEvent type:");
            sb.append(type);
            sb.append(" awemeId:");
            sb.append(strLJIIIZ);
            StringBuilderCache.release(sb);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartCommentPreloadService, com.ss.android.ugc.aweme.ml.api.ISmartCommentPreloadService
    public final void notifyCommentPanelInfo(Aweme aweme, boolean z) throws IOException {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid = aweme.getAid();
        if (aid == null) {
            return;
        }
        if (this.e && !Intrinsics.areEqual(this.l.LIZ, "") && !this.l.LIZJ) {
            ConcurrentHashMap<String, C13BX> concurrentHashMap = C13BY.LIZ;
            C13BX c13bx = concurrentHashMap.get("comment_preload_ml");
            if (c13bx != null) {
                if (CollectionsKt___CollectionsKt.contains(((LinkedHashMap) c13bx.LIZLLL).keySet(), aid)) {
                    C13BY.LIZ(c13bx, String.valueOf(z), String.valueOf(((LinkedHashMap) c13bx.LIZLLL).get(aid)));
                    TypeIntrinsics.asMutableMap(c13bx.LIZLLL).remove(aid);
                } else {
                    c13bx.LJ.put(aid, Boolean.valueOf(z));
                }
            }
            C199880132l c199880132l = this.l;
            String str = c199880132l.LIZ;
            boolean z2 = c199880132l.LIZIZ;
            C13BX c13bx2 = concurrentHashMap.get("comment_preload_ml");
            if (c13bx2 != null) {
                if (CollectionsKt___CollectionsKt.contains(((LinkedHashMap) c13bx2.LJ).keySet(), str)) {
                    C13BY.LIZ(c13bx2, String.valueOf(((LinkedHashMap) c13bx2.LJ).get(str)), String.valueOf(z2));
                    TypeIntrinsics.asMutableMap(c13bx2.LJ).remove(str);
                } else if (str != null) {
                    c13bx2.LIZLLL.put(str, Boolean.valueOf(z2));
                }
            }
            this.l.LIZJ = true;
        }
        Object value = SmartCommentPreloadTrainService.Holder.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((SmartCommentPreloadTrainService) value).collectTrainLabel(aid, z ? 1 : 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01b6, code lost:
    
        if (r0.getCommentCount() <= 0) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fc  */
    @Override // com.ss.android.ugc.aweme.ml.api.SmartCommentPreloadService, com.ss.android.ugc.aweme.ml.api.ISmartCommentPreloadService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startSmartPreloadJudge(final com.ss.ugc.clientai.core.api.SmartInputData r19, final X.InterfaceC1070580drB r20) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.impl.comment.SmartCommentPreloadServiceImpl.startSmartPreloadJudge(com.ss.ugc.clientai.core.api.SmartInputData, X.0drB):void");
    }
}
