package com.ss.android.ugc.aweme.feedliveshare.operators;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedShareReplaceRequestParams {
    public final String fromAwemeId;
    public final int fromIndex;
    public final String toAwemeId;
    public final int toAwemeType;

    public final String getFromAwemeId() {
        return this.fromAwemeId;
    }

    public final int getFromIndex() {
        return this.fromIndex;
    }

    public final String getToAwemeId() {
        return this.toAwemeId;
    }

    public final int getToAwemeType() {
        return this.toAwemeType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedShareReplaceRequestParams: fromIndex: ");
        sb.append(this.fromIndex);
        sb.append(", fromAwemeId: ");
        sb.append(this.fromAwemeId);
        sb.append(", toAwemeId,: ");
        sb.append(this.toAwemeId);
        sb.append(", toAwemeType: ");
        sb.append(this.toAwemeType);
        return StringBuilderCache.release(sb);
    }

    public FeedShareReplaceRequestParams(int i, String fromAwemeId, String toAwemeId, int i2) {
        Intrinsics.checkNotNullParameter(fromAwemeId, "fromAwemeId");
        Intrinsics.checkNotNullParameter(toAwemeId, "toAwemeId");
        this.fromIndex = i;
        this.fromAwemeId = fromAwemeId;
        this.toAwemeId = toAwemeId;
        this.toAwemeType = i2;
    }
}
