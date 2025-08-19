package com.ss.android.ugc.aweme.shortvideo.publish;

import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SmartCompileModel {

    @SerializedName("enable")
    public List<String> enable;

    @SerializedName("package_url")
    public String packageUrl;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene;

    @SerializedName("smart_config")
    public JsonObject smartConfig;

    @SerializedName("type")
    public int type;

    public final List<String> getEnable() {
        return this.enable;
    }

    public final String getPackageUrl() {
        return this.packageUrl;
    }

    public final String getScene() {
        return this.scene;
    }

    public final JsonObject getSmartConfig() {
        return this.smartConfig;
    }

    public final int getType() {
        return this.type;
    }

    public final void setPackageUrl(String str) {
        this.packageUrl = str;
    }

    public final void setSmartConfig(JsonObject jsonObject) {
        this.smartConfig = jsonObject;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setEnable(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.enable = list;
    }

    public final void setScene(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.scene = str;
    }

    public SmartCompileModel(String scene, int i, String str, List<String> enable) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(enable, "enable");
        this.scene = scene;
        this.type = i;
        this.packageUrl = str;
        this.enable = enable;
    }
}
