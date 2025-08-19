package com.ss.android.ugc.aweme.ml.impl.cdn;

import X.C1276820jDp;
import X.C1276830jDq;
import X.C13B3;
import X.C13B4;
import X.C19901012mz;
import X.C199926134f;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.ml.ab.SmartCDNRankExperiment;
import com.ss.android.ugc.aweme.ml.ab.SmartCDNRankMLModel;
import com.ss.android.ugc.aweme.ml.ab.SmartCDNStrategyConfig;
import com.ss.android.ugc.aweme.ml.api.SmartCDNRankService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SmartCDNRankServiceImpl implements SmartCDNRankService {
    public static volatile SmartCDNRankServiceImpl LIZJ;
    public List<C13B3> LIZIZ = new ArrayList();

    public static SmartCDNRankServiceImpl LIZ() {
        if (LIZJ == null) {
            synchronized (SmartCDNRankServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new SmartCDNRankServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartCDNRankService
    public final C1276820jDp acquireCdnScores() {
        boolean z;
        SmartCDNRankMLModel smartCDNRankMLModelLIZ = SmartCDNRankExperiment.LIZ();
        if (smartCDNRankMLModelLIZ != null && smartCDNRankMLModelLIZ.getEnabled()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return null;
        }
        String strLJFF = C199926134f.LJFF("smart_cdn_rank_result");
        if (strLJFF.length() == 0) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strLJFF);
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "rank_wifi");
            JSONArray jSONArray2 = JSONObjectProtectorUtils.getJSONArray(jSONObject, "rank_other");
            Intrinsics.checkNotNull(jSONArray);
            List listLIZIZ = LIZIZ(jSONArray);
            Intrinsics.checkNotNull(jSONArray2);
            return new C1276820jDp(listLIZIZ, LIZIZ(jSONArray2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.im.cd.sma73", "acqcdsco3", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static List LIZIZ(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
            String string = JSONObjectProtectorUtils.getString(jSONObject, "cdn");
            int i2 = JSONObjectProtectorUtils.getInt(jSONObject, "score");
            Intrinsics.checkNotNull(string);
            arrayList.add(new C1276830jDq(string, i2));
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartCDNRankService
    public final void appendCdnInfo(C13B3 qosInfo) throws JSONException {
        int calcuate_throttle;
        final String packageUrl;
        SmartCDNRankMLModel smartCDNRankMLModelLIZ;
        SmartCDNStrategyConfig strategy_config;
        SmartCDNRankMLModel smartCDNRankMLModelLIZ2;
        List<String> main_cdn_list2;
        Intrinsics.checkNotNullParameter(qosInfo, "qosInfo");
        SmartCDNRankMLModel smartCDNRankMLModelLIZ3 = SmartCDNRankExperiment.LIZ();
        int i = 0;
        if (smartCDNRankMLModelLIZ3 == null || !smartCDNRankMLModelLIZ3.getEnabled() || ((ArrayList) qosInfo.LIZLLL).isEmpty()) {
            return;
        }
        SmartCDNRankMLModel smartCDNRankMLModelLIZ4 = SmartCDNRankExperiment.LIZ();
        if (smartCDNRankMLModelLIZ4 != null) {
            calcuate_throttle = smartCDNRankMLModelLIZ4.getCalcuate_throttle();
        } else {
            calcuate_throttle = 2;
        }
        ((ArrayList) this.LIZIZ).add(qosInfo);
        if (((ArrayList) this.LIZIZ).size() >= calcuate_throttle) {
            SmartCDNRankMLModel smartCDNRankMLModelLIZ5 = SmartCDNRankExperiment.LIZ();
            if (smartCDNRankMLModelLIZ5 != null && (packageUrl = smartCDNRankMLModelLIZ5.getPackageUrl()) != null && (smartCDNRankMLModelLIZ = SmartCDNRankExperiment.LIZ()) != null && (strategy_config = smartCDNRankMLModelLIZ.getStrategy_config()) != null && (smartCDNRankMLModelLIZ2 = SmartCDNRankExperiment.LIZ()) != null && (main_cdn_list2 = smartCDNRankMLModelLIZ2.getMain_cdn_list2()) != null) {
                C19901012mz c19901012mz = new C19901012mz(0);
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                jSONObject.put("cdn_qos", jSONArray);
                Iterator it = ((ArrayList) this.LIZIZ).iterator();
                while (it.hasNext()) {
                    C13B3 c13b3 = (C13B3) it.next();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("network_type", c13b3.LIZ);
                    jSONObject2.put("ff_duration", c13b3.LIZIZ);
                    jSONObject2.put("block_count", i);
                    long j = 0;
                    jSONObject2.put("block_duration", 0L);
                    jSONObject2.put("video_duration", c13b3.LIZJ);
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator it2 = ((ArrayList) c13b3.LIZLLL).iterator();
                    while (it2.hasNext()) {
                        C13B4 c13b4 = (C13B4) it2.next();
                        c19901012mz.LIZ++;
                        if (c13b4.LIZIZ == 0) {
                            c19901012mz.LIZIZ++;
                        }
                        if (c13b4.LIZJ == j) {
                            c19901012mz.LIZJ++;
                        }
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("cdn_code", c13b4.LIZ);
                        jSONObject3.put("size", c13b4.LIZIZ);
                        jSONObject3.put("dur", c13b4.LIZJ);
                        jSONArray2.put(jSONObject3);
                        j = 0;
                    }
                    jSONObject2.put("download_info", jSONArray2);
                    jSONArray.put(jSONObject2);
                    i = 0;
                }
                Pair pair = new Pair(jSONObject, c19901012mz);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("raw_data", pair.getFirst());
                JSONArray jSONArray3 = new JSONArray();
                Iterator<String> it3 = main_cdn_list2.iterator();
                while (it3.hasNext()) {
                    jSONArray3.put(it3.next());
                }
                jSONObject4.put("main_cdn_list", jSONArray3);
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("name", strategy_config.getName());
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("n_records", strategy_config.getN_records());
                jSONObject6.put("exploration_ratio", Float.valueOf(strategy_config.getExploration_ratio()));
                jSONObject6.put("n_samples", strategy_config.getN_samples());
                jSONObject6.put("mu", strategy_config.getMu());
                jSONObject6.put("sigma", strategy_config.getSigma());
                jSONObject6.put("score_norm_ratio", Float.valueOf(strategy_config.getScore_norm_ratio()));
                jSONObject6.put("score_min_threshold", strategy_config.getScore_min_threshold());
                jSONObject6.put("score_max_threshold", strategy_config.getScore_max_threshold());
                jSONObject5.put("parameter", jSONObject6);
                jSONObject4.put("strategy_config", jSONObject5);
                final Pair pair2 = new Pair(jSONObject4, pair.getSecond());
                final long jUptimeMillis = SystemClock.uptimeMillis();
                PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).runTask(packageUrl, new PTYTaskData((JSONObject) pair2.getFirst()), new PTYTaskConfig(false, null, 3600.0f), new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.ml.impl.cdn.SmartCDNRankServiceImpl$calculateCdnScores$1
                    @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                    public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) throws JSONException {
                        int code;
                        int code2;
                        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("cdn rank execute result: duration=");
                        sb.append(jUptimeMillis2);
                        sb.append(" resultCode=");
                        sb.append(pTYError);
                        sb.append(" output=");
                        JSONObject params = null;
                        if (pTYTaskData != null) {
                            params = pTYTaskData.getParams();
                        }
                        sb.append(params);
                        StringBuilderCache.release(sb);
                        if (z && pTYTaskData != null && pTYTaskData.getParams() != null) {
                            JSONObject params2 = pTYTaskData.getParams();
                            Intrinsics.checkNotNull(params2);
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params2);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                            SmartCDNRankServiceImpl smartCDNRankServiceImpl = this;
                            if (pTYError != null) {
                                code2 = pTYError.getCode();
                            } else {
                                code2 = 0;
                            }
                            String str = packageUrl;
                            C19901012mz second = pair2.getSecond();
                            smartCDNRankServiceImpl.getClass();
                            SmartCDNRankServiceImpl.LIZJ(0, code2, str, jUptimeMillis2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, second);
                            this.getClass();
                            if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() > 0) {
                                C199926134f.LJIILIIL("smart_cdn_rank_result", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                return;
                            }
                            return;
                        }
                        SmartCDNRankServiceImpl smartCDNRankServiceImpl2 = this;
                        if (pTYError != null) {
                            code = pTYError.getCode();
                        } else {
                            code = -1;
                        }
                        String str2 = packageUrl;
                        C19901012mz second2 = pair2.getSecond();
                        smartCDNRankServiceImpl2.getClass();
                        SmartCDNRankServiceImpl.LIZJ(-1, code, str2, jUptimeMillis2, null, second2);
                        this.getClass();
                    }
                });
            }
            this.LIZIZ = new ArrayList();
        }
    }

    public static void LIZJ(int i, int i2, String str, long j, String str2, C19901012mz c19901012mz) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, "cdn_rank");
        jSONObject.put("model_name", str);
        jSONObject.put("duration", j);
        jSONObject.put("success", i);
        jSONObject.put("sdk_success", i2);
        if (str2 != null) {
            jSONObject.put("s_result", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_scene_run", jSONObject, "com.ss.android.ugc.aweme.ml.impl.cdn.SmartCDNRankServiceImpl", "com.ss.android.ugc.aweme.ml.impl.cdn.SmartCDNRankServiceImpl", "trackResult", "(IILjava/lang/String;JLjava/lang/String;Lcom/ss/android/ugc/aweme/ml/impl/cdn/SmartCDNRankServiceImpl$QualityReportData;)V", "0");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("cdn_dl_size_zero_count", c19901012mz.LIZIZ);
        jSONObject2.put("cdn_rsp_time_zero_count", c19901012mz.LIZJ);
        jSONObject2.put("cdn_dl_task_count", c19901012mz.LIZ);
        if (str2 == null) {
            str2 = "";
        }
        jSONObject2.put("cdn_score_model_output", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_play_quality", jSONObject2, "com.ss.android.ugc.aweme.ml.impl.cdn.SmartCDNRankServiceImpl", "com.ss.android.ugc.aweme.ml.impl.cdn.SmartCDNRankServiceImpl", "reportQualityData", "(Lcom/ss/android/ugc/aweme/ml/impl/cdn/SmartCDNRankServiceImpl$QualityReportData;Ljava/lang/String;)V", "0");
    }
}
