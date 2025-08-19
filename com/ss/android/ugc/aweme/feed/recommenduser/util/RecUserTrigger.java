package com.ss.android.ugc.aweme.feed.recommenduser.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class RecUserTrigger {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecUserTrigger[] $VALUES;
    public static final RecUserTrigger EMPTY_HISTORY_DATA;
    public static final RecUserTrigger EMPTY_PAGE;
    public static final RecUserTrigger EMPTY_UNREAD_DATA;

    public static EnumEntries<RecUserTrigger> getEntries() {
        return $ENTRIES;
    }

    public static RecUserTrigger[] values() {
        return (RecUserTrigger[]) $VALUES.clone();
    }

    static {
        RecUserTrigger recUserTrigger = new RecUserTrigger("EMPTY_PAGE", 0);
        EMPTY_PAGE = recUserTrigger;
        RecUserTrigger recUserTrigger2 = new RecUserTrigger("EMPTY_UNREAD_DATA", 1);
        EMPTY_UNREAD_DATA = recUserTrigger2;
        RecUserTrigger recUserTrigger3 = new RecUserTrigger("EMPTY_HISTORY_DATA", 2);
        EMPTY_HISTORY_DATA = recUserTrigger3;
        RecUserTrigger[] recUserTriggerArr = {recUserTrigger, recUserTrigger2, recUserTrigger3};
        $VALUES = recUserTriggerArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recUserTriggerArr);
    }

    public static RecUserTrigger valueOf(String str) {
        return (RecUserTrigger) Enum.valueOf(RecUserTrigger.class, str);
    }

    public RecUserTrigger(String str, int i) {
    }
}
