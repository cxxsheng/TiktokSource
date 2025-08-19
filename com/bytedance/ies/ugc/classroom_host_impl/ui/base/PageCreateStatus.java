package com.bytedance.ies.ugc.classroom_host_impl.ui.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PageCreateStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PageCreateStatus[] $VALUES;
    public static final PageCreateStatus ACTIVE_INITIAL_FAILED;
    public static final PageCreateStatus CONTAINER_FRAGMENT_LOSS;
    public static final PageCreateStatus CONTAINER_FRAGMENT_THROWABLE;
    public static final PageCreateStatus OUTER_SERVICE_LOSS;
    public static final PageCreateStatus SUCCESS;
    public final int code;

    public static EnumEntries<PageCreateStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static PageCreateStatus[] values() {
        return (PageCreateStatus[]) $VALUES.clone();
    }

    static {
        PageCreateStatus pageCreateStatus = new PageCreateStatus("SUCCESS", 0, 0);
        SUCCESS = pageCreateStatus;
        PageCreateStatus pageCreateStatus2 = new PageCreateStatus("OUTER_SERVICE_LOSS", 1, 1);
        OUTER_SERVICE_LOSS = pageCreateStatus2;
        PageCreateStatus pageCreateStatus3 = new PageCreateStatus("ACTIVE_INITIAL_FAILED", 2, 2);
        ACTIVE_INITIAL_FAILED = pageCreateStatus3;
        PageCreateStatus pageCreateStatus4 = new PageCreateStatus("CONTAINER_FRAGMENT_LOSS", 3, 3);
        CONTAINER_FRAGMENT_LOSS = pageCreateStatus4;
        PageCreateStatus pageCreateStatus5 = new PageCreateStatus("CONTAINER_FRAGMENT_THROWABLE", 4, 4);
        CONTAINER_FRAGMENT_THROWABLE = pageCreateStatus5;
        PageCreateStatus[] pageCreateStatusArr = {pageCreateStatus, pageCreateStatus2, pageCreateStatus3, pageCreateStatus4, pageCreateStatus5};
        $VALUES = pageCreateStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pageCreateStatusArr);
    }

    public static PageCreateStatus valueOf(String str) {
        return (PageCreateStatus) Enum.valueOf(PageCreateStatus.class, str);
    }

    public PageCreateStatus(String str, int i, int i2) {
        this.code = i2;
    }
}
