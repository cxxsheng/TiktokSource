package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class GroupUserStatusType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GroupUserStatusType[] $VALUES;
    public static final GroupUserStatusType ShowAddManagerCardStatus;
    public static final GroupUserStatusType ShowInviteFansCardStatus;
    public final int type;

    public static EnumEntries<GroupUserStatusType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static GroupUserStatusType[] values() {
        return (GroupUserStatusType[]) $VALUES.clone();
    }

    static {
        GroupUserStatusType groupUserStatusType = new GroupUserStatusType("ShowAddManagerCardStatus", 0, 1);
        ShowAddManagerCardStatus = groupUserStatusType;
        GroupUserStatusType groupUserStatusType2 = new GroupUserStatusType("ShowInviteFansCardStatus", 1, 2);
        ShowInviteFansCardStatus = groupUserStatusType2;
        GroupUserStatusType[] groupUserStatusTypeArr = {groupUserStatusType, groupUserStatusType2};
        $VALUES = groupUserStatusTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(groupUserStatusTypeArr);
    }

    public static GroupUserStatusType valueOf(String str) {
        return (GroupUserStatusType) Enum.valueOf(GroupUserStatusType.class, str);
    }

    public GroupUserStatusType(String str, int i, int i2) {
        this.type = i2;
    }
}
