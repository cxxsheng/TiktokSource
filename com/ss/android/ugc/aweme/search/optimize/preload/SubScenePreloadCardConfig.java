package com.ss.android.ugc.aweme.search.optimize.preload;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Set;

/* loaded from: classes15.dex */
public final class SubScenePreloadCardConfig implements Serializable {

    @SerializedName("preload_cards")
    public final Set<PreloadCardConfig> preloadCardConfigs;

    @SerializedName("sub_scene")
    public final String subScene;

    public final Set<PreloadCardConfig> getPreloadCardConfigs() {
        return this.preloadCardConfigs;
    }

    public final String getSubScene() {
        return this.subScene;
    }
}
