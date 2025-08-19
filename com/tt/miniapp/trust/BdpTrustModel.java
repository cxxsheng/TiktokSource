package com.tt.miniapp.trust;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpTrustModel {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("exclude_scene")
    public Set<String> excludeScene;

    @SerializedName(Scene.SCENE_SERVICE)
    public Set<String> scene;

    @SerializedName("style")
    public String style = "";

    @SerializedName("text_config")
    public ArrayList<String> textConfig;

    public final boolean getEnable() {
        return this.enable;
    }

    public final Set<String> getExcludeScene() {
        return this.excludeScene;
    }

    public final Set<String> getScene() {
        return this.scene;
    }

    public final String getStyle() {
        return this.style;
    }

    public final ArrayList<String> getTextConfig() {
        return this.textConfig;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setExcludeScene(Set<String> set) {
        this.excludeScene = set;
    }

    public final void setScene(Set<String> set) {
        this.scene = set;
    }

    public final void setTextConfig(ArrayList<String> arrayList) {
        this.textConfig = arrayList;
    }

    public final void setStyle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.style = str;
    }
}
