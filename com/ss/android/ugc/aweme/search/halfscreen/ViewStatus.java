package com.ss.android.ugc.aweme.search.halfscreen;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class ViewStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ViewStatus[] $VALUES;
    public static final ViewStatus COLLAPSED;
    public static final ViewStatus EXPANDED;

    public static EnumEntries<ViewStatus> getEntries() {
        return $ENTRIES;
    }

    public static ViewStatus[] values() {
        return (ViewStatus[]) $VALUES.clone();
    }

    static {
        ViewStatus viewStatus = new ViewStatus("COLLAPSED", 0);
        COLLAPSED = viewStatus;
        ViewStatus viewStatus2 = new ViewStatus("EXPANDED", 1);
        EXPANDED = viewStatus2;
        ViewStatus[] viewStatusArr = {viewStatus, viewStatus2};
        $VALUES = viewStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(viewStatusArr);
    }

    public static ViewStatus valueOf(String str) {
        return (ViewStatus) Enum.valueOf(ViewStatus.class, str);
    }

    public ViewStatus(String str, int i) {
    }
}
