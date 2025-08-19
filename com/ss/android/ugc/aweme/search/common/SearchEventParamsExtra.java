package com.ss.android.ugc.aweme.search.common;

import X.C1171130gTM;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes20.dex */
public final class SearchEventParamsExtra implements Serializable {
    public static final C1171130gTM Companion = new C1171130gTM();

    @SerializedName("one_time_params")
    public Map<String, Object> oneTimeParams;

    @SerializedName("permanent_params")
    public Map<String, Object> permanentParams;

    public final Map<String, Object> getOneTimeParams() {
        return this.oneTimeParams;
    }

    public final Map<String, Object> getPermanentParams() {
        return this.permanentParams;
    }

    public final void setOneTimeParams(Map<String, Object> map) {
        this.oneTimeParams = map;
    }

    public final void setPermanentParams(Map<String, Object> map) {
        this.permanentParams = map;
    }
}
