package com.ss.android.ugc.aweme.goldbooster.toast;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class ToastStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ToastStyle[] $VALUES;
    public static final ToastStyle ToastGoldFlexibility;
    public static final ToastStyle ToastGoldIcon;
    public static final ToastStyle ToastNormal;
    public static final ToastStyle ToastRedPacketIcon;

    public static EnumEntries<ToastStyle> getEntries() {
        return $ENTRIES;
    }

    public static ToastStyle[] values() {
        return (ToastStyle[]) $VALUES.clone();
    }

    static {
        ToastStyle toastStyle = new ToastStyle("ToastNormal", 0);
        ToastNormal = toastStyle;
        ToastStyle toastStyle2 = new ToastStyle("ToastGoldIcon", 1);
        ToastGoldIcon = toastStyle2;
        ToastStyle toastStyle3 = new ToastStyle("ToastGoldFlexibility", 2);
        ToastGoldFlexibility = toastStyle3;
        ToastStyle toastStyle4 = new ToastStyle("ToastRedPacketIcon", 3);
        ToastRedPacketIcon = toastStyle4;
        ToastStyle[] toastStyleArr = {toastStyle, toastStyle2, toastStyle3, toastStyle4};
        $VALUES = toastStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(toastStyleArr);
    }

    public static ToastStyle valueOf(String str) {
        return (ToastStyle) Enum.valueOf(ToastStyle.class, str);
    }

    public ToastStyle(String str, int i) {
    }
}
