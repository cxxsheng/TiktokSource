package com.ss.android.ugc.aweme.ml.impl.profile;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;

/* loaded from: classes36.dex */
public class SmartProfilePreloadExperiment$SmartProfilePreloadMLModel extends SmartSceneConfig {

    @SerializedName("threshold_comment")
    public int commentThreshold;

    @SerializedName("threshold_like")
    public int likeThreshold;

    @SerializedName("package")
    public String packageUrl;

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartProfilePreloadExperiment$SmartProfilePreloadMLModel() {
        this.outType = "classify";
        this.nextRealCnt = 2;
        PortraitFilterConfig filters = getFilters();
        if (filters != null) {
            filters.setUseInInit(true);
        }
    }
}
