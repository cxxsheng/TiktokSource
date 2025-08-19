package com.ss.android.ugc.aweme.commerce.service.models;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class PageInternalFlowStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PageInternalFlowStyle[] $VALUES;
    public static final PageInternalFlowStyle PageInternalFlowStyleDefault;
    public static final PageInternalFlowStyle PageInternalFlowStyleFirstCartTile;
    public static final PageInternalFlowStyle PageInternalFlowStyleTile;

    public static EnumEntries<PageInternalFlowStyle> getEntries() {
        return $ENTRIES;
    }

    public static PageInternalFlowStyle[] values() {
        return (PageInternalFlowStyle[]) $VALUES.clone();
    }

    static {
        PageInternalFlowStyle pageInternalFlowStyle = new PageInternalFlowStyle("PageInternalFlowStyleDefault", 0);
        PageInternalFlowStyleDefault = pageInternalFlowStyle;
        PageInternalFlowStyle pageInternalFlowStyle2 = new PageInternalFlowStyle("PageInternalFlowStyleTile", 1);
        PageInternalFlowStyleTile = pageInternalFlowStyle2;
        PageInternalFlowStyle pageInternalFlowStyle3 = new PageInternalFlowStyle("PageInternalFlowStyleFirstCartTile", 2);
        PageInternalFlowStyleFirstCartTile = pageInternalFlowStyle3;
        PageInternalFlowStyle[] pageInternalFlowStyleArr = {pageInternalFlowStyle, pageInternalFlowStyle2, pageInternalFlowStyle3};
        $VALUES = pageInternalFlowStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pageInternalFlowStyleArr);
    }

    public static PageInternalFlowStyle valueOf(String str) {
        return (PageInternalFlowStyle) Enum.valueOf(PageInternalFlowStyle.class, str);
    }

    public PageInternalFlowStyle(String str, int i) {
    }
}
