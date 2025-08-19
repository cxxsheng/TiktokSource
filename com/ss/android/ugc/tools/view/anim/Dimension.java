package com.ss.android.ugc.tools.view.anim;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class Dimension {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Dimension[] $VALUES;
    public static final Dimension HEIGHT;
    public static final Dimension WIDTH;

    public static EnumEntries<Dimension> getEntries() {
        return $ENTRIES;
    }

    public static Dimension[] values() {
        return (Dimension[]) $VALUES.clone();
    }

    static {
        Dimension dimension = new Dimension("WIDTH", 0);
        WIDTH = dimension;
        Dimension dimension2 = new Dimension("HEIGHT", 1);
        HEIGHT = dimension2;
        Dimension[] dimensionArr = {dimension, dimension2};
        $VALUES = dimensionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dimensionArr);
    }

    public static Dimension valueOf(String str) {
        return (Dimension) Enum.valueOf(Dimension.class, str);
    }

    public Dimension(String str, int i) {
    }
}
