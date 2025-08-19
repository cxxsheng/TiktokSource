package com.ss.android.ugc.aweme.ai.data;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes.dex */
public final class GuideTab {

    @SerializedName("guide_options")
    public final List<GuideOption> guideOptions;

    @SerializedName("guide_tab")
    public final String guideTab;

    @SerializedName("guide_tab_desc")
    public final String guideTabDesc;

    public final List<GuideOption> getGuideOptions() {
        return this.guideOptions;
    }

    public final String getGuideTab() {
        return this.guideTab;
    }

    public final String getGuideTabDesc() {
        return this.guideTabDesc;
    }

    public GuideTab() {
        this(null, null, null);
    }

    public GuideTab(String str, String str2, List<GuideOption> list) {
        this.guideTab = str;
        this.guideTabDesc = str2;
        this.guideOptions = list;
    }
}
