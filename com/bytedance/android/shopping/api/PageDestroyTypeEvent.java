package com.bytedance.android.shopping.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class PageDestroyTypeEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PageDestroyTypeEvent[] $VALUES;
    public static final PageDestroyTypeEvent PRODUCT_DETAIL_FULL;
    public static final PageDestroyTypeEvent PRODUCT_DETAIL_HALF;
    public static final PageDestroyTypeEvent PRODUCT_INNER;

    public static EnumEntries<PageDestroyTypeEvent> getEntries() {
        return $ENTRIES;
    }

    public static PageDestroyTypeEvent[] values() {
        return (PageDestroyTypeEvent[]) $VALUES.clone();
    }

    static {
        PageDestroyTypeEvent pageDestroyTypeEvent = new PageDestroyTypeEvent("PRODUCT_INNER", 0);
        PRODUCT_INNER = pageDestroyTypeEvent;
        PageDestroyTypeEvent pageDestroyTypeEvent2 = new PageDestroyTypeEvent("PRODUCT_DETAIL_FULL", 1);
        PRODUCT_DETAIL_FULL = pageDestroyTypeEvent2;
        PageDestroyTypeEvent pageDestroyTypeEvent3 = new PageDestroyTypeEvent("PRODUCT_DETAIL_HALF", 2);
        PRODUCT_DETAIL_HALF = pageDestroyTypeEvent3;
        PageDestroyTypeEvent[] pageDestroyTypeEventArr = {pageDestroyTypeEvent, pageDestroyTypeEvent2, pageDestroyTypeEvent3};
        $VALUES = pageDestroyTypeEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pageDestroyTypeEventArr);
    }

    public static PageDestroyTypeEvent valueOf(String str) {
        return (PageDestroyTypeEvent) Enum.valueOf(PageDestroyTypeEvent.class, str);
    }

    public PageDestroyTypeEvent(String str, int i) {
    }
}
