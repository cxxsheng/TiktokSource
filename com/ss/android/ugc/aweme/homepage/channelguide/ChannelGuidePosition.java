package com.ss.android.ugc.aweme.homepage.channelguide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class ChannelGuidePosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChannelGuidePosition[] $VALUES;
    public static final ChannelGuidePosition BOTTOM_BAR;
    public static final ChannelGuidePosition OTHERS;
    public static final ChannelGuidePosition TOP_BAR;
    public final String loc;

    public static EnumEntries<ChannelGuidePosition> getEntries() {
        return $ENTRIES;
    }

    public final String getLoc() {
        return this.loc;
    }

    public static ChannelGuidePosition[] values() {
        return (ChannelGuidePosition[]) $VALUES.clone();
    }

    static {
        ChannelGuidePosition channelGuidePosition = new ChannelGuidePosition("TOP_BAR", 0, "top_bar");
        TOP_BAR = channelGuidePosition;
        ChannelGuidePosition channelGuidePosition2 = new ChannelGuidePosition("BOTTOM_BAR", 1, "bottom_bar");
        BOTTOM_BAR = channelGuidePosition2;
        ChannelGuidePosition channelGuidePosition3 = new ChannelGuidePosition("OTHERS", 2, "unknown");
        OTHERS = channelGuidePosition3;
        ChannelGuidePosition[] channelGuidePositionArr = {channelGuidePosition, channelGuidePosition2, channelGuidePosition3};
        $VALUES = channelGuidePositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(channelGuidePositionArr);
    }

    public static ChannelGuidePosition valueOf(String str) {
        return (ChannelGuidePosition) Enum.valueOf(ChannelGuidePosition.class, str);
    }

    public ChannelGuidePosition(String str, int i, String str2) {
        this.loc = str2;
    }
}
