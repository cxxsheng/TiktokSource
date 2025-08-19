package com.ss.android.ugc.aweme.following.reminder.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class FollowBellPushListResp extends BaseResponse {

    @SerializedName("users")
    public final List<User> a;

    @SerializedName("has_more")
    public final boolean b;

    @SerializedName("next_cursor")
    public final long c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FollowBellPushListResp)) {
            return false;
        }
        FollowBellPushListResp followBellPushListResp = (FollowBellPushListResp) obj;
        return Intrinsics.areEqual(this.a, followBellPushListResp.a) && this.b == followBellPushListResp.b && this.c == followBellPushListResp.c;
    }

    public final int hashCode() {
        List<User> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        int i = this.b ? 1231 : 1237;
        long j = this.c;
        return ((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)));
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowBellPushListResp(users=");
        sb.append(this.a);
        sb.append(", hasMore=");
        sb.append(this.b);
        sb.append(", nextCursor=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LJJLIIIJLJLI() {
        return this.c;
    }

    public final boolean getHasMore() {
        return this.b;
    }

    public final List<User> getUsers() {
        return this.a;
    }

    public FollowBellPushListResp() {
        this(new ArrayList(), false, 0L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FollowBellPushListResp(List<? extends User> list, boolean z, long j) {
        this.a = list;
        this.b = z;
        this.c = j;
    }
}
