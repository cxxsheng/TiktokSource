package com.ss.android.ugc.aweme.friends.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FriendSearchHint {
    public final String activityId;
    public final String activityText;
    public final String friendsCount;

    public FriendSearchHint() {
        this(null, 7);
    }

    public final Object[] LIZJ() {
        return new Object[]{this.friendsCount, this.activityText, this.activityId};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FriendSearchHint) {
            return CheckNpe.checkEqual(((FriendSearchHint) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FriendSearchHint:%s,%s,%s", LIZJ());
    }

    public final String LIZIZ() {
        return this.friendsCount;
    }

    public static FriendSearchHint LIZ(FriendSearchHint friendSearchHint, String friendsCount) {
        String activityText = friendSearchHint.activityText;
        String activityId = friendSearchHint.activityId;
        friendSearchHint.getClass();
        Intrinsics.checkNotNullParameter(friendsCount, "friendsCount");
        Intrinsics.checkNotNullParameter(activityText, "activityText");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        return new FriendSearchHint(friendsCount, activityText, activityId);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FriendSearchHint(String str, int i) {
        String str2;
        str = (i & 1) != 0 ? "" : str;
        if ((i & 2) != 0) {
            str2 = "";
        } else {
            str2 = null;
        }
        this(str, str2, (i & 4) == 0 ? null : "");
    }

    public FriendSearchHint(String friendsCount, String activityText, String activityId) {
        Intrinsics.checkNotNullParameter(friendsCount, "friendsCount");
        Intrinsics.checkNotNullParameter(activityText, "activityText");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        this.friendsCount = friendsCount;
        this.activityText = activityText;
        this.activityId = activityId;
    }
}
