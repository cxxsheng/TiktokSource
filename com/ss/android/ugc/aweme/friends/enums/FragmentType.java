package com.ss.android.ugc.aweme.friends.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class FragmentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FragmentType[] $VALUES;
    public static final FragmentType FIND_FRIEND;
    public static final FragmentType FRIEND_LIST;
    public static final FragmentType MESSAGE_FANS;
    public final String longTitle;
    public final String shortTitle;
    public final String tabName;
    public final int type;

    public static EnumEntries<FragmentType> getEntries() {
        return $ENTRIES;
    }

    public final String getLongTitle() {
        return this.longTitle;
    }

    public final String getShortTitle() {
        return this.shortTitle;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final int getType() {
        return this.type;
    }

    public static FragmentType[] values() {
        return (FragmentType[]) $VALUES.clone();
    }

    static {
        FragmentType fragmentType = new FragmentType(0, 0, "FRIEND_LIST", "friends_list", "朋友", "朋友列表");
        FRIEND_LIST = fragmentType;
        FragmentType fragmentType2 = new FragmentType(1, 1, "FIND_FRIEND", "find_friends", "添加朋友", "添加朋友");
        FIND_FRIEND = fragmentType2;
        FragmentType fragmentType3 = new FragmentType(2, 2, "MESSAGE_FANS", "message_fans", "新朋友", "新的朋友");
        MESSAGE_FANS = fragmentType3;
        FragmentType[] fragmentTypeArr = {fragmentType, fragmentType2, fragmentType3};
        $VALUES = fragmentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fragmentTypeArr);
    }

    public static FragmentType valueOf(String str) {
        return (FragmentType) Enum.valueOf(FragmentType.class, str);
    }

    public FragmentType(int i, int i2, String str, String str2, String str3, String str4) {
        this.type = i2;
        this.tabName = str2;
        this.shortTitle = str3;
        this.longTitle = str4;
    }
}
