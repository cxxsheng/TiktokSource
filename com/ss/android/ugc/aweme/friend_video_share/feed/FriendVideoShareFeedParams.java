package com.ss.android.ugc.aweme.friend_video_share.feed;

import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;

/* loaded from: classes19.dex */
public final class FriendVideoShareFeedParams extends DetailFeedParam {
    public Boolean autoOpenSharePanel;
    public String fallbackSchema;

    public final Boolean getAutoOpenSharePanel() {
        return this.autoOpenSharePanel;
    }

    public final String getFallbackSchema() {
        return this.fallbackSchema;
    }

    public final void setAutoOpenSharePanel(Boolean bool) {
        this.autoOpenSharePanel = bool;
    }

    public final void setFallbackSchema(String str) {
        this.fallbackSchema = str;
    }
}
