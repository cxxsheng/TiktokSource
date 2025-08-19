package com.ss.android.ugc.aweme.following.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes33.dex */
public class FollowingItemList extends BaseResponse {

    @SerializedName("max_time")
    public long b;

    @SerializedName("has_more")
    public boolean c;

    @SerializedName("total")
    public int d;

    @SerializedName("min_time")
    public long e;

    @SerializedName("offset")
    public int f;

    @SerializedName("vcd_count")
    public int h;

    @SerializedName("hotsoon_text")
    public String i;

    @SerializedName("hotsoon_has_more")
    public int j;

    @SerializedName("log_pb")
    public LogPbBean k;

    @SerializedName("store_page")
    public String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("mix_count")
    public int f10221m;
    public boolean n;
    public boolean o;

    @SerializedName("followings")
    public List<User> a = new ArrayList();

    @SerializedName("rec_has_more")
    public boolean g = true;

    public final String LJJLIIIJLJLI() {
        return this.i;
    }

    public final int LJJLIIIJLLLLLLLZ() {
        return this.f10221m;
    }

    public final boolean LJJLIIJ() {
        return this.g;
    }

    public final String LJJLJ() {
        return this.l;
    }

    public final int LJJLJLI() {
        return this.h;
    }

    public final List<User> getItems() {
        return this.a;
    }

    public final LogPbBean getLogPbBean() {
        return this.k;
    }

    public final long getMaxTime() {
        return this.b;
    }

    public final long getMinTime() {
        return this.e;
    }

    public final int getOffset() {
        return this.f;
    }

    public final int getTotal() {
        return this.d;
    }

    public final boolean isHasMore() {
        return this.c;
    }

    public final boolean LJJLL() {
        if (this.j == 1) {
            return true;
        }
        return false;
    }
}
