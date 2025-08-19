package com.ss.android.ugc.aweme.teen.search.model;

import com.ss.android.ugc.aweme.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class TeenSearchHistoryLast {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TeenSearchHistoryLast[] $VALUES;
    public static final TeenSearchHistoryLast TYPE_CLEAR_ALL;
    public static final TeenSearchHistoryLast TYPE_NONE;
    public static final TeenSearchHistoryLast TYPE_NULL;
    public static final TeenSearchHistoryLast TYPE_SHOW_MORE;
    public final int stateTextRes;

    public static EnumEntries<TeenSearchHistoryLast> getEntries() {
        return $ENTRIES;
    }

    public final int getStateTextRes() {
        return this.stateTextRes;
    }

    public static TeenSearchHistoryLast[] values() {
        return (TeenSearchHistoryLast[]) $VALUES.clone();
    }

    static {
        TeenSearchHistoryLast teenSearchHistoryLast = new TeenSearchHistoryLast("TYPE_NULL", 0, 0);
        TYPE_NULL = teenSearchHistoryLast;
        TeenSearchHistoryLast teenSearchHistoryLast2 = new TeenSearchHistoryLast("TYPE_NONE", 1, 0);
        TYPE_NONE = teenSearchHistoryLast2;
        TeenSearchHistoryLast teenSearchHistoryLast3 = new TeenSearchHistoryLast("TYPE_SHOW_MORE", 2, R.string.__res_0x7f118a01);
        TYPE_SHOW_MORE = teenSearchHistoryLast3;
        TeenSearchHistoryLast teenSearchHistoryLast4 = new TeenSearchHistoryLast("TYPE_CLEAR_ALL", 3, R.string.__res_0x7f118a06);
        TYPE_CLEAR_ALL = teenSearchHistoryLast4;
        TeenSearchHistoryLast[] teenSearchHistoryLastArr = {teenSearchHistoryLast, teenSearchHistoryLast2, teenSearchHistoryLast3, teenSearchHistoryLast4};
        $VALUES = teenSearchHistoryLastArr;
        $ENTRIES = EnumEntriesKt.enumEntries(teenSearchHistoryLastArr);
    }

    public static TeenSearchHistoryLast valueOf(String str) {
        return (TeenSearchHistoryLast) Enum.valueOf(TeenSearchHistoryLast.class, str);
    }

    public TeenSearchHistoryLast(String str, int i, int i2) {
        this.stateTextRes = i2;
    }
}
