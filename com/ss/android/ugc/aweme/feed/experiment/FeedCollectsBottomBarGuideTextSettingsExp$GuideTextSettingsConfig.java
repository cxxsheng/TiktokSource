package com.ss.android.ugc.aweme.feed.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public final class FeedCollectsBottomBarGuideTextSettingsExp$GuideTextSettingsConfig {

    @SerializedName("min_follower_count")
    public final int count;

    @SerializedName("format_text")
    public final String text;

    public final int getCount() {
        return this.count;
    }

    public final String getText() {
        return this.text;
    }

    public FeedCollectsBottomBarGuideTextSettingsExp$GuideTextSettingsConfig() {
        this("%1$s人关注", 50);
    }

    public FeedCollectsBottomBarGuideTextSettingsExp$GuideTextSettingsConfig(String str, int i) {
        this.text = str;
        this.count = i;
    }
}
