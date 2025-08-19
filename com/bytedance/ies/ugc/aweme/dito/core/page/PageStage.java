package com.bytedance.ies.ugc.aweme.dito.core.page;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PageStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PageStage[] $VALUES;
    public static final PageStage CREATE;
    public static final PageStage PARSE;
    public static final PageStage RENDER;
    public static final PageStage REQUEST;
    public static final PageStage STABLE;

    public static EnumEntries<PageStage> getEntries() {
        return $ENTRIES;
    }

    public static PageStage[] values() {
        return (PageStage[]) $VALUES.clone();
    }

    static {
        PageStage pageStage = new PageStage("CREATE", 0);
        CREATE = pageStage;
        PageStage pageStage2 = new PageStage("REQUEST", 1);
        REQUEST = pageStage2;
        PageStage pageStage3 = new PageStage("PARSE", 2);
        PARSE = pageStage3;
        PageStage pageStage4 = new PageStage("RENDER", 3);
        RENDER = pageStage4;
        PageStage pageStage5 = new PageStage("STABLE", 4);
        STABLE = pageStage5;
        PageStage[] pageStageArr = {pageStage, pageStage2, pageStage3, pageStage4, pageStage5};
        $VALUES = pageStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pageStageArr);
    }

    public static PageStage valueOf(String str) {
        return (PageStage) Enum.valueOf(PageStage.class, str);
    }

    public PageStage(String str, int i) {
    }
}
