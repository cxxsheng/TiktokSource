package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes22.dex */
public final class HotSpotTimeLineItemVideo implements Serializable {

    @SerializedName("item_id")
    public long awemeId;

    public final long getAwemeId() {
        return this.awemeId;
    }

    public final void setAwemeId(long j) {
        this.awemeId = j;
    }
}
