package com.bytedance.sdk.openadsdk.downloadnew.core;

import org.json.JSONObject;

/* loaded from: classes35.dex */
public class TTDownloadEventModel {
    public JSONObject b;
    public String fo;
    public String yv;
    public JSONObject z;

    public JSONObject getExtJson() {
        return this.z;
    }

    public String getLabel() {
        return this.fo;
    }

    public JSONObject getMaterialMeta() {
        return this.b;
    }

    public String getTag() {
        return this.yv;
    }

    public static TTDownloadEventModel builder() {
        return new TTDownloadEventModel();
    }

    public TTDownloadEventModel setExtJson(JSONObject jSONObject) {
        this.z = jSONObject;
        return this;
    }

    public TTDownloadEventModel setLabel(String str) {
        this.fo = str;
        return this;
    }

    public TTDownloadEventModel setMaterialMeta(JSONObject jSONObject) {
        this.b = jSONObject;
        return this;
    }

    public TTDownloadEventModel setTag(String str) {
        this.yv = str;
        return this;
    }
}
