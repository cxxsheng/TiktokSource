package com.ss.android.ugc.aweme.poi.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ToastType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ToastType[] $VALUES;
    public static final ToastType OLD;
    public static final ToastType SHOW_TOAST;
    public static final ToastType SILENCE_FAIL;

    public static EnumEntries<ToastType> getEntries() {
        return $ENTRIES;
    }

    public static ToastType[] values() {
        return (ToastType[]) $VALUES.clone();
    }

    static {
        ToastType toastType = new ToastType("OLD", 0);
        OLD = toastType;
        ToastType toastType2 = new ToastType("SILENCE_FAIL", 1);
        SILENCE_FAIL = toastType2;
        ToastType toastType3 = new ToastType("SHOW_TOAST", 2);
        SHOW_TOAST = toastType3;
        ToastType[] toastTypeArr = {toastType, toastType2, toastType3};
        $VALUES = toastTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(toastTypeArr);
    }

    public static ToastType valueOf(String str) {
        return (ToastType) Enum.valueOf(ToastType.class, str);
    }

    public ToastType(String str, int i) {
    }
}
