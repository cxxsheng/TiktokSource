package com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.adapter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class Style {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Style[] $VALUES;
    public static final Style ALL;
    public static final Style EMPTY;
    public static final Style NO_ALL_PERMISSION;
    public static final Style NO_AUDIO_PERMISSION;
    public static final Style NO_DATA_AND_AUDIO_PERMISSION;

    public static EnumEntries<Style> getEntries() {
        return $ENTRIES;
    }

    public static Style[] values() {
        return (Style[]) $VALUES.clone();
    }

    static {
        Style style = new Style("NO_ALL_PERMISSION", 0);
        NO_ALL_PERMISSION = style;
        Style style2 = new Style("NO_DATA_AND_AUDIO_PERMISSION", 1);
        NO_DATA_AND_AUDIO_PERMISSION = style2;
        Style style3 = new Style("NO_AUDIO_PERMISSION", 2);
        NO_AUDIO_PERMISSION = style3;
        Style style4 = new Style("EMPTY", 3);
        EMPTY = style4;
        Style style5 = new Style("ALL", 4);
        ALL = style5;
        Style[] styleArr = {style, style2, style3, style4, style5};
        $VALUES = styleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(styleArr);
    }

    public static Style valueOf(String str) {
        return (Style) Enum.valueOf(Style.class, str);
    }

    public Style(String str, int i) {
    }
}
