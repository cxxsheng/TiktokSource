package com.ss.android.ugc.aweme.im.service.model.incentivechat;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FollowStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FollowStatus[] $VALUES;
    public static final FollowStatus BE_FOLLOWED;
    public static final FollowStatus BOTH_FOLLOWED;
    public static final FollowStatus FOLLOWED;
    public static final FollowStatus NOT_FOLLOWED;
    public static final FollowStatus UNKNOWN;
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

    static {
        FollowStatus followStatus = new FollowStatus("UNKNOWN", 0, 0);
        UNKNOWN = followStatus;
        FollowStatus followStatus2 = new FollowStatus("NOT_FOLLOWED", 1, 1);
        NOT_FOLLOWED = followStatus2;
        FollowStatus followStatus3 = new FollowStatus("BE_FOLLOWED", 2, 2);
        BE_FOLLOWED = followStatus3;
        FollowStatus followStatus4 = new FollowStatus("FOLLOWED", 3, 3);
        FOLLOWED = followStatus4;
        FollowStatus followStatus5 = new FollowStatus("BOTH_FOLLOWED", 4, 4);
        BOTH_FOLLOWED = followStatus5;
        FollowStatus[] followStatusArr = {followStatus, followStatus2, followStatus3, followStatus4, followStatus5};
        $VALUES = followStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(followStatusArr);
    }

    public static FollowStatus valueOf(String str) {
        return (FollowStatus) Enum.valueOf(FollowStatus.class, str);
    }

    public FollowStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
