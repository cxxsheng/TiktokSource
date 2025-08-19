package com.ss.android.ugc.aweme.homepage.channelguide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ChannelGuideType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChannelGuideType[] $VALUES;
    public static final ChannelGuideType DESKTOP_GUIDE;
    public final String desc = "desktop_guide";

    public static EnumEntries<ChannelGuideType> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static ChannelGuideType[] values() {
        return (ChannelGuideType[]) $VALUES.clone();
    }

    static {
        ChannelGuideType channelGuideType = new ChannelGuideType();
        DESKTOP_GUIDE = channelGuideType;
        ChannelGuideType[] channelGuideTypeArr = {channelGuideType};
        $VALUES = channelGuideTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(channelGuideTypeArr);
    }

    public static ChannelGuideType valueOf(String str) {
        return (ChannelGuideType) Enum.valueOf(ChannelGuideType.class, str);
    }
}
