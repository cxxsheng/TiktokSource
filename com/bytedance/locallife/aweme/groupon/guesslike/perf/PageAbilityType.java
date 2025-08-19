package com.bytedance.locallife.aweme.groupon.guesslike.perf;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PageAbilityType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PageAbilityType[] $VALUES;
    public static final PageAbilityType NATIVE_CARD_PRELOAD;
    public static final PageAbilityType PREFETCH_PRERENDER;
    public static final PageAbilityType PRELOAD;
    public static final PageAbilityType RENDER_PRIORITY_BOOST;
    public static final PageAbilityType TEMPO;

    public static EnumEntries<PageAbilityType> getEntries() {
        return $ENTRIES;
    }

    public static PageAbilityType[] values() {
        return (PageAbilityType[]) $VALUES.clone();
    }

    static {
        PageAbilityType pageAbilityType = new PageAbilityType("PREFETCH_PRERENDER", 0);
        PREFETCH_PRERENDER = pageAbilityType;
        PageAbilityType pageAbilityType2 = new PageAbilityType("PRELOAD", 1);
        PRELOAD = pageAbilityType2;
        PageAbilityType pageAbilityType3 = new PageAbilityType("RENDER_PRIORITY_BOOST", 2);
        RENDER_PRIORITY_BOOST = pageAbilityType3;
        PageAbilityType pageAbilityType4 = new PageAbilityType("NATIVE_CARD_PRELOAD", 3);
        NATIVE_CARD_PRELOAD = pageAbilityType4;
        PageAbilityType pageAbilityType5 = new PageAbilityType("TEMPO", 4);
        TEMPO = pageAbilityType5;
        PageAbilityType[] pageAbilityTypeArr = {pageAbilityType, pageAbilityType2, pageAbilityType3, pageAbilityType4, pageAbilityType5};
        $VALUES = pageAbilityTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pageAbilityTypeArr);
    }

    public static PageAbilityType valueOf(String str) {
        return (PageAbilityType) Enum.valueOf(PageAbilityType.class, str);
    }

    public PageAbilityType(String str, int i) {
    }
}
