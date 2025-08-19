package com.ss.android.ugc.aweme.following.qa.profile;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes40.dex */
public final class QASubTitleResponse extends BaseResponse {

    @SerializedName("landing_tab")
    public Integer landingTab;

    @SerializedName("entrance_subtitle_text")
    public String subtitleText;

    public final Integer getLandingTab() {
        return this.landingTab;
    }

    public final String getSubtitleText() {
        return this.subtitleText;
    }

    public final void setLandingTab(Integer num) {
        this.landingTab = num;
    }

    public final void setSubtitleText(String str) {
        this.subtitleText = str;
    }
}
