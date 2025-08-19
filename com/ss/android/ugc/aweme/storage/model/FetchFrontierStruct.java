package com.ss.android.ugc.aweme.storage.model;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes33.dex */
public final class FetchFrontierStruct implements Serializable {

    @SerializedName(Scene.SCENE_SERVICE)
    public final int sceneType;

    public final int getSceneType() {
        return this.sceneType;
    }
}
