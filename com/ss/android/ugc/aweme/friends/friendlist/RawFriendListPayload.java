package com.ss.android.ugc.aweme.friends.friendlist;

import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RawFriendListPayload implements State {
    public final User followStatusChangedUser;
    public final User followerStatusChangedUser;
    public final User markFriendStatusChangedUser;
    public final User remarkNameUser;
    public final String removeFriendUid;
    public final int searchState;

    public final RawFriendListPayload copy(int i, User user, String str, User user2, User user3, User user4) {
        return new RawFriendListPayload(i, user, str, user2, user3, user4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RawFriendListPayload)) {
            return false;
        }
        RawFriendListPayload rawFriendListPayload = (RawFriendListPayload) obj;
        return this.searchState == rawFriendListPayload.searchState && Intrinsics.areEqual(this.remarkNameUser, rawFriendListPayload.remarkNameUser) && Intrinsics.areEqual(this.removeFriendUid, rawFriendListPayload.removeFriendUid) && Intrinsics.areEqual(this.followStatusChangedUser, rawFriendListPayload.followStatusChangedUser) && Intrinsics.areEqual(this.followerStatusChangedUser, rawFriendListPayload.followerStatusChangedUser) && Intrinsics.areEqual(this.markFriendStatusChangedUser, rawFriendListPayload.markFriendStatusChangedUser);
    }

    public int hashCode() {
        int i = this.searchState * 31;
        User user = this.remarkNameUser;
        int iHashCode = (i + (user == null ? 0 : user.hashCode())) * 31;
        String str = this.removeFriendUid;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        User user2 = this.followStatusChangedUser;
        int iHashCode3 = (iHashCode2 + (user2 == null ? 0 : user2.hashCode())) * 31;
        User user3 = this.followerStatusChangedUser;
        int iHashCode4 = (iHashCode3 + (user3 == null ? 0 : user3.hashCode())) * 31;
        User user4 = this.markFriendStatusChangedUser;
        return iHashCode4 + (user4 != null ? user4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RawFriendListPayload(searchState=");
        sb.append(this.searchState);
        sb.append(", remarkNameUser=");
        sb.append(this.remarkNameUser);
        sb.append(", removeFriendUid=");
        sb.append(this.removeFriendUid);
        sb.append(", followStatusChangedUser=");
        sb.append(this.followStatusChangedUser);
        sb.append(", followerStatusChangedUser=");
        sb.append(this.followerStatusChangedUser);
        sb.append(", markFriendStatusChangedUser=");
        sb.append(this.markFriendStatusChangedUser);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final User getFollowStatusChangedUser() {
        return this.followStatusChangedUser;
    }

    public final User getFollowerStatusChangedUser() {
        return this.followerStatusChangedUser;
    }

    public final User getMarkFriendStatusChangedUser() {
        return this.markFriendStatusChangedUser;
    }

    public final User getRemarkNameUser() {
        return this.remarkNameUser;
    }

    public final String getRemoveFriendUid() {
        return this.removeFriendUid;
    }

    public final int getSearchState() {
        return this.searchState;
    }

    public RawFriendListPayload() {
        this(0, null, null, null, null, null);
    }

    public RawFriendListPayload(int i, User user, String str, User user2, User user3, User user4) {
        this.searchState = i;
        this.remarkNameUser = user;
        this.removeFriendUid = str;
        this.followStatusChangedUser = user2;
        this.followerStatusChangedUser = user3;
        this.markFriendStatusChangedUser = user4;
    }
}
