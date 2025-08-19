package com.ss.android.ugc.aweme.feed.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes28.dex */
public final class TopLiveRoomRank implements Serializable {

    @SerializedName("name")
    public String name;

    @SerializedName("rank")
    public Long rank;

    public final String getName() {
        return this.name;
    }

    public final Long getRank() {
        return this.rank;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setRank(Long l) {
        this.rank = l;
    }
}
