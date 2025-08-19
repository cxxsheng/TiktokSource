package com.ss.android.ugc.aweme.enterprise.commentlink.handler;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UserStruct implements Serializable {

    @SerializedName("user")
    public final User user;

    public final UserStruct copy(User user) {
        return new UserStruct(user);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UserStruct) && Intrinsics.areEqual(this.user, ((UserStruct) obj).user);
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
        sb.append("UserStruct(user=");
        sb.append(this.user);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final User getUser() {
        return this.user;
    }

    public UserStruct() {
        this(null);
    }

    public UserStruct(User user) {
        this.user = user;
    }
}
