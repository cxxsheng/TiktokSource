package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class TopWindowType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TopWindowType[] $VALUES;
    public static final TopWindowType CloneXSelf;
    public static final TopWindowType CloneXSquare;
    public static final TopWindowType CloseFriend;
    public static final TopWindowType ColorEmoticon;
    public static final TopWindowType DEFAULT;
    public static final TopWindowType FriendsList;
    public static final TopWindowType InterestGroup;
    public static final TopWindowType NearbyGroup;
    public static final TopWindowType PastMemory;
    public static final TopWindowType PromoteInfo;
    public static final TopWindowType SchoolInfo;
    public static final TopWindowType SelfInvisibleAvatar;
    public static final TopWindowType SelfVisibleAvatar;
    public static final TopWindowType TogetherWatchBigRoom;
    public static final TopWindowType TogetherWatchLive;
    public static final TopWindowType TogetherWatchWithYou;
    public static final TopWindowType UserVirtual;
    public final int type;

    public static EnumEntries<TopWindowType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static TopWindowType[] values() {
        return (TopWindowType[]) $VALUES.clone();
    }

    static {
        TopWindowType topWindowType = new TopWindowType("DEFAULT", 0, -1);
        DEFAULT = topWindowType;
        TopWindowType topWindowType2 = new TopWindowType("PromoteInfo", 1, 1);
        PromoteInfo = topWindowType2;
        TopWindowType topWindowType3 = new TopWindowType("CloseFriend", 2, 2);
        CloseFriend = topWindowType3;
        TopWindowType topWindowType4 = new TopWindowType("ColorEmoticon", 3, 3);
        ColorEmoticon = topWindowType4;
        TopWindowType topWindowType5 = new TopWindowType("SchoolInfo", 4, 4);
        SchoolInfo = topWindowType5;
        TopWindowType topWindowType6 = new TopWindowType("UserVirtual", 5, 5);
        UserVirtual = topWindowType6;
        TopWindowType topWindowType7 = new TopWindowType("TogetherWatchWithYou", 6, 6);
        TogetherWatchWithYou = topWindowType7;
        TopWindowType topWindowType8 = new TopWindowType("PastMemory", 7, 11);
        PastMemory = topWindowType8;
        TopWindowType topWindowType9 = new TopWindowType("InterestGroup", 8, 7);
        InterestGroup = topWindowType9;
        TopWindowType topWindowType10 = new TopWindowType("TogetherWatchLive", 9, 8);
        TogetherWatchLive = topWindowType10;
        TopWindowType topWindowType11 = new TopWindowType("FriendsList", 10, 9);
        FriendsList = topWindowType11;
        TopWindowType topWindowType12 = new TopWindowType("TogetherWatchBigRoom", 11, 10);
        TogetherWatchBigRoom = topWindowType12;
        TopWindowType topWindowType13 = new TopWindowType("CloneXSquare", 12, 12);
        CloneXSquare = topWindowType13;
        TopWindowType topWindowType14 = new TopWindowType("CloneXSelf", 13, 13);
        CloneXSelf = topWindowType14;
        TopWindowType topWindowType15 = new TopWindowType("NearbyGroup", 14, 14);
        NearbyGroup = topWindowType15;
        TopWindowType topWindowType16 = new TopWindowType("SelfInvisibleAvatar", 15, 15);
        SelfInvisibleAvatar = topWindowType16;
        TopWindowType topWindowType17 = new TopWindowType("SelfVisibleAvatar", 16, 17);
        SelfVisibleAvatar = topWindowType17;
        TopWindowType[] topWindowTypeArr = {topWindowType, topWindowType2, topWindowType3, topWindowType4, topWindowType5, topWindowType6, topWindowType7, topWindowType8, topWindowType9, topWindowType10, topWindowType11, topWindowType12, topWindowType13, topWindowType14, topWindowType15, topWindowType16, topWindowType17};
        $VALUES = topWindowTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(topWindowTypeArr);
    }

    public static TopWindowType valueOf(String str) {
        return (TopWindowType) Enum.valueOf(TopWindowType.class, str);
    }

    public TopWindowType(String str, int i, int i2) {
        this.type = i2;
    }
}
