package com.ss.android.ugc.aweme.ai.data;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes.dex */
public final class AiGuideInfo {

    @SerializedName("guide_tab_list")
    public final List<GuideTab> guideTabList;

    public final List<GuideTab> getGuideTabList() {
        return this.guideTabList;
    }

    public AiGuideInfo() {
        this(null);
    }

    public AiGuideInfo(List<GuideTab> list) {
        this.guideTabList = list;
    }
}
