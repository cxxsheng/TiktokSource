package com.ss.android.ugc.aweme.discover.widget;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes15.dex */
public final class SearchFlexLayoutConfig {
    public boolean LIZJ;
    public float LIZLLL;
    public boolean LIZ = true;
    public int LIZIZ = 2;
    public Style LJ = Style.GRIDS;
    public final boolean LJFF = true;
    public List<Pair<Integer, Integer>> LJI = CollectionsKt__CollectionsJVMKt.listOf(new Pair(1, 1));
    public int LJII = 4;
    public int LJIIIIZZ = -1;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Style {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Style[] $VALUES;
        public static final Style GRIDS;
        public static final Style SPLICING;

        public static EnumEntries<Style> getEntries() {
            return $ENTRIES;
        }

        public static Style[] values() {
            return (Style[]) $VALUES.clone();
        }

        static {
            Style style = new Style("GRIDS", 0);
            GRIDS = style;
            Style style2 = new Style("SPLICING", 1);
            SPLICING = style2;
            Style[] styleArr = {style, style2};
            $VALUES = styleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(styleArr);
        }

        public static Style valueOf(String str) {
            return (Style) Enum.valueOf(Style.class, str);
        }

        public Style(String str, int i) {
        }
    }
}
