package com.bytedance.ies.ugc.aweme.dito.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class LayoutTypology {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LayoutTypology[] $VALUES;
    public static final LayoutTypology BODY_AS_POPUP;
    public static final LayoutTypology FULL_PAGE_AS_POPUP;

    public static EnumEntries<LayoutTypology> getEntries() {
        return $ENTRIES;
    }

    public static LayoutTypology[] values() {
        return (LayoutTypology[]) $VALUES.clone();
    }

    static {
        LayoutTypology layoutTypology = new LayoutTypology("BODY_AS_POPUP", 0);
        BODY_AS_POPUP = layoutTypology;
        LayoutTypology layoutTypology2 = new LayoutTypology("FULL_PAGE_AS_POPUP", 1);
        FULL_PAGE_AS_POPUP = layoutTypology2;
        LayoutTypology[] layoutTypologyArr = {layoutTypology, layoutTypology2};
        $VALUES = layoutTypologyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(layoutTypologyArr);
    }

    public static LayoutTypology valueOf(String str) {
        return (LayoutTypology) Enum.valueOf(LayoutTypology.class, str);
    }

    public LayoutTypology(String str, int i) {
    }
}
