package com.ss.android.ugc.aweme.feed.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FriendMoreVideoUserListResponse extends BaseResponse {

    @SerializedName("guidance_user_list")
    public List<? extends User> a;

    @SerializedName("video_list")
    public List<String> b;

    @SerializedName("has_more")
    public int c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FriendMoreVideoUserListResponse)) {
            return false;
        }
        FriendMoreVideoUserListResponse friendMoreVideoUserListResponse = (FriendMoreVideoUserListResponse) obj;
        return Intrinsics.areEqual(this.a, friendMoreVideoUserListResponse.a) && Intrinsics.areEqual(this.b, friendMoreVideoUserListResponse.b) && this.c == friendMoreVideoUserListResponse.c;
    }

    public final int hashCode() {
        List<? extends User> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.b;
        return ((iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31) + this.c;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FriendMoreVideoUserListResponse(users=");
        sb.append(this.a);
        sb.append(", videoIds=");
        sb.append(this.b);
        sb.append(", hasMore=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public FriendMoreVideoUserListResponse() {
        this(new ArrayList(), new ArrayList(), 0);
    }

    public FriendMoreVideoUserListResponse(List<? extends User> list) {
        this(list, new ArrayList(), 0);
    }

    public FriendMoreVideoUserListResponse(List<? extends User> list, List<String> list2) {
        this(list, list2, 0);
    }

    public FriendMoreVideoUserListResponse(List<? extends User> list, List<String> list2, int i) {
        this.a = list;
        this.b = list2;
        this.c = i;
    }
}
