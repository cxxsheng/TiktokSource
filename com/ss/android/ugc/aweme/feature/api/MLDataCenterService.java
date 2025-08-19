package com.ss.android.ugc.aweme.feature.api;

import X.AbstractC19939512tC;
import X.C19940212tJ;
import X.C19941712tY;
import com.ss.android.ugc.aweme.ml.infra.FeatureCombineTypeConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public abstract class MLDataCenterService implements IMLDataCenterService {
    public static final C19941712tY Companion = new Object() { // from class: X.12tY
    };
    public static final boolean debug = false;

    @Override // com.ss.android.ugc.aweme.feature.api.IMLDataCenterService
    public abstract /* synthetic */ void addSceneModelConfig(SmartServiceConfig smartServiceConfig);

    @Override // com.ss.android.ugc.aweme.feature.api.IMLDataCenterService
    public abstract /* synthetic */ void addVideoSpeed(double d, double d2, long j);

    @Override // com.ss.android.ugc.aweme.feature.api.IMLDataCenterService
    public abstract /* synthetic */ void checkAndInit();

    @Override // com.ss.android.ugc.aweme.feature.api.IMLDataCenterService
    public abstract /* synthetic */ AbstractC19939512tC createAwemeFeatureInfo(String str);

    @Override // com.ss.android.ugc.aweme.feature.api.IMLDataCenterService
    public abstract /* synthetic */ ConcurrentHashMap<String, String> fetchStrategyPortraitsForColdBoot(String str);

    @Override // com.ss.android.ugc.aweme.feature.api.IMLDataCenterService
    public abstract /* synthetic */ boolean fillFeatures(SmartServiceConfig smartServiceConfig, SmartInputData smartInputData);

    @Override // com.ss.android.ugc.aweme.feature.api.IMLDataCenterService
    public abstract /* synthetic */ String getAdExtPortraits(String str, String str2);

    @Override // com.ss.android.ugc.aweme.feature.api.IMLDataCenterService
    public abstract /* synthetic */ void onAppLogEvent(String str, JSONObject jSONObject, String str2);

    @Override // com.ss.android.ugc.aweme.feature.api.IMLDataCenterService
    public abstract /* synthetic */ void updateCombineTrackInfo(String str, FeatureCombineTypeConfig featureCombineTypeConfig, SmartInputData smartInputData, boolean z);

    public static final boolean getDebug() {
        Companion.getClass();
        return debug;
    }

    @JvmStatic
    public static final IMLDataCenterService instance() {
        Companion.getClass();
        return C19940212tJ.LIZ;
    }
}
