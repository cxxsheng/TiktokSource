package com.ss.android.ugc.aweme.im.format.base.network;

import com.google.gson.annotations.SerializedName;
import kotlin.Deprecated;

/* loaded from: classes2.dex */
public class Extra {

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("now")
    public long now;

    @Deprecated(message = "")
    public static /* synthetic */ void getHasMore$annotations() {
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final long getNow() {
        return this.now;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setNow(long j) {
        this.now = j;
    }
}
