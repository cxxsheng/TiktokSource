package com.ss.android.ugc.aweme.live.livesearch.model;

import X.C2080607yj;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SearchUserResponse extends BaseResponse {

    @SerializedName("type")
    public final int a;

    @SerializedName("user_list")
    public final List<C2080607yj> b;

    @SerializedName("cursor")
    public final long c;

    @SerializedName("has_more")
    public final boolean d;

    @SerializedName("input_keyword")
    public final String e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchUserResponse)) {
            return false;
        }
        SearchUserResponse searchUserResponse = (SearchUserResponse) obj;
        return this.a == searchUserResponse.a && Intrinsics.areEqual(this.b, searchUserResponse.b) && this.c == searchUserResponse.c && this.d == searchUserResponse.d && Intrinsics.areEqual(this.e, searchUserResponse.e);
    }

    public final int hashCode() {
        int i = this.a * 31;
        List<C2080607yj> list = this.b;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.c;
        int i2 = (((((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.d ? 1231 : 1237)) * 31;
        String str = this.e;
        return i2 + (str != null ? str.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchUserResponse(type=");
        sb.append(this.a);
        sb.append(", userList=");
        sb.append(this.b);
        sb.append(", cursor=");
        sb.append(this.c);
        sb.append(", hasMore=");
        sb.append(this.d);
        sb.append(", inputKeyword=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LJJLIIIJLJLI() {
        return this.e;
    }

    public final long getCursor() {
        return this.c;
    }

    public final boolean getHasMore() {
        return this.d;
    }

    public final int getType() {
        return this.a;
    }

    public final List<C2080607yj> getUserList() {
        return this.b;
    }

    public SearchUserResponse() {
        this(1, null, 0L, false, "");
    }

    public SearchUserResponse(int i) {
        this(i, null, 0L, false, "");
    }

    public SearchUserResponse(int i, List<C2080607yj> list) {
        this(i, list, 0L, false, "");
    }

    public SearchUserResponse(int i, List<C2080607yj> list, long j) {
        this(i, list, j, false, "");
    }

    public SearchUserResponse(int i, List<C2080607yj> list, long j, boolean z) {
        this(i, list, j, z, "");
    }

    public SearchUserResponse(int i, List<C2080607yj> list, long j, boolean z, String str) {
        this.a = i;
        this.b = list;
        this.c = j;
        this.d = z;
        this.e = str;
    }
}
