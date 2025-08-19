package com.ss.android.ugc.aweme.user.repository;

import X.C0DWW;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class UserState implements State {
    public final Async<FollowStatus> followStatus;
    public final boolean followerIsRemoved;
    public final Async<String> remarkName;
    public final Throwable removeFollowerError;
    public final User user;

    public final UserState copy(User user, boolean z, Async<? extends FollowStatus> followStatus, Async<String> remarkName, Throwable th) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        Intrinsics.checkNotNullParameter(remarkName, "remarkName");
        return new UserState(user, z, followStatus, remarkName, th);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserState)) {
            return false;
        }
        UserState userState = (UserState) obj;
        return Intrinsics.areEqual(this.user, userState.user) && this.followerIsRemoved == userState.followerIsRemoved && Intrinsics.areEqual(this.followStatus, userState.followStatus) && Intrinsics.areEqual(this.remarkName, userState.remarkName) && Intrinsics.areEqual(this.removeFollowerError, userState.removeFollowerError);
    }

    public int hashCode() {
        int iHashCode = ((((((this.user.hashCode() * 31) + (this.followerIsRemoved ? 1231 : 1237)) * 31) + this.followStatus.hashCode()) * 31) + this.remarkName.hashCode()) * 31;
        Throwable th = this.removeFollowerError;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserState(user=");
        sb.append(this.user);
        sb.append(", followerIsRemoved=");
        sb.append(this.followerIsRemoved);
        sb.append(", followStatus=");
        sb.append(this.followStatus);
        sb.append(", remarkName=");
        sb.append(this.remarkName);
        sb.append(", removeFollowerError=");
        sb.append(this.removeFollowerError);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Async<FollowStatus> getFollowStatus() {
        return this.followStatus;
    }

    public final boolean getFollowerIsRemoved() {
        return this.followerIsRemoved;
    }

    public final Async<String> getRemarkName() {
        return this.remarkName;
    }

    public final Throwable getRemoveFollowerError() {
        return this.removeFollowerError;
    }

    public final User getUser() {
        return this.user;
    }

    public UserState() {
        this(new User(), false, C0DWW.LIZ, C0DWW.LIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserState(User user) {
        this(user, false, C0DWW.LIZ, C0DWW.LIZ, null);
        Intrinsics.checkNotNullParameter(user, "user");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserState(User user, boolean z) {
        this(user, z, C0DWW.LIZ, C0DWW.LIZ, null);
        Intrinsics.checkNotNullParameter(user, "user");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserState(User user, boolean z, Async<? extends FollowStatus> followStatus) {
        this(user, z, followStatus, C0DWW.LIZ, null);
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserState(User user, boolean z, Async<? extends FollowStatus> followStatus, Async<String> remarkName) {
        this(user, z, followStatus, remarkName, null);
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        Intrinsics.checkNotNullParameter(remarkName, "remarkName");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UserState(User user, boolean z, Async<? extends FollowStatus> followStatus, Async<String> remarkName, Throwable th) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        Intrinsics.checkNotNullParameter(remarkName, "remarkName");
        this.user = user;
        this.followerIsRemoved = z;
        this.followStatus = followStatus;
        this.remarkName = remarkName;
        this.removeFollowerError = th;
    }
}
