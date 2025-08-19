package com.ss.android.ugc.aweme.familiar.performance.lego;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class GetStatusViewWay {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GetStatusViewWay[] $VALUES;
    public static final GetStatusViewWay CREATE_NOW;
    public static final GetStatusViewWay DOT_TRIGGER;
    public static final GetStatusViewWay PRELOAD_TASK;
    public final String way;

    public static EnumEntries<GetStatusViewWay> getEntries() {
        return $ENTRIES;
    }

    public final String getWay() {
        return this.way;
    }

    public static GetStatusViewWay[] values() {
        return (GetStatusViewWay[]) $VALUES.clone();
    }

    static {
        GetStatusViewWay getStatusViewWay = new GetStatusViewWay("PRELOAD_TASK", 0, "preload_task");
        PRELOAD_TASK = getStatusViewWay;
        GetStatusViewWay getStatusViewWay2 = new GetStatusViewWay("DOT_TRIGGER", 1, "dot_trigger");
        DOT_TRIGGER = getStatusViewWay2;
        GetStatusViewWay getStatusViewWay3 = new GetStatusViewWay("CREATE_NOW", 2, "create_now");
        CREATE_NOW = getStatusViewWay3;
        GetStatusViewWay[] getStatusViewWayArr = {getStatusViewWay, getStatusViewWay2, getStatusViewWay3};
        $VALUES = getStatusViewWayArr;
        $ENTRIES = EnumEntriesKt.enumEntries(getStatusViewWayArr);
    }

    public static GetStatusViewWay valueOf(String str) {
        return (GetStatusViewWay) Enum.valueOf(GetStatusViewWay.class, str);
    }

    public GetStatusViewWay(String str, int i, String str2) {
        this.way = str2;
    }
}
