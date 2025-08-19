package com.ss.android.ugc.aweme.feed.foldfeed;

import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;

/* loaded from: classes17.dex */
public final class FamiliarFoldFeedParam extends DetailFeedParam {
    public long cursor;
    public int level = 5;

    public final long getCursor() {
        return this.cursor;
    }

    public final int getLevel() {
        return this.level;
    }

    public final void setCursor(long j) {
        this.cursor = j;
    }

    public final void setLevel(int i) {
        this.level = i;
    }
}
