package com.bytedance.dux.toast;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class DuxToastStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DuxToastStyle[] $VALUES;
    public static final DuxToastStyle DuxCustom;
    public static final DuxToastStyle System;

    public static EnumEntries<DuxToastStyle> getEntries() {
        return $ENTRIES;
    }

    public static DuxToastStyle[] values() {
        return (DuxToastStyle[]) $VALUES.clone();
    }

    static {
        DuxToastStyle duxToastStyle = new DuxToastStyle("System", 0);
        System = duxToastStyle;
        DuxToastStyle duxToastStyle2 = new DuxToastStyle("DuxCustom", 1);
        DuxCustom = duxToastStyle2;
        DuxToastStyle[] duxToastStyleArr = {duxToastStyle, duxToastStyle2};
        $VALUES = duxToastStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(duxToastStyleArr);
    }

    public static DuxToastStyle valueOf(String str) {
        return (DuxToastStyle) Enum.valueOf(DuxToastStyle.class, str);
    }

    public DuxToastStyle(String str, int i) {
    }
}
