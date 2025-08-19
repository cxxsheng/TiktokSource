package com.bytedance.android.xr.utils.toast;

import X.C1815040xDv;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class ToastType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ToastType[] $VALUES;
    public static final C1815040xDv Companion;
    public static final ToastType TYPE_END;
    public static final ToastType TYPE_INSTANT;
    public static final ToastType TYPE_NORMAL;
    public static final ToastType TYPE_SHOW_GLOBAL;
    public static final ToastType TYPE_TEST;
    public final int value;

    public static EnumEntries<ToastType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ToastType[] values() {
        return (ToastType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0xDv] */
    static {
        ToastType toastType = new ToastType("TYPE_END", 0, 1);
        TYPE_END = toastType;
        ToastType toastType2 = new ToastType("TYPE_INSTANT", 1, 2);
        TYPE_INSTANT = toastType2;
        ToastType toastType3 = new ToastType("TYPE_NORMAL", 2, 3);
        TYPE_NORMAL = toastType3;
        ToastType toastType4 = new ToastType("TYPE_TEST", 3, 4);
        TYPE_TEST = toastType4;
        ToastType toastType5 = new ToastType("TYPE_SHOW_GLOBAL", 4, 5);
        TYPE_SHOW_GLOBAL = toastType5;
        ToastType[] toastTypeArr = {toastType, toastType2, toastType3, toastType4, toastType5};
        $VALUES = toastTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(toastTypeArr);
        Companion = new Object() { // from class: X.0xDv
        };
    }

    public static ToastType valueOf(String str) {
        return (ToastType) Enum.valueOf(ToastType.class, str);
    }

    public ToastType(String str, int i, int i2) {
        this.value = i2;
    }
}
