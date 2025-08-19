package com.ss.android.ugc.aweme.commerce.sdk.mall.service;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes.dex */
public final class MallNotPreloadSceneConfig implements Serializable {

    @SerializedName("not_preload_scene")
    public List<String> notPreloadScene = CollectionsKt__CollectionsKt.mutableListOf("push");

    public final List<String> getNotPreloadScene() {
        return this.notPreloadScene;
    }

    public final void setNotPreloadScene(List<String> list) {
        this.notPreloadScene = list;
    }
}
