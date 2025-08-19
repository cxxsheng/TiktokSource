package com.ss.android.ugc.aweme.pad_impl.channel.common.card.viewholder.data;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class ChannelViewHolderType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChannelViewHolderType[] $VALUES;
    public static final ChannelViewHolderType TYPE_BANNER_HOLDER;
    public static final ChannelViewHolderType TYPE_CHILDREN_AGE_VAJRA_HOLDER;
    public static final ChannelViewHolderType TYPE_CHILDREN_THREE_TO_FOUR_HOLDER;
    public static final ChannelViewHolderType TYPE_GRID_FOUR_COLUMN_HOLDER;
    public static final ChannelViewHolderType TYPE_GRID_MINI_GAME_HOLDER;
    public static final ChannelViewHolderType TYPE_GRID_NORMAL_HOLDER;
    public static final ChannelViewHolderType TYPE_GRID_THREE_COLUMN_HOLDER;
    public static final ChannelViewHolderType TYPE_HISTORY;
    public static final ChannelViewHolderType TYPE_LIMITED_TIME_FREE_HOLDER;
    public static final ChannelViewHolderType TYPE_LIVE_COMPANY_HOLDER;
    public static final ChannelViewHolderType TYPE_NEW_YEAR_SHOW_HOLDER;
    public static final ChannelViewHolderType TYPE_NORMAL_HOLDER;
    public static final ChannelViewHolderType TYPE_NO_MATCH;
    public static final ChannelViewHolderType TYPE_SIMPLE_FIXED_SIZE_HOLDER;
    public static final ChannelViewHolderType TYPE_SKYLIGHT_GAME_HOLDER;
    public static final ChannelViewHolderType TYPE_SKYLIGHT_LIVE_HOLDER;
    public static final ChannelViewHolderType TYPE_THREE_BANNER_HOLDER;
    public static final ChannelViewHolderType TYPE_VAJRA_HOLDER;
    public final int value;

    public static EnumEntries<ChannelViewHolderType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ChannelViewHolderType[] values() {
        return (ChannelViewHolderType[]) $VALUES.clone();
    }

    static {
        ChannelViewHolderType channelViewHolderType = new ChannelViewHolderType("TYPE_NORMAL_HOLDER", 0, 0);
        TYPE_NORMAL_HOLDER = channelViewHolderType;
        ChannelViewHolderType channelViewHolderType2 = new ChannelViewHolderType("TYPE_BANNER_HOLDER", 1, 1);
        TYPE_BANNER_HOLDER = channelViewHolderType2;
        ChannelViewHolderType channelViewHolderType3 = new ChannelViewHolderType("TYPE_VAJRA_HOLDER", 2, 2);
        TYPE_VAJRA_HOLDER = channelViewHolderType3;
        ChannelViewHolderType channelViewHolderType4 = new ChannelViewHolderType("TYPE_LIVE_COMPANY_HOLDER", 3, 4);
        TYPE_LIVE_COMPANY_HOLDER = channelViewHolderType4;
        ChannelViewHolderType channelViewHolderType5 = new ChannelViewHolderType("TYPE_HISTORY", 4, 6);
        TYPE_HISTORY = channelViewHolderType5;
        ChannelViewHolderType channelViewHolderType6 = new ChannelViewHolderType("TYPE_LIMITED_TIME_FREE_HOLDER", 5, 7);
        TYPE_LIMITED_TIME_FREE_HOLDER = channelViewHolderType6;
        ChannelViewHolderType channelViewHolderType7 = new ChannelViewHolderType("TYPE_NEW_YEAR_SHOW_HOLDER", 6, 8);
        TYPE_NEW_YEAR_SHOW_HOLDER = channelViewHolderType7;
        ChannelViewHolderType channelViewHolderType8 = new ChannelViewHolderType("TYPE_THREE_BANNER_HOLDER", 7, 9);
        TYPE_THREE_BANNER_HOLDER = channelViewHolderType8;
        ChannelViewHolderType channelViewHolderType9 = new ChannelViewHolderType("TYPE_GRID_THREE_COLUMN_HOLDER", 8, CameraPositionSearchWaitTime.DEFAULT);
        TYPE_GRID_THREE_COLUMN_HOLDER = channelViewHolderType9;
        ChannelViewHolderType channelViewHolderType10 = new ChannelViewHolderType("TYPE_GRID_FOUR_COLUMN_HOLDER", 9, 201);
        TYPE_GRID_FOUR_COLUMN_HOLDER = channelViewHolderType10;
        ChannelViewHolderType channelViewHolderType11 = new ChannelViewHolderType("TYPE_GRID_MINI_GAME_HOLDER", 10, 202);
        TYPE_GRID_MINI_GAME_HOLDER = channelViewHolderType11;
        ChannelViewHolderType channelViewHolderType12 = new ChannelViewHolderType("TYPE_CHILDREN_AGE_VAJRA_HOLDER", 11, 203);
        TYPE_CHILDREN_AGE_VAJRA_HOLDER = channelViewHolderType12;
        ChannelViewHolderType channelViewHolderType13 = new ChannelViewHolderType("TYPE_CHILDREN_THREE_TO_FOUR_HOLDER", 12, 204);
        TYPE_CHILDREN_THREE_TO_FOUR_HOLDER = channelViewHolderType13;
        ChannelViewHolderType channelViewHolderType14 = new ChannelViewHolderType("TYPE_GRID_NORMAL_HOLDER", 13, 300);
        TYPE_GRID_NORMAL_HOLDER = channelViewHolderType14;
        ChannelViewHolderType channelViewHolderType15 = new ChannelViewHolderType("TYPE_SIMPLE_FIXED_SIZE_HOLDER", 14, 301);
        TYPE_SIMPLE_FIXED_SIZE_HOLDER = channelViewHolderType15;
        ChannelViewHolderType channelViewHolderType16 = new ChannelViewHolderType("TYPE_SKYLIGHT_GAME_HOLDER", 15, 104);
        TYPE_SKYLIGHT_GAME_HOLDER = channelViewHolderType16;
        ChannelViewHolderType channelViewHolderType17 = new ChannelViewHolderType("TYPE_SKYLIGHT_LIVE_HOLDER", 16, 105);
        TYPE_SKYLIGHT_LIVE_HOLDER = channelViewHolderType17;
        ChannelViewHolderType channelViewHolderType18 = new ChannelViewHolderType("TYPE_NO_MATCH", 17, UserPublishActiveness.INVALID_VALUE);
        TYPE_NO_MATCH = channelViewHolderType18;
        ChannelViewHolderType[] channelViewHolderTypeArr = {channelViewHolderType, channelViewHolderType2, channelViewHolderType3, channelViewHolderType4, channelViewHolderType5, channelViewHolderType6, channelViewHolderType7, channelViewHolderType8, channelViewHolderType9, channelViewHolderType10, channelViewHolderType11, channelViewHolderType12, channelViewHolderType13, channelViewHolderType14, channelViewHolderType15, channelViewHolderType16, channelViewHolderType17, channelViewHolderType18};
        $VALUES = channelViewHolderTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(channelViewHolderTypeArr);
    }

    public static ChannelViewHolderType valueOf(String str) {
        return (ChannelViewHolderType) Enum.valueOf(ChannelViewHolderType.class, str);
    }

    public ChannelViewHolderType(String str, int i, int i2) {
        this.value = i2;
    }
}
