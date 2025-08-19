package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class AwardAtmosphere implements Serializable {

    @SerializedName("frame_url")
    public final String frameUrl;

    @SerializedName("title_url")
    public final String titleUrl;

    public final String getFrameUrl() {
        return this.frameUrl;
    }

    public final String getTitleUrl() {
        return this.titleUrl;
    }
}
