package com.bytedance.android.shopping.collect.container;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class CollectYataQueryFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CollectYataQueryFrom[] $VALUES;
    public static final CollectYataQueryFrom FIRST_ENTER;
    public static final CollectYataQueryFrom LOAD_MORE;
    public static final CollectYataQueryFrom PAGE_BACK;
    public static final CollectYataQueryFrom REFRESH;
    public final String value;

    public static EnumEntries<CollectYataQueryFrom> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CollectYataQueryFrom[] values() {
        return (CollectYataQueryFrom[]) $VALUES.clone();
    }

    static {
        CollectYataQueryFrom collectYataQueryFrom = new CollectYataQueryFrom("FIRST_ENTER", 0, "first_enter");
        FIRST_ENTER = collectYataQueryFrom;
        CollectYataQueryFrom collectYataQueryFrom2 = new CollectYataQueryFrom("LOAD_MORE", 1, "load_more");
        LOAD_MORE = collectYataQueryFrom2;
        CollectYataQueryFrom collectYataQueryFrom3 = new CollectYataQueryFrom("REFRESH", 2, "refresh");
        REFRESH = collectYataQueryFrom3;
        CollectYataQueryFrom collectYataQueryFrom4 = new CollectYataQueryFrom("PAGE_BACK", 3, "page_back");
        PAGE_BACK = collectYataQueryFrom4;
        CollectYataQueryFrom[] collectYataQueryFromArr = {collectYataQueryFrom, collectYataQueryFrom2, collectYataQueryFrom3, collectYataQueryFrom4};
        $VALUES = collectYataQueryFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(collectYataQueryFromArr);
    }

    public static CollectYataQueryFrom valueOf(String str) {
        return (CollectYataQueryFrom) Enum.valueOf(CollectYataQueryFrom.class, str);
    }

    public CollectYataQueryFrom(String str, int i, String str2) {
        this.value = str2;
    }
}
