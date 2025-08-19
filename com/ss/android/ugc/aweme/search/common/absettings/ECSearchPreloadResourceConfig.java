package com.ss.android.ugc.aweme.search.common.absettings;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes17.dex */
public final class ECSearchPreloadResourceConfig implements Serializable {

    @SerializedName("config")
    public final ECSearchPreloadResourceItem config;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String scene;

    public final ECSearchPreloadResourceItem getConfig() {
        return this.config;
    }

    public final String getScene() {
        return this.scene;
    }
}
