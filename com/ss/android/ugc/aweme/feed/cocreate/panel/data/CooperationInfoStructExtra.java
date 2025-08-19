package com.ss.android.ugc.aweme.feed.cocreate.panel.data;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes45.dex */
public final class CooperationInfoStructExtra implements Serializable {

    @SerializedName("author_mix_follower_count")
    public final long authorFollowCount;

    @SerializedName("is_cooperation")
    public final int isCooperation;

    public final long getAuthorFollowCount() {
        return this.authorFollowCount;
    }

    public final int isCooperation() {
        return this.isCooperation;
    }
}
