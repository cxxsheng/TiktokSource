package com.ss.android.ugc.aweme.payment.trackevent;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class ViewStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ViewStatus[] $VALUES;
    public static final ViewStatus DEFAULT;
    public static final ViewStatus NO_TRY;
    public static final ViewStatus TRY;
    public static final ViewStatus TRY_END;
    public final String value;

    public static EnumEntries<ViewStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ViewStatus[] values() {
        return (ViewStatus[]) $VALUES.clone();
    }

    static {
        ViewStatus viewStatus = new ViewStatus("DEFAULT", 0, "default");
        DEFAULT = viewStatus;
        ViewStatus viewStatus2 = new ViewStatus("TRY", 1, "try");
        TRY = viewStatus2;
        ViewStatus viewStatus3 = new ViewStatus("TRY_END", 2, "try_end");
        TRY_END = viewStatus3;
        ViewStatus viewStatus4 = new ViewStatus("NO_TRY", 3, "no_try");
        NO_TRY = viewStatus4;
        ViewStatus[] viewStatusArr = {viewStatus, viewStatus2, viewStatus3, viewStatus4};
        $VALUES = viewStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(viewStatusArr);
    }

    public static ViewStatus valueOf(String str) {
        return (ViewStatus) Enum.valueOf(ViewStatus.class, str);
    }

    public ViewStatus(String str, int i, String str2) {
        this.value = str2;
    }
}
