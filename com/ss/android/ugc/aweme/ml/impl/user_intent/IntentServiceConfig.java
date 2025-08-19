package com.ss.android.ugc.aweme.ml.impl.user_intent;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;

/* loaded from: classes36.dex */
public final class IntentServiceConfig extends SmartSceneConfig {

    @SerializedName("put_result_to_feature_center")
    public boolean putResultToFeatureCenter;

    public final boolean getPutResultToFeatureCenter() {
        return this.putResultToFeatureCenter;
    }

    public final void setPutResultToFeatureCenter(boolean z) {
        this.putResultToFeatureCenter = z;
    }
}
