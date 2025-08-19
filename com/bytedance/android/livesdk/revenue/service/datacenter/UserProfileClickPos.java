package com.bytedance.android.livesdk.revenue.service.datacenter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class UserProfileClickPos {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UserProfileClickPos[] $VALUES;
    public static final UserProfileClickPos POSITION_LINKED_ANCHOR;
    public static final UserProfileClickPos POSITION_LINKED_ANCHOR_MANAGE_SETTING;
    public static final UserProfileClickPos POSITION_PK_HISTORY_RECORD;
    public static final UserProfileClickPos POSITION_PK_LINKED_ANCHOR;

    public static EnumEntries<UserProfileClickPos> getEntries() {
        return $ENTRIES;
    }

    public static UserProfileClickPos[] values() {
        return (UserProfileClickPos[]) $VALUES.clone();
    }

    static {
        UserProfileClickPos userProfileClickPos = new UserProfileClickPos("POSITION_LINKED_ANCHOR_MANAGE_SETTING", 0);
        POSITION_LINKED_ANCHOR_MANAGE_SETTING = userProfileClickPos;
        UserProfileClickPos userProfileClickPos2 = new UserProfileClickPos("POSITION_LINKED_ANCHOR", 1);
        POSITION_LINKED_ANCHOR = userProfileClickPos2;
        UserProfileClickPos userProfileClickPos3 = new UserProfileClickPos("POSITION_PK_HISTORY_RECORD", 2);
        POSITION_PK_HISTORY_RECORD = userProfileClickPos3;
        UserProfileClickPos userProfileClickPos4 = new UserProfileClickPos("POSITION_PK_LINKED_ANCHOR", 3);
        POSITION_PK_LINKED_ANCHOR = userProfileClickPos4;
        UserProfileClickPos[] userProfileClickPosArr = {userProfileClickPos, userProfileClickPos2, userProfileClickPos3, userProfileClickPos4};
        $VALUES = userProfileClickPosArr;
        $ENTRIES = EnumEntriesKt.enumEntries(userProfileClickPosArr);
    }

    public static UserProfileClickPos valueOf(String str) {
        return (UserProfileClickPos) Enum.valueOf(UserProfileClickPos.class, str);
    }

    public UserProfileClickPos(String str, int i) {
    }
}
