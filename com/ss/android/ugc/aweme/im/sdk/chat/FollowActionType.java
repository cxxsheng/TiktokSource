package com.ss.android.ugc.aweme.im.sdk.chat;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class FollowActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FollowActionType[] $VALUES;
    public static final FollowActionType FOLLOW_ACTION;
    public static final FollowActionType FOLLOW_BACK_ACTION;
    public final int value;

    public static EnumEntries<FollowActionType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static FollowActionType[] values() {
        return (FollowActionType[]) $VALUES.clone();
    }

    static {
        FollowActionType followActionType = new FollowActionType("FOLLOW_ACTION", 0, 1);
        FOLLOW_ACTION = followActionType;
        FollowActionType followActionType2 = new FollowActionType("FOLLOW_BACK_ACTION", 1, 2);
        FOLLOW_BACK_ACTION = followActionType2;
        FollowActionType[] followActionTypeArr = {followActionType, followActionType2};
        $VALUES = followActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(followActionTypeArr);
    }

    public static FollowActionType valueOf(String str) {
        return (FollowActionType) Enum.valueOf(FollowActionType.class, str);
    }

    public FollowActionType(String str, int i, int i2) {
        this.value = i2;
    }
}
