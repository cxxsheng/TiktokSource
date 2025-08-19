package com.ss.android.ugc.aweme.im.format.rips.title.follow;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class FollowStatusState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FollowStatusState[] $VALUES;
    public static final FollowStatusState FOLLOWED;
    public static final FollowStatusState REQUSTING;
    public static final FollowStatusState UNFOLLOWED;
    public static final FollowStatusState UNKNOWN;
    public final int status;

    public static EnumEntries<FollowStatusState> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static FollowStatusState[] values() {
        return (FollowStatusState[]) $VALUES.clone();
    }

    static {
        FollowStatusState followStatusState = new FollowStatusState("UNKNOWN", 0, 0);
        UNKNOWN = followStatusState;
        FollowStatusState followStatusState2 = new FollowStatusState("FOLLOWED", 1, 1);
        FOLLOWED = followStatusState2;
        FollowStatusState followStatusState3 = new FollowStatusState("UNFOLLOWED", 2, 2);
        UNFOLLOWED = followStatusState3;
        FollowStatusState followStatusState4 = new FollowStatusState("REQUSTING", 3, 3);
        REQUSTING = followStatusState4;
        FollowStatusState[] followStatusStateArr = {followStatusState, followStatusState2, followStatusState3, followStatusState4};
        $VALUES = followStatusStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(followStatusStateArr);
    }

    public static FollowStatusState valueOf(String str) {
        return (FollowStatusState) Enum.valueOf(FollowStatusState.class, str);
    }

    public FollowStatusState(String str, int i, int i2) {
        this.status = i2;
    }
}
