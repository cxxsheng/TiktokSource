package com.ss.android.ugc.aweme.feedliveshare.api.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes36.dex */
public final class FeedShareAwemeSimpleInfo {
    public final Long aweme_id;
    public final int aweme_type;

    public final Long getAweme_id() {
        return this.aweme_id;
    }

    public final int getAweme_type() {
        return this.aweme_type;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme_id:");
        sb.append(this.aweme_id);
        sb.append(", aweme_type:");
        sb.append(this.aweme_type);
        return StringBuilderCache.release(sb);
    }

    public FeedShareAwemeSimpleInfo(Long l, int i) {
        this.aweme_id = l;
        this.aweme_type = i;
    }
}
