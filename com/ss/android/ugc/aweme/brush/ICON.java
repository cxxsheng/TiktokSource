package com.ss.android.ugc.aweme.brush;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class ICON {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ICON[] $VALUES;
    public static final ICON REDO;
    public static final ICON UNDO;

    public static EnumEntries<ICON> getEntries() {
        return $ENTRIES;
    }

    public static ICON[] values() {
        return (ICON[]) $VALUES.clone();
    }

    static {
        ICON icon = new ICON("UNDO", 0);
        UNDO = icon;
        ICON icon2 = new ICON("REDO", 1);
        REDO = icon2;
        ICON[] iconArr = {icon, icon2};
        $VALUES = iconArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iconArr);
    }

    public static ICON valueOf(String str) {
        return (ICON) Enum.valueOf(ICON.class, str);
    }

    public ICON(String str, int i) {
    }
}
