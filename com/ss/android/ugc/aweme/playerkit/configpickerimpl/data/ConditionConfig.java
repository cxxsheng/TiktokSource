package com.ss.android.ugc.aweme.playerkit.configpickerimpl.data;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* loaded from: classes36.dex */
public class ConditionConfig {

    @SerializedName("client_filter_requirement")
    public Map<String, List<String>> LIZ;

    @SerializedName("server_filter_requirement")
    public Map<String, List<String>> LIZIZ;

    @SerializedName("config")
    public JsonElement LIZJ;

    public final Map<String, List<String>> LIZ() {
        return this.LIZ;
    }

    public final JsonElement LIZIZ() {
        return this.LIZJ;
    }

    public final Map<String, List<String>> LIZLLL() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        int size;
        Map<String, List<String>> map = this.LIZ;
        int size2 = 0;
        if (map == null) {
            size = 0;
        } else {
            size = map.size();
        }
        Map<String, List<String>> map2 = this.LIZIZ;
        if (map2 != null) {
            size2 = map2.size();
        }
        return size + size2;
    }
}
