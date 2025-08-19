package com.bytedance.android.shopping.feed.repository.api;

import X.C340500DGj;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes53.dex */
public final class InnerProductScene implements Serializable {
    public static final C340500DGj Companion = new Object() { // from class: X.0DGj
    };

    @SerializedName("scene_param")
    public Map<String, String> sceneParam;

    @SerializedName("scene_type")
    public int sceneType;

    public final Map<String, String> getSceneParam() {
        return this.sceneParam;
    }

    public final int getSceneType() {
        return this.sceneType;
    }

    public final void setSceneParam(Map<String, String> map) {
        this.sceneParam = map;
    }

    public final void setSceneType(int i) {
        this.sceneType = i;
    }
}
