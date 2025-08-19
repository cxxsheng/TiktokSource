package com.ss.android.ugc.aweme.miniapp_impl.abtest.model;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpPoiDymPluginAppConfig {

    @SerializedName("bdp_miniapp_version")
    public int bdpMiniAppVersion;

    @SerializedName("render_type")
    public String renderType = "";

    @SerializedName(Scene.SCENE_SERVICE)
    public List<String> scene = new ArrayList();

    @SerializedName("start_page")
    public Map<String, String> startPage = new HashMap();

    public final int getBdpMiniAppVersion() {
        return this.bdpMiniAppVersion;
    }

    public final String getRenderType() {
        return this.renderType;
    }

    public final List<String> getScene() {
        return this.scene;
    }

    public final Map<String, String> getStartPage() {
        return this.startPage;
    }

    public final void setBdpMiniAppVersion(int i) {
        this.bdpMiniAppVersion = i;
    }

    public final void setRenderType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.renderType = str;
    }

    public final void setScene(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.scene = list;
    }

    public final void setStartPage(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.startPage = map;
    }
}
