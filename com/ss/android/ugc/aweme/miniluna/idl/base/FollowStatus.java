package com.ss.android.ugc.aweme.miniluna.idl.base;

import X.C1760980voj;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class FollowStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FollowStatus[] $VALUES;
    public static final C1760980voj Companion;
    public static final FollowStatus FOLLOWER;
    public static final FollowStatus FOLLOWING;
    public static final FollowStatus FOLLOW_EACH_OTHER;
    public static final FollowStatus FOLLOW_EACH_OTHER_REQUEST;
    public static final FollowStatus FOLLOW_REQUEST;
    public static final FollowStatus NONE;
    public final int value;

    public static EnumEntries<FollowStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static FollowStatus[] values() {
        return (FollowStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0voj] */
    static {
        FollowStatus followStatus = new FollowStatus("NONE", 0, 0);
        NONE = followStatus;
        FollowStatus followStatus2 = new FollowStatus("FOLLOWING", 1, 1);
        FOLLOWING = followStatus2;
        FollowStatus followStatus3 = new FollowStatus("FOLLOW_EACH_OTHER", 2, 2);
        FOLLOW_EACH_OTHER = followStatus3;
        FollowStatus followStatus4 = new FollowStatus("FOLLOWER", 3, 3);
        FOLLOWER = followStatus4;
        FollowStatus followStatus5 = new FollowStatus("FOLLOW_REQUEST", 4, 4);
        FOLLOW_REQUEST = followStatus5;
        FollowStatus followStatus6 = new FollowStatus("FOLLOW_EACH_OTHER_REQUEST", 5, 5);
        FOLLOW_EACH_OTHER_REQUEST = followStatus6;
        FollowStatus[] followStatusArr = {followStatus, followStatus2, followStatus3, followStatus4, followStatus5, followStatus6};
        $VALUES = followStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(followStatusArr);
        Companion = new Object() { // from class: X.0voj
        };
    }

    public static FollowStatus valueOf(String str) {
        return (FollowStatus) Enum.valueOf(FollowStatus.class, str);
    }

    public FollowStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
