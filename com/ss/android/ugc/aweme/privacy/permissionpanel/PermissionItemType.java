package com.ss.android.ugc.aweme.privacy.permissionpanel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class PermissionItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PermissionItemType[] $VALUES;
    public static final PermissionItemType ADVANCE_SETTINGS;
    public static final PermissionItemType CLOSE_FRIENDS;
    public static final PermissionItemType EXCLUDE;
    public static final PermissionItemType FRIEND;
    public static final PermissionItemType FRIEND_AND_DONT_SHARE;
    public static final PermissionItemType FRIEND_AND_MUTUAL_CLOSE_FRIENDS;
    public static final PermissionItemType FRIEND_AND_ONE_WAY_CLOSE_FRIENDS;
    public static final PermissionItemType MATE;
    public static final PermissionItemType MATE_AND_DONT_SHARE;
    public static final PermissionItemType NONE;
    public static final PermissionItemType PART_SEE;
    public static final PermissionItemType PRIVATE;
    public static final PermissionItemType PUBLIC;
    public static final PermissionItemType STORY_SETTINGS;
    public final int value;

    public static EnumEntries<PermissionItemType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PermissionItemType[] values() {
        return (PermissionItemType[]) $VALUES.clone();
    }

    static {
        PermissionItemType permissionItemType = new PermissionItemType("NONE", 0, -1);
        NONE = permissionItemType;
        PermissionItemType permissionItemType2 = new PermissionItemType("PUBLIC", 1, 0);
        PUBLIC = permissionItemType2;
        PermissionItemType permissionItemType3 = new PermissionItemType("PRIVATE", 2, 1);
        PRIVATE = permissionItemType3;
        PermissionItemType permissionItemType4 = new PermissionItemType("FRIEND", 3, 2);
        FRIEND = permissionItemType4;
        PermissionItemType permissionItemType5 = new PermissionItemType("EXCLUDE", 4, 3);
        EXCLUDE = permissionItemType5;
        PermissionItemType permissionItemType6 = new PermissionItemType("PART_SEE", 5, 4);
        PART_SEE = permissionItemType6;
        PermissionItemType permissionItemType7 = new PermissionItemType("CLOSE_FRIENDS", 6, 5);
        CLOSE_FRIENDS = permissionItemType7;
        PermissionItemType permissionItemType8 = new PermissionItemType("FRIEND_AND_DONT_SHARE", 7, 146);
        FRIEND_AND_DONT_SHARE = permissionItemType8;
        PermissionItemType permissionItemType9 = new PermissionItemType("FRIEND_AND_MUTUAL_CLOSE_FRIENDS", 8, 161);
        FRIEND_AND_MUTUAL_CLOSE_FRIENDS = permissionItemType9;
        PermissionItemType permissionItemType10 = new PermissionItemType("FRIEND_AND_ONE_WAY_CLOSE_FRIENDS", 9, 162);
        FRIEND_AND_ONE_WAY_CLOSE_FRIENDS = permissionItemType10;
        PermissionItemType permissionItemType11 = new PermissionItemType("MATE", 10, 163);
        MATE = permissionItemType11;
        PermissionItemType permissionItemType12 = new PermissionItemType("MATE_AND_DONT_SHARE", 11, 164);
        MATE_AND_DONT_SHARE = permissionItemType12;
        PermissionItemType permissionItemType13 = new PermissionItemType("ADVANCE_SETTINGS", 12, 100001);
        ADVANCE_SETTINGS = permissionItemType13;
        PermissionItemType permissionItemType14 = new PermissionItemType("STORY_SETTINGS", 13, 100002);
        STORY_SETTINGS = permissionItemType14;
        PermissionItemType[] permissionItemTypeArr = {permissionItemType, permissionItemType2, permissionItemType3, permissionItemType4, permissionItemType5, permissionItemType6, permissionItemType7, permissionItemType8, permissionItemType9, permissionItemType10, permissionItemType11, permissionItemType12, permissionItemType13, permissionItemType14};
        $VALUES = permissionItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(permissionItemTypeArr);
    }

    public static PermissionItemType valueOf(String str) {
        return (PermissionItemType) Enum.valueOf(PermissionItemType.class, str);
    }

    public PermissionItemType(String str, int i, int i2) {
        this.value = i2;
    }
}
