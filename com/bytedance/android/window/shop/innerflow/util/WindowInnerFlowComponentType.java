package com.bytedance.android.window.shop.innerflow.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class WindowInnerFlowComponentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowInnerFlowComponentType[] $VALUES;
    public static final WindowInnerFlowComponentType FOLLOWTOAST;
    public static final WindowInnerFlowComponentType UNKNOWN;
    public final int type;

    public static EnumEntries<WindowInnerFlowComponentType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static WindowInnerFlowComponentType[] values() {
        return (WindowInnerFlowComponentType[]) $VALUES.clone();
    }

    static {
        WindowInnerFlowComponentType windowInnerFlowComponentType = new WindowInnerFlowComponentType("UNKNOWN", 0, 0);
        UNKNOWN = windowInnerFlowComponentType;
        WindowInnerFlowComponentType windowInnerFlowComponentType2 = new WindowInnerFlowComponentType("FOLLOWTOAST", 1, 1);
        FOLLOWTOAST = windowInnerFlowComponentType2;
        WindowInnerFlowComponentType[] windowInnerFlowComponentTypeArr = {windowInnerFlowComponentType, windowInnerFlowComponentType2};
        $VALUES = windowInnerFlowComponentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowInnerFlowComponentTypeArr);
    }

    public static WindowInnerFlowComponentType valueOf(String str) {
        return (WindowInnerFlowComponentType) Enum.valueOf(WindowInnerFlowComponentType.class, str);
    }

    public WindowInnerFlowComponentType(String str, int i, int i2) {
        this.type = i2;
    }
}
