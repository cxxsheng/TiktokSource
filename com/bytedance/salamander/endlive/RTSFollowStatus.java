package com.bytedance.salamander.endlive;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class RTSFollowStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RTSFollowStatus[] $VALUES;
    public static final RTSFollowStatus bennfollowed;
    public static final RTSFollowStatus followed;
    public static final RTSFollowStatus followingfollowed;
    public static final RTSFollowStatus unfollow;
    public final long value;

    public static EnumEntries<RTSFollowStatus> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static RTSFollowStatus[] values() {
        return (RTSFollowStatus[]) $VALUES.clone();
    }

    static {
        RTSFollowStatus rTSFollowStatus = new RTSFollowStatus("unfollow", 0, 0L);
        unfollow = rTSFollowStatus;
        RTSFollowStatus rTSFollowStatus2 = new RTSFollowStatus("followed", 1, 1L);
        followed = rTSFollowStatus2;
        RTSFollowStatus rTSFollowStatus3 = new RTSFollowStatus("followingfollowed", 2, 2L);
        followingfollowed = rTSFollowStatus3;
        RTSFollowStatus rTSFollowStatus4 = new RTSFollowStatus("bennfollowed", 3, 3L);
        bennfollowed = rTSFollowStatus4;
        RTSFollowStatus[] rTSFollowStatusArr = {rTSFollowStatus, rTSFollowStatus2, rTSFollowStatus3, rTSFollowStatus4};
        $VALUES = rTSFollowStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rTSFollowStatusArr);
    }

    public static RTSFollowStatus valueOf(String str) {
        return (RTSFollowStatus) Enum.valueOf(RTSFollowStatus.class, str);
    }

    public RTSFollowStatus(String str, int i, long j) {
        this.value = j;
    }
}
