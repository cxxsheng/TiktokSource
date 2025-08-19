package com.bytedance.android.shopping.skubuy.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class PageAvailability {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PageAvailability[] $VALUES;
    public static final PageAvailability ALL_FOR_FORBIDDEN;
    public static final PageAvailability FAILED;
    public static final PageAvailability SUCCESS;
    public final int rawValue;

    public static EnumEntries<PageAvailability> getEntries() {
        return $ENTRIES;
    }

    public final int getRawValue() {
        return this.rawValue;
    }

    public static PageAvailability[] values() {
        return (PageAvailability[]) $VALUES.clone();
    }

    static {
        PageAvailability pageAvailability = new PageAvailability("FAILED", 0, 0);
        FAILED = pageAvailability;
        PageAvailability pageAvailability2 = new PageAvailability("ALL_FOR_FORBIDDEN", 1, 1);
        ALL_FOR_FORBIDDEN = pageAvailability2;
        PageAvailability pageAvailability3 = new PageAvailability("SUCCESS", 2, 2);
        SUCCESS = pageAvailability3;
        PageAvailability[] pageAvailabilityArr = {pageAvailability, pageAvailability2, pageAvailability3};
        $VALUES = pageAvailabilityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pageAvailabilityArr);
    }

    public static PageAvailability valueOf(String str) {
        return (PageAvailability) Enum.valueOf(PageAvailability.class, str);
    }

    public PageAvailability(String str, int i, int i2) {
        this.rawValue = i2;
    }
}
