package com.ss.android.ugc.aweme.friends.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FriendInfo extends BaseResponse {

    @SerializedName("friend_list")
    public final List<User> users;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FriendInfo) && Intrinsics.areEqual(this.users, ((FriendInfo) obj).users);
    }

    public final int hashCode() {
        List<User> list = this.users;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FriendInfo(users=");
        sb.append(this.users);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<User> getUsers() {
        return this.users;
    }

    public FriendInfo() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FriendInfo(List<? extends User> list) {
        this.users = list;
    }
}
