package com.ss.android.ugc.aweme.search.tabguide.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class TabGuideDataFromByteSync implements Serializable {

    @SerializedName("guide_icon_info")
    public final GuideIconInfo guideIconInfo;

    @SerializedName("keyword")
    public final String keyword;

    @SerializedName("logid")
    public final String logid;

    public final GuideIconInfo getGuideIconInfo() {
        return this.guideIconInfo;
    }

    public final String getKeyword() {
        return this.keyword;
    }

    public final String getLogid() {
        return this.logid;
    }
}
