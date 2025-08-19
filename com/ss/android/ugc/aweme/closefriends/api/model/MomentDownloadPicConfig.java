package com.ss.android.ugc.aweme.closefriends.api.model;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes19.dex */
public final class MomentDownloadPicConfig {

    @SerializedName("fallback")
    public MomentDownloadPicConfigModel LIZ;

    @SerializedName("styles")
    public Map<String, MomentDownloadPicConfigModel> LIZIZ;

    public final MomentDownloadPicConfigModel getFallback() {
        return this.LIZ;
    }

    public final Map<String, MomentDownloadPicConfigModel> getStyles() {
        return this.LIZIZ;
    }
}
