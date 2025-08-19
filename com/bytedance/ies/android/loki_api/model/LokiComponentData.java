package com.bytedance.ies.android.loki_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LokiComponentData implements Serializable {

    @SerializedName(alternate = {"data"}, value = "business_data")
    @JsonAdapter(JsonToStringAdapter.class)
    public String businessData;
    public String componentAccessKey;
    public int componentIndex;

    @SerializedName("component_type")
    public int componentType;

    @SerializedName("host_data")
    public Map<String, Object> hostData;

    @SerializedName("layout")
    public LokiLayoutParams layout;

    @SerializedName("loki_scene")
    public String scene;

    @SerializedName(alternate = {"url"}, value = "template_url")
    public String templateUrl;

    @SerializedName("type")
    public String type = "";

    @SerializedName("component_id")
    public String componentId = "";

    public final String getBusinessData() {
        return this.businessData;
    }

    public final String getComponentAccessKey() {
        return this.componentAccessKey;
    }

    public final String getComponentId() {
        return this.componentId;
    }

    public final int getComponentIndex() {
        return this.componentIndex;
    }

    public final int getComponentType() {
        return this.componentType;
    }

    public final Map<String, Object> getHostData() {
        return this.hostData;
    }

    public final LokiLayoutParams getLayout() {
        return this.layout;
    }

    public final String getScene() {
        return this.scene;
    }

    public final String getTemplateUrl() {
        return this.templateUrl;
    }

    public final String getType() {
        return this.type;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LokiComponentData{id = ");
        sb.append(this.componentId);
        sb.append(", component_type = ");
        sb.append(this.componentType);
        sb.append(", ");
        sb.append("type = ");
        sb.append(this.type);
        sb.append(", url = ");
        sb.append(this.templateUrl);
        sb.append(", data = ");
        sb.append(this.businessData);
        sb.append(", ");
        sb.append("scene = ");
        sb.append(this.scene);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setBusinessData(String str) {
        this.businessData = str;
    }

    public final void setComponentAccessKey(String str) {
        this.componentAccessKey = str;
    }

    public final void setComponentIndex(int i) {
        this.componentIndex = i;
    }

    public final void setComponentType(int i) {
        this.componentType = i;
    }

    public final void setHostData(Map<String, Object> map) {
        this.hostData = map;
    }

    public final void setLayout(LokiLayoutParams lokiLayoutParams) {
        this.layout = lokiLayoutParams;
    }

    public final void setScene(String str) {
        this.scene = str;
    }

    public final void setTemplateUrl(String str) {
        this.templateUrl = str;
    }

    public final void setComponentId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.componentId = str;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }
}
