package com.ss.android.ugc.aweme.goldbooster_api.popup;

import X.C1144940fn7;
import X.C1144960fn9;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes19.dex */
public final class RequestActionParams extends C1144960fn9 {
    public static final C1144940fn7 Companion = new Object() { // from class: X.0fn7
    };

    @SerializedName("params")
    public final JsonElement jsonElement;

    @SerializedName("method")
    public final int method;

    @SerializedName("url")
    public final String url;

    public final JsonElement getJsonElement() {
        return this.jsonElement;
    }

    public final int getMethod() {
        return this.method;
    }

    public final String getUrl() {
        return this.url;
    }

    public RequestActionParams() {
        this(-1, null, null);
    }

    public RequestActionParams(int i, String str, JsonElement jsonElement) {
        this.method = i;
        this.url = str;
        this.jsonElement = jsonElement;
    }
}
