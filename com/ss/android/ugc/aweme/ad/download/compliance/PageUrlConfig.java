package com.ss.android.ugc.aweme.ad.download.compliance;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* loaded from: classes45.dex */
public final class PageUrlConfig {

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("rules")
    public final Map<String, List<String>> rules;

    public final boolean getEnable() {
        return this.enable;
    }

    public final Map<String, List<String>> getRules() {
        return this.rules;
    }

    public PageUrlConfig() {
        this(true, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PageUrlConfig(boolean z, Map<String, ? extends List<String>> map) {
        this.enable = z;
        this.rules = map;
    }
}
