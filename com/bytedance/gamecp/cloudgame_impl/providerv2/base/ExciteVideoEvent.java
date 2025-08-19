package com.bytedance.gamecp.cloudgame_impl.providerv2.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class ExciteVideoEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExciteVideoEvent[] $VALUES;
    public static final ExciteVideoEvent CLOSE_PAGE;
    public static final ExciteVideoEvent COUNT_DOWN_END;
    public static final ExciteVideoEvent PAGE_OPEN_FAIL;
    public static final ExciteVideoEvent PAGE_OPEN_SUC;
    public static final ExciteVideoEvent START_REQ_AD;
    public final int value;

    public static EnumEntries<ExciteVideoEvent> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ExciteVideoEvent[] values() {
        return (ExciteVideoEvent[]) $VALUES.clone();
    }

    static {
        ExciteVideoEvent exciteVideoEvent = new ExciteVideoEvent("START_REQ_AD", 0, 0);
        START_REQ_AD = exciteVideoEvent;
        ExciteVideoEvent exciteVideoEvent2 = new ExciteVideoEvent("PAGE_OPEN_SUC", 1, 1);
        PAGE_OPEN_SUC = exciteVideoEvent2;
        ExciteVideoEvent exciteVideoEvent3 = new ExciteVideoEvent("PAGE_OPEN_FAIL", 2, 2);
        PAGE_OPEN_FAIL = exciteVideoEvent3;
        ExciteVideoEvent exciteVideoEvent4 = new ExciteVideoEvent("CLOSE_PAGE", 3, 3);
        CLOSE_PAGE = exciteVideoEvent4;
        ExciteVideoEvent exciteVideoEvent5 = new ExciteVideoEvent("COUNT_DOWN_END", 4, 4);
        COUNT_DOWN_END = exciteVideoEvent5;
        ExciteVideoEvent[] exciteVideoEventArr = {exciteVideoEvent, exciteVideoEvent2, exciteVideoEvent3, exciteVideoEvent4, exciteVideoEvent5};
        $VALUES = exciteVideoEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(exciteVideoEventArr);
    }

    public static ExciteVideoEvent valueOf(String str) {
        return (ExciteVideoEvent) Enum.valueOf(ExciteVideoEvent.class, str);
    }

    public ExciteVideoEvent(String str, int i, int i2) {
        this.value = i2;
    }
}
