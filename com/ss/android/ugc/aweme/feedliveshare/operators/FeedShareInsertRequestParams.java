package com.ss.android.ugc.aweme.feedliveshare.operators;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareAwemeSimpleInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedShareInsertRequestParams {
    public final String currentAid;
    public final int index;
    public final FeedShareAwemeSimpleInfo insertExtra;

    public final String getCurrentAid() {
        return this.currentAid;
    }

    public final int getIndex() {
        return this.index;
    }

    public final FeedShareAwemeSimpleInfo getInsertExtra() {
        return this.insertExtra;
    }

    public final boolean isValide() {
        if (this.insertExtra.getAweme_id() == null || this.currentAid.length() <= 0) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedShareInsertRequestParams: insertExtra = ");
        sb.append(this.insertExtra);
        sb.append(", index = ");
        sb.append(this.index);
        sb.append(", currentAid = ");
        sb.append(this.currentAid);
        return StringBuilderCache.release(sb);
    }

    public FeedShareInsertRequestParams(FeedShareAwemeSimpleInfo insertExtra, int i, String currentAid) {
        Intrinsics.checkNotNullParameter(insertExtra, "insertExtra");
        Intrinsics.checkNotNullParameter(currentAid, "currentAid");
        this.insertExtra = insertExtra;
        this.index = i;
        this.currentAid = currentAid;
    }
}
