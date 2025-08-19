package com.bytedance.android.livesdk.model;

import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.List;

/* loaded from: classes52.dex */
public final class SingleLiveApiConfig {

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String LIZ = "";

    @SerializedName("retryable_codes")
    public List<Integer> LIZIZ;

    public final String getPath() {
        return this.LIZ;
    }

    public final List<Integer> getRetryableCodes() {
        return this.LIZIZ;
    }
}
