package com.ss.android.ugc.aweme.task.core.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ChannelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChannelType[] $VALUES;
    public static final ChannelType UG_INCENTIVE;
    public static final ChannelType UG_INCENTIVE_ENHANCE;
    public final String value;

    public static EnumEntries<ChannelType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ChannelType[] values() {
        return (ChannelType[]) $VALUES.clone();
    }

    static {
        ChannelType channelType = new ChannelType("UG_INCENTIVE", 0, "ug_incentive");
        UG_INCENTIVE = channelType;
        ChannelType channelType2 = new ChannelType("UG_INCENTIVE_ENHANCE", 1, "ug_incentive_enhance");
        UG_INCENTIVE_ENHANCE = channelType2;
        ChannelType[] channelTypeArr = {channelType, channelType2};
        $VALUES = channelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(channelTypeArr);
    }

    public static ChannelType valueOf(String str) {
        return (ChannelType) Enum.valueOf(ChannelType.class, str);
    }

    public ChannelType(String str, int i, String str2) {
        this.value = str2;
    }
}
