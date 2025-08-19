package com.ss.android.ugc.aweme.following.model;

import X.C111J;
import X.C964380b5t;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.FollowerDetail;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes33.dex */
public class FollowerItemList extends BaseResponse {

    @SerializedName("max_time")
    public long b;

    @SerializedName("has_more")
    public boolean c;

    @SerializedName("total")
    public int d;

    @SerializedName("min_time")
    public long e;

    @SerializedName("mplatform_follower_count")
    public int f;

    @SerializedName("offset")
    public int g;

    @SerializedName("group_types")
    public List<Integer> i;

    @SerializedName("store_page")
    public String j;

    @SerializedName("mix_count")
    public int k;

    @SerializedName("mix_stat_info")
    public C111J l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("fans_diagnose_entrance")
    public C964380b5t f10219m;

    @SerializedName("followers_detail")
    public List<FollowerDetail> n;

    @SerializedName("hotsoon_has_more")
    public int o;

    @SerializedName("hotsoon_text")
    public String p;

    @SerializedName("vcd_count")
    public int q;

    @SerializedName("new_follower_uids")
    public List<String> r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10220t;

    @SerializedName("followers")
    public List<User> a = new ArrayList();

    @SerializedName("rec_has_more")
    public boolean h = true;

    public final C964380b5t LJJLIIIJLJLI() {
        return this.f10219m;
    }

    public final List<Integer> LJJLIIIJLLLLLLLZ() {
        return this.i;
    }

    public final String LJJLIIJ() {
        return this.p;
    }

    public final int LJJLJ() {
        return this.k;
    }

    public final C111J LJJLJLI() {
        return this.l;
    }

    public final List<String> LJJLL() {
        return this.r;
    }

    public final String LJJZ() {
        return this.j;
    }

    public final int LJJZZI() {
        return this.q;
    }

    public final boolean LJLI() {
        return this.h;
    }

    public final List<User> getItems() {
        return this.a;
    }

    public final long getMaxTime() {
        return this.b;
    }

    public final long getMinTime() {
        return this.e;
    }

    public final int getOffset() {
        return this.g;
    }

    public final int getTotal() {
        return this.d;
    }

    public final boolean isHasMore() {
        return this.c;
    }

    public final boolean LJJZZIII() {
        if (this.o == 1) {
            return true;
        }
        return false;
    }

    public final void LJLIIL(int i) {
        this.o = i;
    }

    public final void LJLIL(String str) {
        this.p = str;
    }

    public final void setHasMore(boolean z) {
        this.c = z;
    }

    public final void setItems(List<User> list) {
        this.a = list;
    }

    public final void setMaxTime(long j) {
        this.b = j;
    }

    public final void setMinTime(long j) {
        this.e = j;
    }

    public final void setOffset(int i) {
        this.g = i;
    }

    public final void setTotal(int i) {
        this.d = i;
    }
}
