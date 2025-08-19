package com.ss.android.ugc.aweme.bullet.transcode;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class PageLoadStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PageLoadStatus[] $VALUES;
    public static final PageLoadStatus DEFAULT;
    public static final PageLoadStatus ON_FCP;
    public static final PageLoadStatus ON_KIT_VIEW_CREATE;
    public static final PageLoadStatus ON_PAGE_FINISHED;
    public static final PageLoadStatus ON_PAGE_START;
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
        PageLoadStatus pageLoadStatus = new PageLoadStatus("DEFAULT", 0, 0);
        DEFAULT = pageLoadStatus;
        PageLoadStatus pageLoadStatus2 = new PageLoadStatus("ON_KIT_VIEW_CREATE", 1, 100);
        ON_KIT_VIEW_CREATE = pageLoadStatus2;
        PageLoadStatus pageLoadStatus3 = new PageLoadStatus("ON_PAGE_START", 2, CameraPositionSearchWaitTime.DEFAULT);
        ON_PAGE_START = pageLoadStatus3;
        PageLoadStatus pageLoadStatus4 = new PageLoadStatus("ON_FCP", 3, 300);
        ON_FCP = pageLoadStatus4;
        PageLoadStatus pageLoadStatus5 = new PageLoadStatus("ON_PAGE_FINISHED", 4, 400);
        ON_PAGE_FINISHED = pageLoadStatus5;
        PageLoadStatus[] pageLoadStatusArr = {pageLoadStatus, pageLoadStatus2, pageLoadStatus3, pageLoadStatus4, pageLoadStatus5};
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
