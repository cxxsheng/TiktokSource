package com.ss.android.ugc.aweme.teen.homepage.api.setting;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public final class TeenRecommendChannelExploreMorePopoverSettingsModel {

    @SerializedName("feed_channel_panel_ui_adaptation")
    public final boolean LIZ = true;

    @SerializedName("feed_channel_panel_data_least_count")
    public final int LIZIZ = 4;

    @SerializedName("feed_channel_panel_init_show_max_count")
    public final int LIZJ = 8;

    @SerializedName("feed_channel_panel_expand_show_max_count")
    public final int LIZLLL = 16;

    @SerializedName("feed_channel_play_completed_limit")
    public final double LJ = 0.1d;

    @SerializedName("feed_channel_continuous_play_uncompleted_count")
    public final int LJFF = 4;

    @SerializedName("feed_channel_continuous_played_count")
    public final int LJI = 30;

    public final int getFeedChannelContinuousPlayUncompletedCount() {
        return this.LJFF;
    }

    public final int getFeedChannelContinuousPlayedCount() {
        return this.LJI;
    }

    public final int getFeedChannelPanelDataLeastCount() {
        return this.LIZIZ;
    }

    public final int getFeedChannelPanelExpandShowMaxCount() {
        return this.LIZLLL;
    }

    public final int getFeedChannelPanelInitShowMaxCount() {
        return this.LIZJ;
    }

    public final double getFeedChannelPlayCompletedLimit() {
        return this.LJ;
    }
}
