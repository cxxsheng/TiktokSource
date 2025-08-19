package com.ss.android.ugc.aweme.profile.cardentry;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CardReportEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CardReportEvent[] $VALUES;
    public static final CardReportEvent CLICK;
    public static final CardReportEvent SHOW;

    public static EnumEntries<CardReportEvent> getEntries() {
        return $ENTRIES;
    }

    public static CardReportEvent[] values() {
        return (CardReportEvent[]) $VALUES.clone();
    }

    static {
        CardReportEvent cardReportEvent = new CardReportEvent("CLICK", 0);
        CLICK = cardReportEvent;
        CardReportEvent cardReportEvent2 = new CardReportEvent("SHOW", 1);
        SHOW = cardReportEvent2;
        CardReportEvent[] cardReportEventArr = {cardReportEvent, cardReportEvent2};
        $VALUES = cardReportEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cardReportEventArr);
    }

    public static CardReportEvent valueOf(String str) {
        return (CardReportEvent) Enum.valueOf(CardReportEvent.class, str);
    }

    public CardReportEvent(String str, int i) {
    }
}
