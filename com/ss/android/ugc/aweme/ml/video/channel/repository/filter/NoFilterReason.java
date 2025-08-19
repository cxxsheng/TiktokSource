package com.ss.android.ugc.aweme.ml.video.channel.repository.filter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class NoFilterReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NoFilterReason[] $VALUES;
    public static final NoFilterReason BANNER;
    public static final NoFilterReason DEBUG_FILTER_OFF;
    public static final NoFilterReason DEFAULT;
    public static final NoFilterReason MOCK_INSERT;
    public static final NoFilterReason OUT_TTL;
    public static final NoFilterReason UG_INSERT;

    public static EnumEntries<NoFilterReason> getEntries() {
        return $ENTRIES;
    }

    public static NoFilterReason[] values() {
        return (NoFilterReason[]) $VALUES.clone();
    }

    static {
        NoFilterReason noFilterReason = new NoFilterReason("DEFAULT", 0);
        DEFAULT = noFilterReason;
        NoFilterReason noFilterReason2 = new NoFilterReason("MOCK_INSERT", 1);
        MOCK_INSERT = noFilterReason2;
        NoFilterReason noFilterReason3 = new NoFilterReason("DEBUG_FILTER_OFF", 2);
        DEBUG_FILTER_OFF = noFilterReason3;
        NoFilterReason noFilterReason4 = new NoFilterReason("BANNER", 3);
        BANNER = noFilterReason4;
        NoFilterReason noFilterReason5 = new NoFilterReason("UG_INSERT", 4);
        UG_INSERT = noFilterReason5;
        NoFilterReason noFilterReason6 = new NoFilterReason("OUT_TTL", 5);
        OUT_TTL = noFilterReason6;
        NoFilterReason[] noFilterReasonArr = {noFilterReason, noFilterReason2, noFilterReason3, noFilterReason4, noFilterReason5, noFilterReason6};
        $VALUES = noFilterReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(noFilterReasonArr);
    }

    public static NoFilterReason valueOf(String str) {
        return (NoFilterReason) Enum.valueOf(NoFilterReason.class, str);
    }

    public NoFilterReason(String str, int i) {
    }
}
