package com.ss.android.ugc.aweme.feature.api;

import X.AbstractC19939512tC;
import com.ss.android.ugc.aweme.ml.infra.FeatureCombineTypeConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public interface IMLDataCenterService {
    void addSceneModelConfig(SmartServiceConfig smartServiceConfig);

    void addVideoSpeed(double d, double d2, long j);

    void checkAndInit();

    AbstractC19939512tC createAwemeFeatureInfo(String str);

    ConcurrentHashMap<String, String> fetchStrategyPortraitsForColdBoot(String str);

    boolean fillFeatures(SmartServiceConfig smartServiceConfig, SmartInputData smartInputData);

    String getAdExtPortraits(String str, String str2);

    void onAppLogEvent(String str, JSONObject jSONObject, String str2);

    void updateCombineTrackInfo(String str, FeatureCombineTypeConfig featureCombineTypeConfig, SmartInputData smartInputData, boolean z);
}
