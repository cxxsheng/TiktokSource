package com.bytedance.android.shopping.store.mall.follows;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class PageLoadStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PageLoadStatus[] $VALUES;
    public static final PageLoadStatus EMPTY;
    public static final PageLoadStatus ERROR;
    public static final PageLoadStatus SUCCESS;
    public final int value;

    public static EnumEntries<PageLoadStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PageLoadStatus[] values() {
        return (PageLoadStatus[]) $VALUES.clone();
    }

    static {
        PageLoadStatus pageLoadStatus = new PageLoadStatus("SUCCESS", 0, 0);
        SUCCESS = pageLoadStatus;
        PageLoadStatus pageLoadStatus2 = new PageLoadStatus("EMPTY", 1, 1);
        EMPTY = pageLoadStatus2;
        PageLoadStatus pageLoadStatus3 = new PageLoadStatus("ERROR", 2, 2);
        ERROR = pageLoadStatus3;
        PageLoadStatus[] pageLoadStatusArr = {pageLoadStatus, pageLoadStatus2, pageLoadStatus3};
        $VALUES = pageLoadStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pageLoadStatusArr);
    }

    public static PageLoadStatus valueOf(String str) {
        return (PageLoadStatus) Enum.valueOf(PageLoadStatus.class, str);
    }

    public PageLoadStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
