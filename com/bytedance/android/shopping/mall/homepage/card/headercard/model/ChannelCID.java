package com.bytedance.android.shopping.mall.homepage.card.headercard.model;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ChannelCID {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChannelCID[] $VALUES;
    public static final ChannelCID BRAND;
    public static final ChannelCID CHANNEL_ALL;
    public static final ChannelCID COIN_CHANNEL;
    public static final ChannelCID CYCLE_ACTIVITY;
    public static final ChannelCID DAY_DAY_BUY;
    public static final ChannelCID DELIVERY;
    public static final ChannelCID Hours;
    public static final ChannelCID LIVE_SQUARE;
    public static final ChannelCID NEW_COIN_CHANNEL;
    public static final ChannelCID SECKILL;
    public static final ChannelCID SUBSIDE;
    public final String value;

    public static EnumEntries<ChannelCID> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ChannelCID[] values() {
        return (ChannelCID[]) $VALUES.clone();
    }

    static {
        ChannelCID channelCID = new ChannelCID("LIVE_SQUARE", 0, ProfileManager.VERSION);
        LIVE_SQUARE = channelCID;
        ChannelCID channelCID2 = new ChannelCID("CYCLE_ACTIVITY", 1, ProfileManager.VERSION);
        CYCLE_ACTIVITY = channelCID2;
        ChannelCID channelCID3 = new ChannelCID("BRAND", 2, "2");
        BRAND = channelCID3;
        ChannelCID channelCID4 = new ChannelCID("SUBSIDE", 3, "3");
        SUBSIDE = channelCID4;
        ChannelCID channelCID5 = new ChannelCID("SECKILL", 4, "4");
        SECKILL = channelCID5;
        ChannelCID channelCID6 = new ChannelCID("CHANNEL_ALL", 5, "200");
        CHANNEL_ALL = channelCID6;
        ChannelCID channelCID7 = new ChannelCID("Hours", 6, "10");
        Hours = channelCID7;
        ChannelCID channelCID8 = new ChannelCID("COIN_CHANNEL", 7, "33");
        COIN_CHANNEL = channelCID8;
        ChannelCID channelCID9 = new ChannelCID("NEW_COIN_CHANNEL", 8, "35");
        NEW_COIN_CHANNEL = channelCID9;
        ChannelCID channelCID10 = new ChannelCID("DELIVERY", 9, "36");
        DELIVERY = channelCID10;
        ChannelCID channelCID11 = new ChannelCID("DAY_DAY_BUY", 10, "30");
        DAY_DAY_BUY = channelCID11;
        ChannelCID[] channelCIDArr = {channelCID, channelCID2, channelCID3, channelCID4, channelCID5, channelCID6, channelCID7, channelCID8, channelCID9, channelCID10, channelCID11};
        $VALUES = channelCIDArr;
        $ENTRIES = EnumEntriesKt.enumEntries(channelCIDArr);
    }

    public static ChannelCID valueOf(String str) {
        return (ChannelCID) Enum.valueOf(ChannelCID.class, str);
    }

    public ChannelCID(String str, int i, String str2) {
        this.value = str2;
    }
}
