package com.ss.android.ugc.aweme.comment.model;

import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes18.dex */
public final class CommentVideoDescStruct extends Comment {
    public Aweme aweme;
    public String eventType;

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setEventType(String str) {
        this.eventType = str;
    }
}
