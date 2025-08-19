package com.ss.android.ugc.aweme.mate.matelist.search;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class MateSearchEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MateSearchEvent[] $VALUES;
    public static final MateSearchEvent Enter;
    public static final MateSearchEvent HideSearchResult;
    public static final MateSearchEvent Init;
    public static final MateSearchEvent Quit;
    public static final MateSearchEvent ShowSearchResult;

    public static EnumEntries<MateSearchEvent> getEntries() {
        return $ENTRIES;
    }

    public static MateSearchEvent[] values() {
        return (MateSearchEvent[]) $VALUES.clone();
    }

    static {
        MateSearchEvent mateSearchEvent = new MateSearchEvent("Init", 0);
        Init = mateSearchEvent;
        MateSearchEvent mateSearchEvent2 = new MateSearchEvent("Enter", 1);
        Enter = mateSearchEvent2;
        MateSearchEvent mateSearchEvent3 = new MateSearchEvent("ShowSearchResult", 2);
        ShowSearchResult = mateSearchEvent3;
        MateSearchEvent mateSearchEvent4 = new MateSearchEvent("HideSearchResult", 3);
        HideSearchResult = mateSearchEvent4;
        MateSearchEvent mateSearchEvent5 = new MateSearchEvent("Quit", 4);
        Quit = mateSearchEvent5;
        MateSearchEvent[] mateSearchEventArr = {mateSearchEvent, mateSearchEvent2, mateSearchEvent3, mateSearchEvent4, mateSearchEvent5};
        $VALUES = mateSearchEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mateSearchEventArr);
    }

    public static MateSearchEvent valueOf(String str) {
        return (MateSearchEvent) Enum.valueOf(MateSearchEvent.class, str);
    }

    public MateSearchEvent(String str, int i) {
    }
}
