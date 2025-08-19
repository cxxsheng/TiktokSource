package com.ss.android.ugc.aweme.ai.data;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public final class GuideOption {

    @SerializedName("guide_option_desc")
    public final String guideOptionDesc;

    @SerializedName("guide_option_name")
    public final String guideOptionName;

    public final String getGuideOptionDesc() {
        return this.guideOptionDesc;
    }

    public final String getGuideOptionName() {
        return this.guideOptionName;
    }

    public GuideOption() {
        this(null, null);
    }

    public GuideOption(String str, String str2) {
        this.guideOptionName = str;
        this.guideOptionDesc = str2;
    }
}
