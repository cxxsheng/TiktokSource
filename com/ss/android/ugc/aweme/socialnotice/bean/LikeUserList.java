package com.ss.android.ugc.aweme.socialnotice.bean;

import X.C399600Fet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LikeUserList extends BaseResponse {

    @SerializedName("user_list")
    public List<? extends User> a;

    @SerializedName("digg_list")
    public List<C399600Fet> b;

    @SerializedName("min_time")
    public long c;

    @SerializedName("max_time")
    public long d;

    @SerializedName("has_more")
    public boolean e;

    @SerializedName("total")
    public long f;

    @SerializedName("vcd_text")
    public String g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LikeUserList)) {
            return false;
        }
        LikeUserList likeUserList = (LikeUserList) obj;
        return Intrinsics.areEqual(this.a, likeUserList.a) && Intrinsics.areEqual(this.b, likeUserList.b) && this.c == likeUserList.c && this.d == likeUserList.d && this.e == likeUserList.e && this.f == likeUserList.f && Intrinsics.areEqual(this.g, likeUserList.g);
    }

    public final int hashCode() {
        List<? extends User> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<C399600Fet> list2 = this.b;
        int iHashCode2 = list2 == null ? 0 : list2.hashCode();
        long j = this.c;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.d;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        int i3 = this.e ? 1231 : 1237;
        long j3 = this.f;
        int i4 = (((i2 + i3) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str = this.g;
        return i4 + (str != null ? str.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LikeUserList(userList=");
        sb.append(this.a);
        sb.append(", diggList=");
        sb.append(this.b);
        sb.append(", minTime=");
        sb.append(this.c);
        sb.append(", maxTime=");
        sb.append(this.d);
        sb.append(", hasMore=");
        sb.append(this.e);
        sb.append(", total=");
        sb.append(this.f);
        sb.append(", vcdText=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C399600Fet> LJJLIIIJLJLI() {
        return this.b;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.g;
    }

    public final boolean getHasMore() {
        return this.e;
    }

    public final long getMaxTime() {
        return this.d;
    }

    public final long getMinTime() {
        return this.c;
    }

    public final long getTotal() {
        return this.f;
    }

    public final List<User> getUserList() {
        return this.a;
    }

    public LikeUserList(List<? extends User> list, List<C399600Fet> list2, long j, long j2, boolean z, long j3, String str) {
        this.a = list;
        this.b = list2;
        this.c = j;
        this.d = j2;
        this.e = z;
        this.f = j3;
        this.g = str;
    }
}
