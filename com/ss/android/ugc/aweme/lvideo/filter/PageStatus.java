package com.ss.android.ugc.aweme.lvideo.filter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class PageStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PageStatus[] $VALUES;
    public static final PageStatus ERROR;
    public static final PageStatus LOADING;
    public static final PageStatus SUCCESS;

    public static EnumEntries<PageStatus> getEntries() {
        return $ENTRIES;
    }

    public static PageStatus[] values() {
        return (PageStatus[]) $VALUES.clone();
    }

    static {
        PageStatus pageStatus = new PageStatus("LOADING", 0);
        LOADING = pageStatus;
        PageStatus pageStatus2 = new PageStatus("ERROR", 1);
        ERROR = pageStatus2;
        PageStatus pageStatus3 = new PageStatus("SUCCESS", 2);
        SUCCESS = pageStatus3;
        PageStatus[] pageStatusArr = {pageStatus, pageStatus2, pageStatus3};
        $VALUES = pageStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pageStatusArr);
    }

    public static PageStatus valueOf(String str) {
        return (PageStatus) Enum.valueOf(PageStatus.class, str);
    }

    public PageStatus(String str, int i) {
    }
}
