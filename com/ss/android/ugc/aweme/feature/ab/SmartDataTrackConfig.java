package com.ss.android.ugc.aweme.feature.ab;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes4.dex */
public class SmartDataTrackConfig {

    @SerializedName("configs")
    public List<OneSmartDataTrackConfig> configList;

    @SerializedName("configs_v2")
    public JsonObject configListV2;

    public final List<OneSmartDataTrackConfig> getConfigList() {
        return this.configList;
    }

    public final JsonObject getConfigListV2() {
        return this.configListV2;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmartDataTrackConfig{configList=");
        sb.append(this.configList);
        sb.append(", configListV2=");
        sb.append(this.configListV2);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setConfigList(List<OneSmartDataTrackConfig> list) {
        this.configList = list;
    }

    public final void setConfigListV2(JsonObject jsonObject) {
        this.configListV2 = jsonObject;
    }
}
