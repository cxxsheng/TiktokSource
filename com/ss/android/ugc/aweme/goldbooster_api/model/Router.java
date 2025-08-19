package com.ss.android.ugc.aweme.goldbooster_api.model;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes.dex */
public final class Router {

    @SerializedName("proxy")
    public final Map<String, String> proxy;

    public final Map<String, String> getProxy() {
        return this.proxy;
    }

    public Router() {
        this(null);
    }

    public Router(Map<String, String> map) {
        this.proxy = map;
    }
}
