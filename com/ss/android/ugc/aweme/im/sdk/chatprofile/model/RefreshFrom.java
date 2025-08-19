package com.ss.android.ugc.aweme.im.sdk.chatprofile.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class RefreshFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RefreshFrom[] $VALUES;
    public static final RefreshFrom ADD_MEMBER;
    public static final RefreshFrom CHANGE_AVATAR;
    public static final RefreshFrom CREATE_FANS_GROUP;
    public static final RefreshFrom CREATE_GROUP;
    public static final RefreshFrom CREATE_INTEREST_GROUP;
    public static final RefreshFrom DISSOLVE_GROUP;
    public static final RefreshFrom EDIT_GROUP_NAME;
    public static final RefreshFrom EXIT_GROUP;
    public static final RefreshFrom GROUP_ENTER_LIMIT;
    public static final RefreshFrom GROUP_SHOW_IN_PROFILE_SETTING;
    public static final RefreshFrom MY_GROUP_LIST_SHOW_CHANGE;
    public static final RefreshFrom REMOVE_MEMBER;
    public static final RefreshFrom SOCIAL_TO_PUBLIC;
    public final String value;

    public static EnumEntries<RefreshFrom> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static RefreshFrom[] values() {
        return (RefreshFrom[]) $VALUES.clone();
    }

    static {
        RefreshFrom refreshFrom = new RefreshFrom("CREATE_GROUP", 0, "create_group");
        CREATE_GROUP = refreshFrom;
        RefreshFrom refreshFrom2 = new RefreshFrom("EXIT_GROUP", 1, "exit_group");
        EXIT_GROUP = refreshFrom2;
        RefreshFrom refreshFrom3 = new RefreshFrom("DISSOLVE_GROUP", 2, "dissolve_group");
        DISSOLVE_GROUP = refreshFrom3;
        RefreshFrom refreshFrom4 = new RefreshFrom("CREATE_FANS_GROUP", 3, "create_fans_group");
        CREATE_FANS_GROUP = refreshFrom4;
        RefreshFrom refreshFrom5 = new RefreshFrom("CREATE_INTEREST_GROUP", 4, "create_interest_group");
        CREATE_INTEREST_GROUP = refreshFrom5;
        RefreshFrom refreshFrom6 = new RefreshFrom("ADD_MEMBER", 5, "add_member");
        ADD_MEMBER = refreshFrom6;
        RefreshFrom refreshFrom7 = new RefreshFrom("REMOVE_MEMBER", 6, "remove_member");
        REMOVE_MEMBER = refreshFrom7;
        RefreshFrom refreshFrom8 = new RefreshFrom("CHANGE_AVATAR", 7, "change_avatar");
        CHANGE_AVATAR = refreshFrom8;
        RefreshFrom refreshFrom9 = new RefreshFrom("EDIT_GROUP_NAME", 8, "edit_group_name");
        EDIT_GROUP_NAME = refreshFrom9;
        RefreshFrom refreshFrom10 = new RefreshFrom("GROUP_ENTER_LIMIT", 9, "group_entry_limit");
        GROUP_ENTER_LIMIT = refreshFrom10;
        RefreshFrom refreshFrom11 = new RefreshFrom("GROUP_SHOW_IN_PROFILE_SETTING", 10, "group_show_in_profile_setting");
        GROUP_SHOW_IN_PROFILE_SETTING = refreshFrom11;
        RefreshFrom refreshFrom12 = new RefreshFrom("MY_GROUP_LIST_SHOW_CHANGE", 11, "my_group_list_show_change");
        MY_GROUP_LIST_SHOW_CHANGE = refreshFrom12;
        RefreshFrom refreshFrom13 = new RefreshFrom("SOCIAL_TO_PUBLIC", 12, "social_to_public");
        SOCIAL_TO_PUBLIC = refreshFrom13;
        RefreshFrom[] refreshFromArr = {refreshFrom, refreshFrom2, refreshFrom3, refreshFrom4, refreshFrom5, refreshFrom6, refreshFrom7, refreshFrom8, refreshFrom9, refreshFrom10, refreshFrom11, refreshFrom12, refreshFrom13};
        $VALUES = refreshFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(refreshFromArr);
    }

    public static RefreshFrom valueOf(String str) {
        return (RefreshFrom) Enum.valueOf(RefreshFrom.class, str);
    }

    public RefreshFrom(String str, int i, String str2) {
        this.value = str2;
    }
}
