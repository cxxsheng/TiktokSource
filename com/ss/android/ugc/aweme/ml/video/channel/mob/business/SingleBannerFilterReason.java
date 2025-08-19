package com.ss.android.ugc.aweme.ml.video.channel.mob.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SingleBannerFilterReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SingleBannerFilterReason[] $VALUES;
    public static final SingleBannerFilterReason CLOSED;
    public static final SingleBannerFilterReason DEFAULT;
    public static final SingleBannerFilterReason INVALID_COVER;
    public static final SingleBannerFilterReason INVALID_TIME;
    public static final SingleBannerFilterReason MAX_SHOW_TIME;
    public static final SingleBannerFilterReason UNSUPPORT_CARD_TYPE;

    public static EnumEntries<SingleBannerFilterReason> getEntries() {
        return $ENTRIES;
    }

    public static SingleBannerFilterReason[] values() {
        return (SingleBannerFilterReason[]) $VALUES.clone();
    }

    static {
        SingleBannerFilterReason singleBannerFilterReason = new SingleBannerFilterReason("DEFAULT", 0);
        DEFAULT = singleBannerFilterReason;
        SingleBannerFilterReason singleBannerFilterReason2 = new SingleBannerFilterReason("MAX_SHOW_TIME", 1);
        MAX_SHOW_TIME = singleBannerFilterReason2;
        SingleBannerFilterReason singleBannerFilterReason3 = new SingleBannerFilterReason("CLOSED", 2);
        CLOSED = singleBannerFilterReason3;
        SingleBannerFilterReason singleBannerFilterReason4 = new SingleBannerFilterReason("INVALID_TIME", 3);
        INVALID_TIME = singleBannerFilterReason4;
        SingleBannerFilterReason singleBannerFilterReason5 = new SingleBannerFilterReason("INVALID_COVER", 4);
        INVALID_COVER = singleBannerFilterReason5;
        SingleBannerFilterReason singleBannerFilterReason6 = new SingleBannerFilterReason("UNSUPPORT_CARD_TYPE", 5);
        UNSUPPORT_CARD_TYPE = singleBannerFilterReason6;
        SingleBannerFilterReason[] singleBannerFilterReasonArr = {singleBannerFilterReason, singleBannerFilterReason2, singleBannerFilterReason3, singleBannerFilterReason4, singleBannerFilterReason5, singleBannerFilterReason6};
        $VALUES = singleBannerFilterReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(singleBannerFilterReasonArr);
    }

    public static SingleBannerFilterReason valueOf(String str) {
        return (SingleBannerFilterReason) Enum.valueOf(SingleBannerFilterReason.class, str);
    }

    public SingleBannerFilterReason(String str, int i) {
    }
}
