package com.ss.android.ugc.aweme.search.performance;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class JatoTrigger {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ JatoTrigger[] $VALUES;
    public static final JatoTrigger ALL;
    public static final JatoTrigger ON_REFRESH;
    public static final JatoTrigger ON_REFRESH_FORECAST_START;
    public static final JatoTrigger ON_SCROLL;
    public static final JatoTrigger ON_SHOW_LOAD_MORE_RESULT;
    public static final JatoTrigger PAGE_LAUNCH;
    public static final JatoTrigger SEARCH_PAGE_LAUNCH;

    public static EnumEntries<JatoTrigger> getEntries() {
        return $ENTRIES;
    }

    public static JatoTrigger[] values() {
        return (JatoTrigger[]) $VALUES.clone();
    }

    static {
        JatoTrigger jatoTrigger = new JatoTrigger("ALL", 0);
        ALL = jatoTrigger;
        JatoTrigger jatoTrigger2 = new JatoTrigger("ON_REFRESH", 1);
        ON_REFRESH = jatoTrigger2;
        JatoTrigger jatoTrigger3 = new JatoTrigger("ON_REFRESH_FORECAST_START", 2);
        ON_REFRESH_FORECAST_START = jatoTrigger3;
        JatoTrigger jatoTrigger4 = new JatoTrigger("ON_SHOW_LOAD_MORE_RESULT", 3);
        ON_SHOW_LOAD_MORE_RESULT = jatoTrigger4;
        JatoTrigger jatoTrigger5 = new JatoTrigger("SEARCH_PAGE_LAUNCH", 4);
        SEARCH_PAGE_LAUNCH = jatoTrigger5;
        JatoTrigger jatoTrigger6 = new JatoTrigger("PAGE_LAUNCH", 5);
        PAGE_LAUNCH = jatoTrigger6;
        JatoTrigger jatoTrigger7 = new JatoTrigger("ON_SCROLL", 6);
        ON_SCROLL = jatoTrigger7;
        JatoTrigger[] jatoTriggerArr = {jatoTrigger, jatoTrigger2, jatoTrigger3, jatoTrigger4, jatoTrigger5, jatoTrigger6, jatoTrigger7};
        $VALUES = jatoTriggerArr;
        $ENTRIES = EnumEntriesKt.enumEntries(jatoTriggerArr);
    }

    public static JatoTrigger valueOf(String str) {
        return (JatoTrigger) Enum.valueOf(JatoTrigger.class, str);
    }

    public JatoTrigger(String str, int i) {
    }
}
