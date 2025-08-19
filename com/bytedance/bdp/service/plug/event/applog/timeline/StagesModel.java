package com.bytedance.bdp.service.plug.event.applog.timeline;

import com.google.gson.annotations.SerializedName;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class StagesModel {

    @SerializedName("get_params")
    public Set<String> getParams;

    @SerializedName("match_params")
    public JSONObject matchParams;

    @SerializedName("name")
    public String name = "";

    @SerializedName("index_params")
    public Set<String> indexParams = new HashSet();

    public final Set<String> getGetParams() {
        return this.getParams;
    }

    public final Set<String> getIndexParams() {
        return this.indexParams;
    }

    public final JSONObject getMatchParams() {
        return this.matchParams;
    }

    public final String getName() {
        return this.name;
    }

    public final void setGetParams(Set<String> set) {
        this.getParams = set;
    }

    public final void setMatchParams(JSONObject jSONObject) {
        this.matchParams = jSONObject;
    }

    public final void setIndexParams(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.indexParams = set;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }
}
