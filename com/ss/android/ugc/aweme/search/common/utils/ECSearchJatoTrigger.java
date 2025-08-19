package com.ss.android.ugc.aweme.search.common.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class ECSearchJatoTrigger {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECSearchJatoTrigger[] $VALUES;
    public static final ECSearchJatoTrigger ALL;
    public static final ECSearchJatoTrigger ON_REFRESH;
    public static final ECSearchJatoTrigger ON_REFRESH_FORECAST_START;
    public static final ECSearchJatoTrigger ON_SCROLL;
    public static final ECSearchJatoTrigger ON_SHOW_LOAD_MORE_RESULT;
    public static final ECSearchJatoTrigger PAGE_LAUNCH;
    public static final ECSearchJatoTrigger SEARCH_PAGE_LAUNCH;

    public static EnumEntries<ECSearchJatoTrigger> getEntries() {
        return $ENTRIES;
    }

    public static ECSearchJatoTrigger[] values() {
        return (ECSearchJatoTrigger[]) $VALUES.clone();
    }

    static {
        ECSearchJatoTrigger eCSearchJatoTrigger = new ECSearchJatoTrigger("ALL", 0);
        ALL = eCSearchJatoTrigger;
        ECSearchJatoTrigger eCSearchJatoTrigger2 = new ECSearchJatoTrigger("ON_REFRESH", 1);
        ON_REFRESH = eCSearchJatoTrigger2;
        ECSearchJatoTrigger eCSearchJatoTrigger3 = new ECSearchJatoTrigger("ON_REFRESH_FORECAST_START", 2);
        ON_REFRESH_FORECAST_START = eCSearchJatoTrigger3;
        ECSearchJatoTrigger eCSearchJatoTrigger4 = new ECSearchJatoTrigger("ON_SHOW_LOAD_MORE_RESULT", 3);
        ON_SHOW_LOAD_MORE_RESULT = eCSearchJatoTrigger4;
        ECSearchJatoTrigger eCSearchJatoTrigger5 = new ECSearchJatoTrigger("SEARCH_PAGE_LAUNCH", 4);
        SEARCH_PAGE_LAUNCH = eCSearchJatoTrigger5;
        ECSearchJatoTrigger eCSearchJatoTrigger6 = new ECSearchJatoTrigger("PAGE_LAUNCH", 5);
        PAGE_LAUNCH = eCSearchJatoTrigger6;
        ECSearchJatoTrigger eCSearchJatoTrigger7 = new ECSearchJatoTrigger("ON_SCROLL", 6);
        ON_SCROLL = eCSearchJatoTrigger7;
        ECSearchJatoTrigger[] eCSearchJatoTriggerArr = {eCSearchJatoTrigger, eCSearchJatoTrigger2, eCSearchJatoTrigger3, eCSearchJatoTrigger4, eCSearchJatoTrigger5, eCSearchJatoTrigger6, eCSearchJatoTrigger7};
        $VALUES = eCSearchJatoTriggerArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eCSearchJatoTriggerArr);
    }

    public static ECSearchJatoTrigger valueOf(String str) {
        return (ECSearchJatoTrigger) Enum.valueOf(ECSearchJatoTrigger.class, str);
    }

    public ECSearchJatoTrigger(String str, int i) {
    }
}
