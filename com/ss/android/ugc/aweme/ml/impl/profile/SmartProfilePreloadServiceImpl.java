package com.ss.android.ugc.aweme.ml.impl.profile;

import X.C03W1;
import X.C131T;
import X.C131V;
import X.C19939612tD;
import X.C19940212tJ;
import X.C19948512ue;
import X.C19948712ug;
import X.C19948912ui;
import X.C19951012v3;
import X.C199874132f;
import X.C199875132g;
import X.InterfaceC19936012sd;
import X.InterfaceC19961812wn;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig;
import com.ss.android.ugc.aweme.feature.api.MLDataCenterService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.api.SmartProfilePreloadService;
import com.ss.android.ugc.aweme.ml.api.SmartProfilePreloadTrainService;
import com.ss.android.ugc.aweme.ml.infra.FeatureCombineTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.MlSdkConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSdkConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SmartProfilePreloadServiceImpl extends SmartProfilePreloadService implements InterfaceC19961812wn, InterfaceC19936012sd {
    public static volatile SmartProfilePreloadServiceImpl n;
    public boolean a;
    public int b;
    public boolean c;
    public boolean d;
    public long e;
    public SmartProfilePreloadExperiment$SmartProfilePreloadMLModel f;
    public int g;
    public FeatureCombineTypeConfig h;
    public String i;
    public SmartService j;
    public C131T k;
    public ConcurrentHashMap<String, Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public String f11321m;

    public static SmartProfilePreloadServiceImpl LIZIZ() {
        if (n == null) {
            synchronized (SmartProfilePreloadServiceImpl.class) {
                if (n == null) {
                    n = new SmartProfilePreloadServiceImpl();
                }
            }
        }
        return n;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartProfilePreloadService, com.ss.android.ugc.aweme.ml.api.ISmartProfilePreloadService
    public final boolean enable() {
        SmartService smartService = this.j;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartProfilePreloadService, com.ss.android.ugc.aweme.ml.api.ISmartProfilePreloadService
    public final SmartOutputData lastResult() {
        SmartService smartService = this.j;
        if (smartService != null) {
            return smartService.LJII();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartProfilePreloadService, com.ss.android.ugc.aweme.ml.api.ISmartProfilePreloadService
    public final void checkAndInit() {
        FeatureCombineTypeConfig fTypeCombine;
        InputFeaturesConfig predict;
        if (this.a) {
            return;
        }
        this.a = true;
        if (!C199874132f.LIZ) {
            SmartProfilePreloadExperiment$SmartProfilePreloadMLModel smartProfilePreloadExperiment$SmartProfilePreloadMLModel = (SmartProfilePreloadExperiment$SmartProfilePreloadMLModel) ABManager.getInstance().getValueSafely(false, "profile_preload_ml", 31744, SmartProfilePreloadExperiment$SmartProfilePreloadMLModel.class, null);
            C199874132f.LIZIZ = smartProfilePreloadExperiment$SmartProfilePreloadMLModel;
            if (smartProfilePreloadExperiment$SmartProfilePreloadMLModel != null && smartProfilePreloadExperiment$SmartProfilePreloadMLModel.getSdkConfig() == null) {
                SmartSdkConfig smartSdkConfig = new SmartSdkConfig();
                MlSdkConfig mlSdkConfig = new MlSdkConfig();
                mlSdkConfig.setPackageUrl(C199874132f.LIZIZ.packageUrl);
                smartSdkConfig.setMlSdkConfig(mlSdkConfig);
                C199874132f.LIZIZ.setSdkConfig(smartSdkConfig);
            }
            C199874132f.LIZ = true;
        }
        SmartProfilePreloadExperiment$SmartProfilePreloadMLModel smartProfilePreloadExperiment$SmartProfilePreloadMLModel2 = C199874132f.LIZIZ;
        if (smartProfilePreloadExperiment$SmartProfilePreloadMLModel2 == null) {
            return;
        }
        this.f = smartProfilePreloadExperiment$SmartProfilePreloadMLModel2;
        String scene = smartProfilePreloadExperiment$SmartProfilePreloadMLModel2.getScene();
        if (scene == null) {
            scene = "profile_preload_ml";
        }
        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
        if (smartServiceLIZIZ == null) {
            return;
        }
        this.j = smartServiceLIZIZ;
        smartProfilePreloadExperiment$SmartProfilePreloadMLModel2.setScene(scene);
        smartServiceLIZIZ.LJFF(smartProfilePreloadExperiment$SmartProfilePreloadMLModel2.toSmartServiceConfig(scene));
        if (enable()) {
            Object value = SmartProfilePreloadTrainService.Holder.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((SmartProfilePreloadTrainService) value).setup(smartProfilePreloadExperiment$SmartProfilePreloadMLModel2);
            OneSmartDataTrackConfig track = smartProfilePreloadExperiment$SmartProfilePreloadMLModel2.getTrack();
            if (track == null || (predict = track.getPredict()) == null || (fTypeCombine = predict.getFTypeCombine()) == null) {
                InputFeaturesConfig features = smartProfilePreloadExperiment$SmartProfilePreloadMLModel2.getFeatures();
                if (features != null) {
                    fTypeCombine = features.getFTypeCombine();
                } else {
                    fTypeCombine = null;
                }
            }
            this.h = fTypeCombine;
            MLCommonService.Companion.getClass();
            C03W1.LIZ.addCommonEventListener("enter_personal_detail", this);
            C131T c131tLIZ = C19951012v3.LIZ("profile_preload_ml");
            if (c131tLIZ != null) {
                this.k = c131tLIZ;
                if (smartProfilePreloadExperiment$SmartProfilePreloadMLModel2.getRealTriggerType() == 200) {
                    smartProfilePreloadExperiment$SmartProfilePreloadMLModel2.setRealTriggerType(103);
                }
                c131tLIZ.LJIIIIZZ(smartProfilePreloadExperiment$SmartProfilePreloadMLModel2, this);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartProfilePreloadService, com.ss.android.ugc.aweme.ml.api.ISmartProfilePreloadService
    public final void notifyProfilePanelInfo(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid = aweme.getAid();
        if (aid == null) {
            return;
        }
        Object value = SmartProfilePreloadTrainService.Holder.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((SmartProfilePreloadTrainService) value).collectTrainLabel(aid, Intrinsics.areEqual(aid, this.i) ? 1 : 0);
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartProfilePreloadService, com.ss.android.ugc.aweme.ml.api.ISmartProfilePreloadService
    public final void preloadRealResult(String str, int i) {
        ConcurrentHashMap<String, Integer> concurrentHashMap;
        if (str == null) {
            return;
        }
        if (this.l == null) {
            this.l = new ConcurrentHashMap<>();
        }
        ConcurrentHashMap<String, Integer> concurrentHashMap2 = this.l;
        if (concurrentHashMap2 != null && concurrentHashMap2.size() > 8 && (concurrentHashMap = this.l) != null) {
            concurrentHashMap.clear();
        }
        ConcurrentHashMap<String, Integer> concurrentHashMap3 = this.l;
        if (concurrentHashMap3 != null) {
            concurrentHashMap3.put(str, Integer.valueOf(i));
        }
        SmartProfilePreloadService.Companion.getClass();
    }

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) throws JSONException {
        String aid;
        String str;
        Integer num;
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        JSONObject jSONObject = monitorData.LIZJ;
        Aweme awemeLIZ = C199875132g.LIZ(monitorData.LIZIZ);
        if (awemeLIZ != null && (aid = awemeLIZ.getAid()) != null) {
            if (C19948712ug.LIZJ(C19939612tD.LJ(aid), "head", 0.0f) > 0.0f) {
                str = "true";
            } else {
                str = "false";
            }
            jSONObject.put("ss_result", str);
            ConcurrentHashMap<String, Integer> concurrentHashMap = this.l;
            if (concurrentHashMap != null && (num = concurrentHashMap.get(aid)) != null) {
                jSONObject.put("ff_result", Float.valueOf(num.intValue()));
                ConcurrentHashMap<String, Integer> concurrentHashMap2 = this.l;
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
        String strLJIIIZ;
        String strLJIIIZ2;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "enter_personal_detail")) {
            if (c19948512ue != null) {
                strLJIIIZ = c19948512ue.LJIIIZ("awemeId");
            } else {
                strLJIIIZ = null;
            }
            this.i = strLJIIIZ;
            FeatureCombineTypeConfig featureCombineTypeConfig = this.h;
            if (featureCombineTypeConfig != null && c19948512ue != null && (strLJIIIZ2 = c19948512ue.LJIIIZ("awemeId")) != null) {
                if (!Intrinsics.areEqual(this.f11321m, strLJIIIZ2)) {
                    SmartInputData smartInputDataLJFF = C199875132g.LJFF(C19948912ui.LIZ(strLJIIIZ2), null);
                    MLDataCenterService.Companion.getClass();
                    C19940212tJ.LIZ.updateCombineTrackInfo("profile_preload_ml", featureCombineTypeConfig, smartInputDataLJFF, true);
                }
                this.f11321m = strLJIIIZ2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onEvent type:");
                sb.append(type);
                sb.append(" awemeId:");
                sb.append(strLJIIIZ2);
                StringBuilderCache.release(sb);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.ml.api.SmartProfilePreloadService, com.ss.android.ugc.aweme.ml.api.ISmartProfilePreloadService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startSmartPreloadJudge(final com.ss.ugc.clientai.core.api.SmartInputData r18, final X.InterfaceC199870132b r19) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.impl.profile.SmartProfilePreloadServiceImpl.startSmartPreloadJudge(com.ss.ugc.clientai.core.api.SmartInputData, X.132b):void");
    }
}
