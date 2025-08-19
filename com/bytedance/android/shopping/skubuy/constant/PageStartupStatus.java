package com.bytedance.android.shopping.skubuy.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class PageStartupStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PageStartupStatus[] $VALUES;
    public static final PageStartupStatus LOADING;
    public static final PageStartupStatus PAGE_ERROR;
    public static final PageStartupStatus PAY_FAIL;
    public static final PageStartupStatus PAY_SUCCESS;
    public static final PageStartupStatus RENDERING;
    public static final PageStartupStatus RENDER_FINISH;
    public final String rawValue;

    public static EnumEntries<PageStartupStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    public static PageStartupStatus[] values() {
        return (PageStartupStatus[]) $VALUES.clone();
    }

    static {
        PageStartupStatus pageStartupStatus = new PageStartupStatus("LOADING", 0, "loading");
        LOADING = pageStartupStatus;
        PageStartupStatus pageStartupStatus2 = new PageStartupStatus("RENDERING", 1, "rendering");
        RENDERING = pageStartupStatus2;
        PageStartupStatus pageStartupStatus3 = new PageStartupStatus("RENDER_FINISH", 2, "renderFinish");
        RENDER_FINISH = pageStartupStatus3;
        PageStartupStatus pageStartupStatus4 = new PageStartupStatus("PAGE_ERROR", 3, "pageError");
        PAGE_ERROR = pageStartupStatus4;
        PageStartupStatus pageStartupStatus5 = new PageStartupStatus("PAY_SUCCESS", 4, "PaySuccess");
        PAY_SUCCESS = pageStartupStatus5;
        PageStartupStatus pageStartupStatus6 = new PageStartupStatus("PAY_FAIL", 5, "PayFail");
        PAY_FAIL = pageStartupStatus6;
        PageStartupStatus[] pageStartupStatusArr = {pageStartupStatus, pageStartupStatus2, pageStartupStatus3, pageStartupStatus4, pageStartupStatus5, pageStartupStatus6};
        $VALUES = pageStartupStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pageStartupStatusArr);
    }

    public static PageStartupStatus valueOf(String str) {
        return (PageStartupStatus) Enum.valueOf(PageStartupStatus.class, str);
    }

    public PageStartupStatus(String str, int i, String str2) {
        this.rawValue = str2;
    }
}
