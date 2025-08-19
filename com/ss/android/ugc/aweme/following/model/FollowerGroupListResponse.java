package com.ss.android.ugc.aweme.following.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes2.dex */
public final class FollowerGroupListResponse implements Serializable {

    @SerializedName("followers")
    public final List<User> followers = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("has_more")
    public final boolean hasMore;

    @SerializedName("next_offset")
    public final int offset;

    @SerializedName("status_code")
    public final int statusCode;

    public final List<User> getFollowers() {
        return this.followers;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final int getOffset() {
        return this.offset;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }
}
