package com.ss.android.ugc.aweme.ml.ab;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.List;

/* loaded from: classes36.dex */
public class SmartCommentPreloadExperiment$SmartCommentPreloadMLModel extends SmartSceneConfig {

    @SerializedName("ad_specific_threshold")
    public Float adSpecificThreshold;

    @SerializedName("ignore_0")
    public boolean ignore0 = true;

    @SerializedName("more_scenes")
    public List<String> moreScenes;

    @SerializedName("package")
    public String packageUrl;

    @SerializedName("refresh_feeds_disable")
    public boolean refreshFeedsDisable;

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartCommentPreloadExperiment$SmartCommentPreloadMLModel() {
        this.outType = "classify";
        this.nextRealCnt = 2;
        PortraitFilterConfig filters = getFilters();
        if (filters != null) {
            filters.setUseInInit(true);
        }
    }
}
