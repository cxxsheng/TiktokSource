package com.ss.android.ugc.aweme.discover.model.suggest;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SuggestUser {

    @SerializedName("user_info")
    public User user;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SuggestUser) && Intrinsics.areEqual(this.user, ((SuggestUser) obj).user);
    }

    public final int hashCode() {
        User user = this.user;
        if (user == null) {
            return 0;
        }
        return user.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SuggestUser(user=");
        sb.append(this.user);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final User LIZ() {
        return this.user;
    }

    public SuggestUser() {
        this(null);
    }

    public SuggestUser(User user) {
        this.user = user;
    }
}
