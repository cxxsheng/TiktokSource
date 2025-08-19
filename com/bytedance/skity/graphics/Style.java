package com.bytedance.skity.graphics;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class Style {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Style[] $VALUES;
    public static final Style Fill;
    public static final Style Stroke;
    public static final Style StrokeAndFill;
    public static final Style StrokeThenFill;

    public static EnumEntries<Style> getEntries() {
        return $ENTRIES;
    }

    public static Style[] values() {
        return (Style[]) $VALUES.clone();
    }

    static {
        Style style = new Style("Fill", 0);
        Fill = style;
        Style style2 = new Style("Stroke", 1);
        Stroke = style2;
        Style style3 = new Style("StrokeAndFill", 2);
        StrokeAndFill = style3;
        Style style4 = new Style("StrokeThenFill", 3);
        StrokeThenFill = style4;
        Style[] styleArr = {style, style2, style3, style4};
        $VALUES = styleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(styleArr);
    }

    public static Style valueOf(String str) {
        return (Style) Enum.valueOf(Style.class, str);
    }

    public Style(String str, int i) {
    }
}
