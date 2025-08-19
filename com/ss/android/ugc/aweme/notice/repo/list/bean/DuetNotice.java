package com.ss.android.ugc.aweme.notice.repo.list.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DuetNotice {

    @SerializedName("aweme")
    public final Aweme aweme;

    @SerializedName("from_user_info")
    public final User fromUser;

    @SerializedName("to_user_info")
    public final User toUser;

    public final DuetNotice copy(User user, User user2, Aweme aweme) {
        return new DuetNotice(user, user2, aweme);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DuetNotice)) {
            return false;
        }
        DuetNotice duetNotice = (DuetNotice) obj;
        return Intrinsics.areEqual(this.fromUser, duetNotice.fromUser) && Intrinsics.areEqual(this.toUser, duetNotice.toUser) && Intrinsics.areEqual(this.aweme, duetNotice.aweme);
    }

    public int hashCode() {
        User user = this.fromUser;
        int iHashCode = (user == null ? 0 : user.hashCode()) * 31;
        User user2 = this.toUser;
        int iHashCode2 = (iHashCode + (user2 == null ? 0 : user2.hashCode())) * 31;
        Aweme aweme = this.aweme;
        return iHashCode2 + (aweme != null ? aweme.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DuetNotice(fromUser=");
        sb.append(this.fromUser);
        sb.append(", toUser=");
        sb.append(this.toUser);
        sb.append(", aweme=");
        sb.append(this.aweme);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final User getFromUser() {
        return this.fromUser;
    }

    public final User getToUser() {
        return this.toUser;
    }

    public DuetNotice(User user, User user2, Aweme aweme) {
        this.fromUser = user;
        this.toUser = user2;
        this.aweme = aweme;
    }
}
