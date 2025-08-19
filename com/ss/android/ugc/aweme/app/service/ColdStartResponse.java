package com.ss.android.ugc.aweme.app.service;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes20.dex */
public final class ColdStartResponse extends BaseResponse {

    @SerializedName("data")
    public JsonObject a;

    public final JsonObject getData() {
        return this.a;
    }

    public final String LJJLIIJ() {
        JsonElement jsonElement;
        String asString;
        JsonObject jsonObject = this.a;
        if (jsonObject == null || (jsonElement = jsonObject.get("query_schema")) == null || (asString = jsonElement.getAsString()) == null) {
            return "";
        }
        return asString;
    }

    public final JsonObject LJJLIIIJLJLI() {
        String asString;
        JsonElement jsonElement;
        try {
            JsonParser jsonParser = new JsonParser();
            JsonObject jsonObject = this.a;
            if (jsonObject != null && (jsonElement = jsonObject.get("client_extra")) != null) {
                asString = jsonElement.getAsString();
            } else {
                asString = null;
            }
            return jsonParser.parse(asString).getAsJsonObject();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.se.col28", "gexpar34", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final JsonObject LJJLIIIJLLLLLLLZ() {
        String asString;
        JsonElement jsonElement;
        try {
            JsonParser jsonParser = new JsonParser();
            JsonObject jsonObject = this.a;
            if (jsonObject != null && (jsonElement = jsonObject.get("guide_reference")) != null) {
                asString = jsonElement.getAsString();
            } else {
                asString = null;
            }
            return jsonParser.parse(asString).getAsJsonObject();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.se.col28", "gguref8", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
