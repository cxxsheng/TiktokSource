package com.bytedance.android.window.shop.repository.tab.entity;

import X.C606900NkT;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class WindowLayoutType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowLayoutType[] $VALUES;
    public static final C606900NkT Companion;
    public static final WindowLayoutType DOUBLECOLUMN;
    public static final WindowLayoutType SINGLECOLUMN;
    public final int type;

    public static EnumEntries<WindowLayoutType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static WindowLayoutType[] values() {
        return (WindowLayoutType[]) $VALUES.clone();
    }

    static {
        WindowLayoutType windowLayoutType = new WindowLayoutType("SINGLECOLUMN", 0, 0);
        SINGLECOLUMN = windowLayoutType;
        WindowLayoutType windowLayoutType2 = new WindowLayoutType("DOUBLECOLUMN", 1, 1);
        DOUBLECOLUMN = windowLayoutType2;
        WindowLayoutType[] windowLayoutTypeArr = {windowLayoutType, windowLayoutType2};
        $VALUES = windowLayoutTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowLayoutTypeArr);
        Companion = new C606900NkT();
    }

    public static WindowLayoutType valueOf(String str) {
        return (WindowLayoutType) Enum.valueOf(WindowLayoutType.class, str);
    }

    public WindowLayoutType(String str, int i, int i2) {
        this.type = i2;
    }
}
