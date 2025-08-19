package com.ss.android.ugc.aweme.ml.ab;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.video.preload.model.PreloadStrategyConfig;
import java.util.List;

/* loaded from: classes36.dex */
public final class PreloadStrategyV2Config {

    @SerializedName("default")
    public int defaultIndex;

    @SerializedName("lable_index_mapping")
    public List<String> lableIndexMapping;

    @SerializedName("plan")
    public PreloadStrategyConfig[] plans;

    public final int getDefaultIndex() {
        return this.defaultIndex;
    }

    public final List<String> getLableIndexMapping() {
        return this.lableIndexMapping;
    }

    public final PreloadStrategyConfig[] getPlans() {
        return this.plans;
    }

    public String toString() {
        return super.toString();
    }

    public final void setDefaultIndex(int i) {
        this.defaultIndex = i;
    }

    public final void setLableIndexMapping(List<String> list) {
        this.lableIndexMapping = list;
    }

    public final void setPlans(PreloadStrategyConfig[] preloadStrategyConfigArr) {
        this.plans = preloadStrategyConfigArr;
    }
}
