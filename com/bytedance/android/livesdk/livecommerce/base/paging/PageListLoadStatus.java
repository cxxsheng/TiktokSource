package com.bytedance.android.livesdk.livecommerce.base.paging;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class PageListLoadStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PageListLoadStatus[] $VALUES;
    public static final PageListLoadStatus Initialize;
    public static final PageListLoadStatus InitializeEmpty;
    public static final PageListLoadStatus InitializeError;
    public static final PageListLoadStatus InitializeSuccess;
    public static final PageListLoadStatus LoadMoreEnd;
    public static final PageListLoadStatus LoadMoreError;
    public static final PageListLoadStatus LoadMoreIn;
    public static final PageListLoadStatus LoadMoreSuccess;

    public static EnumEntries<PageListLoadStatus> getEntries() {
        return $ENTRIES;
    }

    public static PageListLoadStatus[] values() {
        return (PageListLoadStatus[]) $VALUES.clone();
    }

    static {
        PageListLoadStatus pageListLoadStatus = new PageListLoadStatus("Initialize", 0);
        Initialize = pageListLoadStatus;
        PageListLoadStatus pageListLoadStatus2 = new PageListLoadStatus("InitializeSuccess", 1);
        InitializeSuccess = pageListLoadStatus2;
        PageListLoadStatus pageListLoadStatus3 = new PageListLoadStatus("InitializeError", 2);
        InitializeError = pageListLoadStatus3;
        PageListLoadStatus pageListLoadStatus4 = new PageListLoadStatus("InitializeEmpty", 3);
        InitializeEmpty = pageListLoadStatus4;
        PageListLoadStatus pageListLoadStatus5 = new PageListLoadStatus("LoadMoreIn", 4);
        LoadMoreIn = pageListLoadStatus5;
        PageListLoadStatus pageListLoadStatus6 = new PageListLoadStatus("LoadMoreSuccess", 5);
        LoadMoreSuccess = pageListLoadStatus6;
        PageListLoadStatus pageListLoadStatus7 = new PageListLoadStatus("LoadMoreError", 6);
        LoadMoreError = pageListLoadStatus7;
        PageListLoadStatus pageListLoadStatus8 = new PageListLoadStatus("LoadMoreEnd", 7);
        LoadMoreEnd = pageListLoadStatus8;
        PageListLoadStatus[] pageListLoadStatusArr = {pageListLoadStatus, pageListLoadStatus2, pageListLoadStatus3, pageListLoadStatus4, pageListLoadStatus5, pageListLoadStatus6, pageListLoadStatus7, pageListLoadStatus8};
        $VALUES = pageListLoadStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pageListLoadStatusArr);
    }

    public static PageListLoadStatus valueOf(String str) {
        return (PageListLoadStatus) Enum.valueOf(PageListLoadStatus.class, str);
    }

    public PageListLoadStatus(String str, int i) {
    }
}
