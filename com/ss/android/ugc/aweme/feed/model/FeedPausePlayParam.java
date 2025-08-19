package com.ss.android.ugc.aweme.feed.model;

/* loaded from: classes28.dex */
public final class FeedPausePlayParam extends FeedPlayBaseParam {
    public Long currentPosition;
    public Boolean isPauseCompleted;
    public String reactSessionId;

    public final Long LIZJ() {
        return this.currentPosition;
    }

    public final String LIZLLL() {
        return this.reactSessionId;
    }

    public final Boolean isPauseCompleted() {
        return this.isPauseCompleted;
    }

    public FeedPausePlayParam(Long l, String str, String str2, Boolean bool) {
        this.isPauseCompleted = bool;
        this.reactSessionId = str2;
        this.currentPosition = l;
        LIZIZ(str);
    }
}
