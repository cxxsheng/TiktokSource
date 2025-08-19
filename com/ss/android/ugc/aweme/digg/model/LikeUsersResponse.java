package com.ss.android.ugc.aweme.digg.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* loaded from: classes33.dex */
public final class LikeUsersResponse extends BaseResponse {

    @SerializedName("has_more")
    public boolean a;

    @SerializedName("max_cursor")
    public long b;

    @SerializedName("min_cursor")
    public long c;

    @SerializedName("user_list")
    public List<User> d;

    @SerializedName("hotsoon_filtered_count")
    public int e;

    @SerializedName("hotsoon_has_more")
    public int f;

    @SerializedName("hotsoon_text")
    public String g;

    @SerializedName("aweme_filtered_count")
    public int h;

    @SerializedName("favorite_list_text_type")
    public int i = -1;

    @SerializedName("favorite_list_text")
    public String j = "";

    @SerializedName("total_count")
    public long k;

    @SerializedName("insert_digg_canceled")
    public int l;

    public final int LJJLIIIJLJLI() {
        return this.h;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.j;
    }

    public final int LJJLIIJ() {
        return this.i;
    }

    public final int LJJLJ() {
        return this.e;
    }

    public final int LJJLJLI() {
        return this.f;
    }

    public final String LJJLL() {
        return this.g;
    }

    public final int LJJZ() {
        return this.l;
    }

    public final long LJJZZI() {
        return this.k;
    }

    public final List<User> LJJZZIII() {
        return this.d;
    }

    public final boolean getHasMore() {
        return this.a;
    }

    public final long getMaxCursor() {
        return this.b;
    }

    public final long getMinCursor() {
        return this.c;
    }
}
