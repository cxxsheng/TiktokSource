package com.ss.android.ugc.aweme.im.sdk.group.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SearchUser implements Serializable {

    @SerializedName("user_info")
    public final User user;

    public final SearchUser copy(User user) {
        return new SearchUser(user);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SearchUser) && Intrinsics.areEqual(this.user, ((SearchUser) obj).user);
    }

    public int hashCode() {
        User user = this.user;
        if (user == null) {
            return 0;
        }
        return user.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchUser(user=");
        sb.append(this.user);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final User getUser() {
        return this.user;
    }

    public SearchUser(User user) {
        this.user = user;
    }
}
