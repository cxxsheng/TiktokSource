package com.bytedance.android.livesdk.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes34.dex */
public final class LiveFansGroupShareConfig {

    @SerializedName("panel_resource_url")
    public String LIZ = "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/fans_group_share_resource_panel.png";

    @SerializedName("im_resource_url")
    public String LIZIZ = "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/fans_group_share_resource_im.png";

    @SerializedName("show_count_whole_live")
    public int LIZJ = 2;

    @SerializedName("bubble_show_max_count")
    public int LIZLLL = 3;

    @SerializedName("panel_placeholder_text")
    public String LJ = "快来直播间和pk主播一起玩耍吧";

    @SerializedName("panel_title_text")
    public String LJFF = "已为你选中粉丝群，一键召唤粉丝";

    @SerializedName("share_animation_interval")
    public int LJI = 10;

    public final int getBubbleShowMaxCount() {
        return this.LIZLLL;
    }

    public final String getImResourceUrl() {
        return this.LIZIZ;
    }

    public final String getPanelPlaceholderText() {
        return this.LJ;
    }

    public final String getPanelResourceUrl() {
        return this.LIZ;
    }

    public final String getPanelTitleText() {
        return this.LJFF;
    }

    public final int getShareAnimationInterval() {
        return this.LJI;
    }

    public final int getShowCountWholeLive() {
        return this.LIZJ;
    }
}
