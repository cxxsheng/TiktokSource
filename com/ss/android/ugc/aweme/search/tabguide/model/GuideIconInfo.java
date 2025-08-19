package com.ss.android.ugc.aweme.search.tabguide.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes20.dex */
public final class GuideIconInfo implements Serializable {

    @SerializedName("bubble_style_type")
    public final int bubbleStyleType;

    @SerializedName("global_exit_info")
    public final ExitInfo globalExitInfo;

    @SerializedName("icon_list")
    public final List<IconInfo> iconList;

    public final int getBubbleStyleType() {
        return this.bubbleStyleType;
    }

    public final ExitInfo getGlobalExitInfo() {
        return this.globalExitInfo;
    }

    public final List<IconInfo> getIconList() {
        return this.iconList;
    }
}
