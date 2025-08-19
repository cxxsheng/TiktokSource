package com.bytedance.android.shopping.mall.homepage.card.headercard.model;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ChannelCardLayoutType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChannelCardLayoutType[] $VALUES;
    public static final ChannelCardLayoutType BIG_CARD;
    public static final ChannelCardLayoutType BIG_CARD_NEW_41;
    public static final ChannelCardLayoutType DOUBLE_PITS_CARD;
    public static final ChannelCardLayoutType DOUBLE_PITS_LIVE_CARD;
    public static final ChannelCardLayoutType NONE;
    public static final ChannelCardLayoutType SINGLE_PIT_CARD;
    public static final ChannelCardLayoutType SINGLE_PIT_LIVE_CARD;
    public static final ChannelCardLayoutType THREE_PITS_CARD;
    public static final ChannelCardLayoutType THREE_PITS_CARD_LIVE;
    public final int value;

    public static EnumEntries<ChannelCardLayoutType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ChannelCardLayoutType[] values() {
        return (ChannelCardLayoutType[]) $VALUES.clone();
    }

    static {
        ChannelCardLayoutType channelCardLayoutType = new ChannelCardLayoutType("BIG_CARD", 0, 400);
        BIG_CARD = channelCardLayoutType;
        ChannelCardLayoutType channelCardLayoutType2 = new ChannelCardLayoutType("BIG_CARD_NEW_41", 1, 401);
        BIG_CARD_NEW_41 = channelCardLayoutType2;
        ChannelCardLayoutType channelCardLayoutType3 = new ChannelCardLayoutType("THREE_PITS_CARD", 2, 300);
        THREE_PITS_CARD = channelCardLayoutType3;
        ChannelCardLayoutType channelCardLayoutType4 = new ChannelCardLayoutType("DOUBLE_PITS_CARD", 3, CameraPositionSearchWaitTime.DEFAULT);
        DOUBLE_PITS_CARD = channelCardLayoutType4;
        ChannelCardLayoutType channelCardLayoutType5 = new ChannelCardLayoutType("SINGLE_PIT_CARD", 4, 100);
        SINGLE_PIT_CARD = channelCardLayoutType5;
        ChannelCardLayoutType channelCardLayoutType6 = new ChannelCardLayoutType("NONE", 5, 0);
        NONE = channelCardLayoutType6;
        ChannelCardLayoutType channelCardLayoutType7 = new ChannelCardLayoutType("THREE_PITS_CARD_LIVE", 6, 301);
        THREE_PITS_CARD_LIVE = channelCardLayoutType7;
        ChannelCardLayoutType channelCardLayoutType8 = new ChannelCardLayoutType("DOUBLE_PITS_LIVE_CARD", 7, 201);
        DOUBLE_PITS_LIVE_CARD = channelCardLayoutType8;
        ChannelCardLayoutType channelCardLayoutType9 = new ChannelCardLayoutType("SINGLE_PIT_LIVE_CARD", 8, 101);
        SINGLE_PIT_LIVE_CARD = channelCardLayoutType9;
        ChannelCardLayoutType[] channelCardLayoutTypeArr = {channelCardLayoutType, channelCardLayoutType2, channelCardLayoutType3, channelCardLayoutType4, channelCardLayoutType5, channelCardLayoutType6, channelCardLayoutType7, channelCardLayoutType8, channelCardLayoutType9};
        $VALUES = channelCardLayoutTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(channelCardLayoutTypeArr);
    }

    public static ChannelCardLayoutType valueOf(String str) {
        return (ChannelCardLayoutType) Enum.valueOf(ChannelCardLayoutType.class, str);
    }

    public ChannelCardLayoutType(String str, int i, int i2) {
        this.value = i2;
    }
}
