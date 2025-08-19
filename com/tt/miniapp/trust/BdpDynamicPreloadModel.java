package com.tt.miniapp.trust;

import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpDynamicPreloadModel {

    @SerializedName("launchFroms")
    public Set<String> launchFroms;

    @SerializedName("mpIds")
    public Set<String> mpIds;

    @SerializedName("scenes")
    public Set<String> scenes;

    @SerializedName("condition")
    public String condition = "";

    @SerializedName("schema")
    public String schema = "";

    public final String getCondition() {
        return this.condition;
    }

    public final Set<String> getLaunchFroms() {
        return this.launchFroms;
    }

    public final Set<String> getMpIds() {
        return this.mpIds;
    }

    public final Set<String> getScenes() {
        return this.scenes;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final void setLaunchFroms(Set<String> set) {
        this.launchFroms = set;
    }

    public final void setMpIds(Set<String> set) {
        this.mpIds = set;
    }

    public final void setScenes(Set<String> set) {
        this.scenes = set;
    }

    public final void setCondition(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.condition = str;
    }

    public final void setSchema(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.schema = str;
    }
}
