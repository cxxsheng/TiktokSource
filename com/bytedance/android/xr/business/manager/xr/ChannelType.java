package com.bytedance.android.xr.business.manager.xr;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class ChannelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChannelType[] $VALUES;
    public static final ChannelType AUDIO;
    public static final ChannelType VIDEO;

    public static EnumEntries<ChannelType> getEntries() {
        return $ENTRIES;
    }

    public static ChannelType[] values() {
        return (ChannelType[]) $VALUES.clone();
    }

    static {
        ChannelType channelType = new ChannelType("AUDIO", 0);
        AUDIO = channelType;
        ChannelType channelType2 = new ChannelType("VIDEO", 1);
        VIDEO = channelType2;
        ChannelType[] channelTypeArr = {channelType, channelType2};
        $VALUES = channelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(channelTypeArr);
    }

    public static ChannelType valueOf(String str) {
        return (ChannelType) Enum.valueOf(ChannelType.class, str);
    }

    public ChannelType(String str, int i) {
    }
}
