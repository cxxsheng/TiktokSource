package com.ss.android.ugc.aweme.profile.cardentry;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class Page {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Page[] $VALUES;
    public static final Page ALL_FUNCTION;
    public static final Page ALL_SERVICE;
    public static final Page MY_PROFILE;

    public static EnumEntries<Page> getEntries() {
        return $ENTRIES;
    }

    public static Page[] values() {
        return (Page[]) $VALUES.clone();
    }

    static {
        Page page = new Page("MY_PROFILE", 0);
        MY_PROFILE = page;
        Page page2 = new Page("ALL_FUNCTION", 1);
        ALL_FUNCTION = page2;
        Page page3 = new Page("ALL_SERVICE", 2);
        ALL_SERVICE = page3;
        Page[] pageArr = {page, page2, page3};
        $VALUES = pageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pageArr);
    }

    public static Page valueOf(String str) {
        return (Page) Enum.valueOf(Page.class, str);
    }

    public Page(String str, int i) {
    }
}
