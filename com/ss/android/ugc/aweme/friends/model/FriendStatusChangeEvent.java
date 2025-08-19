package com.ss.android.ugc.aweme.friends.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FriendStatusChangeEvent {
    public final int newFriendType;
    public final String uid;

    public final int LIZ() {
        return this.newFriendType;
    }

    public final String LIZIZ() {
        return this.uid;
    }

    public FriendStatusChangeEvent(String uid, int i) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.uid = uid;
        this.newFriendType = i;
    }
}
